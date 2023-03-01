import xmlrpc.client
with xmlrpc.client.ServerProxy("http://127.0.0.1:8080/xmlrpc") as sorter:
    print(sorter.Sorter.sort([5, 4, 3, 2, 1]))
