package com.facebook.pando;

import com.facebook.jni.HybridData;
import com.facebook.pando.IPandoGraphQLService;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC90474Kd;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C27254CrS;
import p000X.C4TS;
import p000X.C92854Wv;
import p000X.InterfaceC50510OWb;
import p000X.L7K;

/* loaded from: classes3.dex */
public final class PandoGraphQLServiceJNI implements IPandoGraphQLService {
    public static final C4TS Companion = new C4TS();
    public final boolean enableModelComposition;
    public final PandoGraphQLConsistencyJNI mGraphqlConsistency;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public PandoGraphQLServiceJNI(PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, C27254CrS c27254CrS, boolean z, List list, boolean z2, PandoParseConfig pandoParseConfig, Executor executor, boolean z3, boolean z4) {
        this.enableModelComposition = z2;
        this.mGraphqlConsistency = pandoGraphQLConsistencyJNI;
        this.mHybridData = initHybridData(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, (PandoBuildConfigFlatbufferAssetReaderJNI) c27254CrS.A02.getValue(), z, list, pandoParseConfig, executor, z3, z4);
    }

    public static final PandoGraphQLServiceJNI createDelegating(PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, C27254CrS c27254CrS, List list, boolean z, PandoParseConfig pandoParseConfig, Executor executor, boolean z2, boolean z3) {
        C18O.A1N(c27254CrS, 2, pandoParseConfig);
        return new PandoGraphQLServiceJNI(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, c27254CrS, true, list, z, pandoParseConfig, executor, z2, z3);
    }

    public static final PandoGraphQLServiceJNI createNonDelegating(PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, PandoParseConfig pandoParseConfig, C27254CrS c27254CrS, Executor executor, List list, boolean z, boolean z2, boolean z3) {
        C24750yX.A0J(pandoParseConfig, c27254CrS);
        return new PandoGraphQLServiceJNI(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, c27254CrS, false, list, z, pandoParseConfig, executor, z2, z3);
    }

    public static /* synthetic */ void getMGraphqlConsistency$annotations() {
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI, boolean z, List list, PandoParseConfig pandoParseConfig, Executor executor, boolean z2, boolean z3);

    public static /* synthetic */ HybridData initHybridData$default(PandoGraphQLServiceJNI pandoGraphQLServiceJNI, PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI, boolean z, List list, PandoParseConfig pandoParseConfig, Executor executor, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 64) != 0) {
            executor = null;
        }
        if ((i & 128) != 0) {
            z2 = false;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        return pandoGraphQLServiceJNI.initHybridData(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, pandoBuildConfigFlatbufferAssetReaderJNI, z, list, pandoParseConfig, executor, z2, z3);
    }

    private final native IPandoGraphQLService.Result initiateNative(String str, PandoGraphQLRequest pandoGraphQLRequest, NativeCallbacks nativeCallbacks, Executor executor);

    @Override // com.facebook.pando.IPandoGraphQLService
    public PandoGraphQLConsistencyJNI graphQLConsistency() {
        return this.mGraphqlConsistency;
    }

    @Override // com.facebook.pando.IPandoGraphQLService
    public IPandoGraphQLService.Result initiate(String str, PandoGraphQLRequest pandoGraphQLRequest, InterfaceC50510OWb interfaceC50510OWb, Executor executor) {
        IPandoGraphQLService.Token c92854Wv;
        C24750yX.A0G(pandoGraphQLRequest, 1);
        PandoError pandoError = pandoGraphQLRequest.error;
        Object objInvoke = null;
        if (pandoError != null) {
            if (interfaceC50510OWb != null) {
                interfaceC50510OWb.onError(pandoError);
            }
            c92854Wv = new C92854Wv();
        } else {
            Function1 responseBuilder = this.enableModelComposition ? pandoGraphQLRequest.getResponseBuilder() : null;
            IPandoGraphQLService.Result resultInitiateNative = initiateNative(str, pandoGraphQLRequest, interfaceC50510OWb != null ? new NativeCallbacks(interfaceC50510OWb, responseBuilder) : null, executor);
            Object obj = resultInitiateNative.tree;
            if ((obj instanceof TreeWithGraphQL) && !((TreeJNI) obj).areAllSelectionsOptionalOrNonnullNative()) {
                String strA0b = AbstractC12100Xa.A0b("\n", "", "", ((AbstractC90474Kd) obj).A0D(pandoGraphQLRequest.queryName), null, -1);
                if (interfaceC50510OWb != null) {
                    String strA0Z = AbstractC10760Rg.A0Z("A root field is required but null, or is required and has a recursively required but null child field:\n", strA0b);
                    C17700kr c17700kr = C17700kr.A00;
                    interfaceC50510OWb.onError(new PandoError(strA0Z, "", "", (short) 0, "", 0, "", "", false, false, false, false, 0, "", "", false, c17700kr, 0, c17700kr, null));
                }
                c92854Wv = new C92854Wv();
            } else {
                if (responseBuilder == null || !(obj instanceof L7K) || obj == null) {
                    return resultInitiateNative;
                }
                objInvoke = responseBuilder.invoke(obj);
                c92854Wv = resultInitiateNative.cancelToken;
            }
        }
        return new IPandoGraphQLService.Result(objInvoke, c92854Wv);
    }

    public void pandoAppendEdge(String str, TreeJNI treeJNI) {
        C24750yX.A0I(str, treeJNI);
        pandoAppendEdgeNative(str, treeJNI);
    }

    public final native void pandoAppendEdgeNative(String str, TreeJNI treeJNI);

    public IPandoGraphQLService.Token pandoLoadNextPage(String str, int i, int i2, boolean z, String str2, Executor executor) {
        C24750yX.A0G(str, 0);
        C18P.A1K(str2, executor);
        return pandoLoadNextPageNative(str, i, i2, z, str2, executor);
    }

    public final native IPandoGraphQLService.Token pandoLoadNextPageNative(String str, int i, int i2, boolean z, String str2, Executor executor);

    public IPandoGraphQLService.Token pandoLoadPreviousPage(String str, int i, String str2, Executor executor) {
        C24750yX.A0G(str, 0);
        C24750yX.A0J(str2, executor);
        return pandoLoadPreviousPageNative(str, i, str2, executor);
    }

    public final native IPandoGraphQLService.Token pandoLoadPreviousPageNative(String str, int i, String str2, Executor executor);

    public void pandoPrependEdge(String str, TreeJNI treeJNI) {
        C24750yX.A0I(str, treeJNI);
        pandoPrependEdgeNative(str, treeJNI);
    }

    public final native void pandoPrependEdgeNative(String str, TreeJNI treeJNI);

    public /* synthetic */ PandoGraphQLServiceJNI(PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, C27254CrS c27254CrS, boolean z, List list, boolean z2, PandoParseConfig pandoParseConfig, Executor executor, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, c27254CrS, z, (i & 16) != 0 ? null : list, (i & 32) != 0 ? true : z2, pandoParseConfig, (i & 128) != 0 ? null : executor, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? false : z4);
    }

    public /* synthetic */ PandoGraphQLServiceJNI(PandoPrimaryExecution pandoPrimaryExecution, PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, C27254CrS c27254CrS, boolean z, List list, boolean z2, PandoParseConfig pandoParseConfig, Executor executor, boolean z3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(pandoPrimaryExecution, pandoGraphQLConsistencyJNI, c27254CrS, z, list, z2, pandoParseConfig, executor, z3, z4);
    }
}
