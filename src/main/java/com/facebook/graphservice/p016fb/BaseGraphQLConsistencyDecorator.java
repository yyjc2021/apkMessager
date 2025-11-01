package com.facebook.graphservice.p016fb;

import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Tree;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.C24750yX;
import p000X.InterfaceC76653fj;
import p000X.No4;
import p000X.UB1;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public abstract class BaseGraphQLConsistencyDecorator implements GraphQLConsistency, InterfaceC76653fj {
    public abstract GraphQLConsistencyJNI A00();

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public ListenableFuture applyOptimistic(Tree tree, Tree tree2, GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest) {
        C24750yX.A0H(tree, 0, mutationPublisherRequest);
        return A00().applyOptimistic(tree, tree2, mutationPublisherRequest);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public ListenableFuture applyOptimisticBuilder(UB1 ub1, Tree tree, GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest) {
        C24750yX.A0H(ub1, 0, mutationPublisherRequest);
        return A00().applyOptimisticBuilder(ub1, tree, mutationPublisherRequest);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public ListenableFuture lookup(Object obj) {
        C24750yX.A0G(obj, 0);
        return A00().lookup(obj);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public void publish(Tree tree) {
        C24750yX.A0G(tree, 0);
        A00().publish(tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency, com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public void publishBuilder(UB1 ub1) {
        C24750yX.A0G(ub1, 0);
        A00().publishBuilder(ub1);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency, com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public void publishBuilderWithFullConsistency(UB1 ub1) {
        C24750yX.A0G(ub1, 0);
        A00().publishBuilderWithFullConsistency(ub1);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public void publishWithFullConsistency(Tree tree) {
        C24750yX.A0G(tree, 0);
        A00().publishWithFullConsistency(tree);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public GraphQLService.Token subscribe(Object obj, GraphQLService.DataCallbacks dataCallbacks, Executor executor) {
        C24750yX.A0I(obj, dataCallbacks);
        C24750yX.A0G(executor, 2);
        No4 no4 = new No4();
        no4.A00 = dataCallbacks;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00().subscribe(obj, no4, executor);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public GraphQLService.Token subscribeWithFullConsistency(Object obj, GraphQLService.DataCallbacks dataCallbacks, Executor executor) {
        C24750yX.A0I(obj, dataCallbacks);
        C24750yX.A0G(executor, 2);
        No4 no4 = new No4();
        no4.A00 = dataCallbacks;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00().subscribeWithFullConsistency(obj, no4, executor);
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToMinimum() {
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToNothing() {
    }
}
