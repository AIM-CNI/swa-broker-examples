import socket
from typing import List

from sorter_interface import Sorter


class SorterStub(Sorter):
    def __init__(self, host: str, port: int):
        self.host = host
        self.port = port

    def sort(self, numbers: List[int]) -> List[int]:
        payload = ",".join(str(n) for n in numbers)
        response = self._send(f"SORT|{payload}")
        if response.startswith("RESULT|"):
            csv = response[len("RESULT|"):]
            if csv == "":
                return []
            return [int(x) for x in csv.split(",")]
        raise RuntimeError(f"Sort call failed: {response}")

    def _send(self, line: str) -> str:
        with socket.create_connection((self.host, self.port), timeout=5) as sock:
            sock.sendall((line + "\n").encode("utf-8"))
            data = sock.recv(65536).decode("utf-8").strip()
            return data
