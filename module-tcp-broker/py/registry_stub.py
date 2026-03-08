import socket
from typing import Optional, Tuple


class RegistryStub:
    def __init__(self, host: str = "127.0.0.1", port: int = 6000):
        self.host = host
        self.port = port

    def lookup(self, service_name: str) -> Optional[Tuple[str, int]]:
        response = self._send(f"LOOKUP|{service_name}")
        if response == "NOT_FOUND":
            return None
        parts = response.split("|")
        if len(parts) == 3 and parts[0] == "FOUND":
            return parts[1], int(parts[2])
        raise RuntimeError(f"Registry lookup failed: {response}")

    def _send(self, line: str) -> str:
        with socket.create_connection((self.host, self.port), timeout=5) as sock:
            sock.sendall((line + "\n").encode("utf-8"))
            data = sock.recv(8192).decode("utf-8").strip()
            return data
