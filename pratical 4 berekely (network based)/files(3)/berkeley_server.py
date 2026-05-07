# Import socket library for TCP network communication
import socket
# Import threading to handle multiple node connections concurrently
import threading
# Import time library to get the coordinator's local system time
import time

# Dictionary to store the reported time from each connected node {node_id: time}
client_offsets = {}

# Dictionary to store active socket connections for each node {node_id: conn}
client_connections = {}

def handle_client(conn, addr, node_id):
    """
    Handles communication with a single connected node in a separate thread.
    Requests the node's local time, receives it, and stores it for averaging.

    Args:
        conn:    Socket connection object for this node
        addr:    Address (IP, port) of the connected node
        node_id: Unique identifier assigned to this node
    """
    global client_offsets

    # Log which node has connected and from which address
    print(f"Connected to node {node_id} at {addr}")

    while True:
        try:
            # Send a time request to the node
            conn.sendall(b'GET_TIME')

            # Receive the node's local time (up to 1024 bytes)
            data = conn.recv(1024).decode()

            # If no data received, the node has disconnected — exit the loop
            if not data:
                break

            # Parse the received time string into a float
            client_time = float(data)

            # Log the time received from this node
            print(f"Node {node_id} time: {client_time}")

            # Store the node's reported time in the global offsets dictionary
            client_offsets[node_id] = client_time

            # Time collected successfully — exit the loop
            break

        except:
            # Handle any socket or parsing error silently and exit
            break

def start_server(host='localhost', port=8000, expected_clients=3):
    """
    Starts the Berkeley clock synchronization coordinator server.
    Accepts connections from nodes, collects their local times,
    computes the average network time, and sends each node its correction offset.

    Args:
        host:             Hostname to bind the server (default: localhost)
        port:             Port to listen on (default: 8000)
        expected_clients: Number of nodes to wait for before computing the average
    """
    global client_connections

    # Create a TCP server socket
    server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

    # Bind the server socket to the specified host and port
    server.bind((host, port))

    # Start listening for incoming connections
    server.listen()

    print(f"Coordinator listening on {host}:{port}")

    # Assign node IDs starting from 1
    node_id = 1

    # Accept connections until the expected number of nodes have connected
    while len(client_connections) < expected_clients:
        # Accept a new incoming client connection
        conn, addr = server.accept()

        # Store the connection mapped to this node's ID
        client_connections[node_id] = conn

        # Spawn a new thread to handle time collection from this node concurrently
        threading.Thread(target=handle_client, args=(conn, addr, node_id)).start()

        # Increment node ID for the next connecting node
        node_id += 1

    # Wait until all nodes have reported their local times
    while len(client_offsets) < expected_clients:
        time.sleep(1)

    # Get the coordinator's own current local time
    local_time = time.time()

    # Combine all node times with the coordinator's time to compute the network average
    all_times = list(client_offsets.values()) + [local_time]
    average_time = sum(all_times) / len(all_times)

    # Log the coordinator's local time and the computed average network time
    print(f"Local time: {local_time}")
    print(f"Average network time: {average_time}")

    # Send each node its individual time correction offset
    for node_id, conn in client_connections.items():
        # Calculate the offset as the difference between average time and node's reported time
        offset = average_time - client_offsets[node_id]

        # Send the offset to the node in the format "OFFSET:<value>"
        conn.sendall(f"OFFSET:{offset}".encode())

        # Log the offset sent to each node
        print(f"Sent offset {offset:+.2f} to node {node_id}")

    # Close the server socket after synchronization is complete
    server.close()

if __name__ == "__main__":
    start_server()
