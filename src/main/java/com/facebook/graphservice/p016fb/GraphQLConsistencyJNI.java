package com.facebook.graphservice.p016fb;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.config.GraphQLConsistencyConfig;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.jni.HybridData;
import com.facebook.pando.PandoConsistencyServiceJNI;
import com.facebook.pando.PandoPublishPostProcessorProvider;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC056702i;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0K8;
import p000X.C17950lL;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4TI;
import p000X.C85243y1;
import p000X.HSW;
import p000X.InterfaceC76653fj;
import p000X.UB1;

/* loaded from: classes3.dex */
public final class GraphQLConsistencyJNI extends PandoPublishPostProcessorProvider implements InterfaceC76653fj, HSW {
    public static final C85243y1 Companion = new C85243y1();

    public final class MutationHandle {
        public static final C4TI Companion = new C4TI();
        public final HybridData mHybridData;

        static {
            C17950lL.loadLibrary("graphservice-jni-facebook");
        }

        public MutationHandle(HybridData hybridData) {
            C24750yX.A0G(hybridData, 1);
            this.mHybridData = hybridData;
        }

        public native void commit();

        public native void rollback();
    }

    static {
        C17950lL.loadLibrary("graphservice-jni-facebook");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GraphQLConsistencyJNI(GraphServiceAsset graphServiceAsset, Executor executor, ScheduledExecutorService scheduledExecutorService, GraphQLConsistencyConfig graphQLConsistencyConfig, PandoConsistencyServiceJNI pandoConsistencyServiceJNI, boolean z, String str, Executor executor2) {
        C24750yX.A0G(graphServiceAsset, 1);
        C24750yX.A0G(executor, 2);
        C24750yX.A0G(scheduledExecutorService, 3);
        C24750yX.A0G(graphQLConsistencyConfig, 4);
        C24750yX.A0G(str, 7);
        C24750yX.A0G(executor2, 8);
        C02M.A05("Companion.tracedInitHybridData", 1158382457);
        try {
            HybridData hybridDataInitHybridData = initHybridData(graphServiceAsset, executor, scheduledExecutorService, graphQLConsistencyConfig, pandoConsistencyServiceJNI, z, str, executor2);
            C02M.A00(653581930);
            super(hybridDataInitHybridData);
        } catch (Throwable th) {
            C02M.A00(1535103629);
            throw th;
        }
    }

    private final native ListenableFuture applyOptimistic(TreeJNI treeJNI, TreeJNI treeJNI2, GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest);

    private final native ListenableFuture applyOptimisticBuilder(TreeBuilderJNI treeBuilderJNI, TreeJNI treeJNI, GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest);

    private final TreeJNI assertTree(Object obj) {
        if (!(obj instanceof TreeJNI)) {
            throw AnonymousClass001.A0L("Can only subscribe on an instance served from GraphQLService");
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.graphservice.interfaces.Tree");
        if (((Tree) obj).isValidGraphServicesJNIModelWithLogging()) {
            return (TreeJNI) obj;
        }
        throw AnonymousClass001.A0L("Tree is not backed by native data");
    }

    public static final native HybridData initHybridData(GraphServiceAsset graphServiceAsset, Executor executor, ScheduledExecutorService scheduledExecutorService, GraphQLConsistencyConfig graphQLConsistencyConfig, PandoConsistencyServiceJNI pandoConsistencyServiceJNI, boolean z, String str, Executor executor2);

    private final native ListenableFuture lookup(TreeJNI treeJNI, Class cls, int i);

    private final native void publish(TreeJNI treeJNI, boolean z);

    private final native void publishBuilder(TreeBuilderJNI treeBuilderJNI, boolean z);

    private final native GraphQLService.Token subscribe(TreeJNI treeJNI, GraphQLService.DataCallbacks dataCallbacks, Executor executor, Class cls, int i, boolean z);

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public ListenableFuture applyOptimistic(Tree tree, Tree tree2, GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest) {
        C24750yX.A0H(tree, 0, mutationPublisherRequest);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        ListenableFuture listenableFutureApplyOptimistic = applyOptimistic((TreeJNI) tree, (TreeJNI) tree2, mutationPublisherRequest);
        C24750yX.A0K(listenableFutureApplyOptimistic, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<com.facebook.graphservice.interfaces.GraphQLConsistency.MutationHandle>");
        return listenableFutureApplyOptimistic;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public ListenableFuture applyOptimisticBuilder(UB1 ub1, Tree tree, GraphQLConsistency.MutationPublisherRequest mutationPublisherRequest) {
        C24750yX.A0H(ub1, 0, mutationPublisherRequest);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        ListenableFuture listenableFutureApplyOptimisticBuilder = applyOptimisticBuilder((TreeBuilderJNI) ub1, (TreeJNI) tree, mutationPublisherRequest);
        C24750yX.A0K(listenableFutureApplyOptimisticBuilder, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<com.facebook.graphservice.interfaces.GraphQLConsistency.MutationHandle>");
        return listenableFutureApplyOptimisticBuilder;
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public ListenableFuture lookup(Object obj) {
        C24750yX.A0G(obj, 0);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        return lookup(assertTree(obj), obj.getClass(), ((Tree) obj).getTypeTag());
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public void publish(Tree tree) {
        C24750yX.A0G(tree, 0);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        publish((TreeJNI) tree, false);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency, com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public void publishBuilder(UB1 ub1) {
        C24750yX.A0G(ub1, 0);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        publishBuilder((TreeBuilderJNI) ub1, false);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency, com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public void publishBuilderWithFullConsistency(UB1 ub1) {
        C24750yX.A0G(ub1, 0);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        publishBuilder((TreeBuilderJNI) ub1, true);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLConsistency
    public void publishWithFullConsistency(Tree tree) {
        C24750yX.A0G(tree, 0);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        publish((TreeJNI) tree, true);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public GraphQLService.Token subscribe(Object obj, GraphQLService.DataCallbacks dataCallbacks, Executor executor) {
        C24750yX.A0G(obj, 0);
        C18P.A1I(dataCallbacks, executor);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        return subscribe(assertTree(obj), dataCallbacks, executor, obj.getClass(), ((Tree) obj).getTypeTag(), false);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLBaseConsistency
    public GraphQLService.Token subscribeWithFullConsistency(Object obj, GraphQLService.DataCallbacks dataCallbacks, Executor executor) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0H(dataCallbacks, 1, executor);
        C0K8[] c0k8Arr = GraphQLServiceJNI.$$delegatedProperties;
        AbstractC056702i.A00();
        return subscribe(assertTree(obj), dataCallbacks, executor, obj.getClass(), ((Tree) obj).getTypeTag(), true);
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToMinimum() {
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToNothing() {
    }
}
