package com.facebook.graphservice.interfaces;

import com.facebook.graphservice.interfaces.GraphQLService;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.UB1;

/* loaded from: classes4.dex */
public interface GraphQLBaseConsistency {
    ListenableFuture lookup(Object obj);

    void publishBuilder(UB1 ub1);

    void publishBuilderWithFullConsistency(UB1 ub1);

    GraphQLService.Token subscribe(Object obj, GraphQLService.DataCallbacks dataCallbacks, Executor executor);

    GraphQLService.Token subscribeWithFullConsistency(Object obj, GraphQLService.DataCallbacks dataCallbacks, Executor executor);
}
