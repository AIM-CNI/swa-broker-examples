from abc import ABC, abstractmethod
from typing import List


class Sorter(ABC):
    @abstractmethod
    def sort(self, numbers: List[int]) -> List[int]:
        raise NotImplementedError
