from __future__ import print_function

import logging
import grpc
import sort_pb2
import sort_pb2_grpc

def run():
    print("Will try to sort stuff ...")
    with grpc.insecure_channel('localhost:50051') as channel:
        stub = sort_pb2_grpc.SorterServiceStub(channel)
        response = stub.Sort(sort_pb2.SortRequest(number=[5, 4, 3, 2, 1]))
    print(response.number)

if __name__ == '__main__':
    logging.basicConfig()
    run()
