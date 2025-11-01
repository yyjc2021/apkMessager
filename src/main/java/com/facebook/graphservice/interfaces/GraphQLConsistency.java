package com.facebook.graphservice.interfaces;

import com.google.common.util.concurrent.ListenableFuture;
import p000X.UB1;

/* loaded from: classes4.dex */
public interface GraphQLConsistency extends GraphQLBaseConsistency {

    public class MutationPublisherRequest {
        public String mutationName;
    }

    ListenableFuture applyOptimistic(Tree tree, Tree tree2, MutationPublisherRequest mutationPublisherRequest);

    ListenableFuture applyOptimisticBuilder(UB1 ub1, Tree tree, MutationPublisherRequest mutationPublisherRequest);

    void publish(Tree tree);

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    void publishBuilder(UB1 ub1);

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    void publishBuilderWithFullConsistency(UB1 ub1);

    void publishWithFullConsistency(Tree tree);
}
