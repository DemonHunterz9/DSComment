# Import socket library for TCP network communication
import socket
# Import time library to get the current system time
import time
# Import random library to simulate clock drift on each node
import random
# Import sys to read command-line arguments
import sys

def start_node(node_id, host='localhost', port=8000):
    """
    Starts a Berkeley clock sync node (client).
    Connects to the coordinator server, reports its local time,
    receives a time offset, and adjusts its local clock accordingly.

    Args:
        node_id: Unique identifier for this node
        host:    Coordinator server hostname (default: localhost)
        port:    Coordinator server port (default: 8000)
    """

    # Create a TCP socket for connecting to the coordinator server
    client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

    # Connect to the coordinator server at the given host and port
    client.connect((host, port))

    # Simulate clock drift by adding a random offset between -5 and +5 seconds
    drift = random.uniform(-5, 5)

    # Set the node's local time as current system time plus the simulated drift
    local_time = time.time() + drift

    # Listen for messages from the coordinator server
    while True:
        # Receive a message from the coordinator (up to 1024 bytes)
        data = client.recv(1024).decode()

        if data == 'GET_TIME':
            # Coordinator is requesting this node's current local time — send it back
            client.sendall(str(local_time).encode())

        elif data.startswith('OFFSET'):
            # Coordinator has sent the time adjustment offset for this node
            offset = float(data.split(':')[1])

            # Apply the offset to synchronize the local clock with the network average
            local_time += offset

            # Print the adjustment and the new synchronized time
            print(f"[Node {node_id}] Adjusted clock by {offset:+.2f} seconds")
            print(f"[Node {node_id}] New time: {local_time}")

            # Synchronization complete — exit the loop
            break

    # Close the connection to the coordinator server
    client.close()

if __name__ == "__main__":
    # Read node_id from command-line argument, default to 1 if not provided
    node_id = int(sys.argv[1]) if len(sys.argv) > 1 else 1
    start_node(node_id)
