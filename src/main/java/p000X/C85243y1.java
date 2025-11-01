package p000X;

import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.config.GraphQLConsistencyConfig;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.jni.HybridData;
import com.facebook.pando.PandoConsistencyServiceJNI;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.3y1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85243y1 {
    private final HybridData initHybridData(GraphServiceAsset graphServiceAsset, Executor executor, ScheduledExecutorService scheduledExecutorService, GraphQLConsistencyConfig graphQLConsistencyConfig, PandoConsistencyServiceJNI pandoConsistencyServiceJNI, boolean z, String str, Executor executor2) {
        return GraphQLConsistencyJNI.initHybridData(graphServiceAsset, executor, scheduledExecutorService, graphQLConsistencyConfig, pandoConsistencyServiceJNI, z, str, executor2);
    }
}
