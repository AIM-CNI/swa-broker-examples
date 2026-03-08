import random

from registry_stub import RegistryStub
from sorter_stub import SorterStub


SERVICE_NAME = "sorter"


def main() -> None:
    registry = RegistryStub("127.0.0.1", 6000)
    endpoint = registry.lookup(SERVICE_NAME)
    if endpoint is None:
        raise RuntimeError(f"Service '{SERVICE_NAME}' not found in registry")

    host, port = endpoint
    sorter = SorterStub(host, port)

    numbers = [random.randint(-1000, 1000) for _ in range(20)]
    result = sorter.sort(numbers)

    print("input :", numbers)
    print("sorted:", result)


if __name__ == "__main__":
    main()
