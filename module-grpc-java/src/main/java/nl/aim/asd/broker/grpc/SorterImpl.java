package nl.aim.asd.broker.grpc;

import io.grpc.stub.StreamObserver;
import nl.aim.asd.broker.grpc.api.SortRequest;
import nl.aim.asd.broker.grpc.api.SortResponse;
import nl.aim.asd.broker.grpc.api.SorterServiceGrpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;


public class SorterImpl extends SorterServiceGrpc.SorterServiceImplBase {
    private static final java.util.logging.Logger logger = Logger.getLogger(SorterImpl.class.getName());

    @Override
    public void sort(SortRequest request, StreamObserver<SortResponse> responseObserver) {
        logger.info("sort endpoint received request with amount of numbers: " + request.getNumberCount());
        List<Integer> modifiableList = new ArrayList<Integer>(request.getNumberList());
        Collections.sort(modifiableList);
        SortResponse reply = SortResponse.newBuilder().addAllNumber(modifiableList).build();
        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}
