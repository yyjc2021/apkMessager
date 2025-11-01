package com.facebook.pando;

import com.facebook.jni.HybridData;
import com.facebook.pando.IPandoGraphQLService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC47274MfN;
import p000X.AbstractC90474Kd;
import p000X.AnonymousClass001;
import p000X.C17700kr;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C29977E3s;
import p000X.C85223xr;
import p000X.C89174Dt;
import p000X.C92854Wv;
import p000X.InterfaceC161427h6;
import p000X.InterfaceC39441nf;
import p000X.InterfaceC50510OWb;

/* loaded from: classes3.dex */
public final class PandoGraphQLConsistencyJNI {
    public static final C85223xr Companion = new C85223xr();
    public final PandoConsistencyServiceJNI consistencyService;
    public final Executor flipperExecutor;
    public final HybridData mHybridData;
    public final PandoParseConfig parseConfig;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public PandoGraphQLConsistencyJNI(PandoConsistencyServiceJNI pandoConsistencyServiceJNI, PandoParseConfig pandoParseConfig, Executor executor) {
        C24750yX.A0G(pandoConsistencyServiceJNI, 1);
        C24750yX.A0G(pandoParseConfig, 2);
        this.consistencyService = pandoConsistencyServiceJNI;
        this.parseConfig = pandoParseConfig;
        this.flipperExecutor = executor;
        this.mHybridData = initHybridData(pandoConsistencyServiceJNI, pandoParseConfig, executor);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybridData(PandoConsistencyServiceJNI pandoConsistencyServiceJNI, PandoParseConfig pandoParseConfig, Executor executor);

    private final native IPandoGraphQLService.Token lookupAndSubscribeNative(TreeUpdaterJNI treeUpdaterJNI, Class cls, NativeCallbacks nativeCallbacks, Executor executor);

    public static /* synthetic */ void maybeSchedulePrune$default(PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        pandoGraphQLConsistencyJNI.maybeSchedulePrune(z);
    }

    private final Function1 modelConstructorFromClass(Class cls) {
        if (cls == null || !C89174Dt.class.isAssignableFrom(cls)) {
            return null;
        }
        return new C29977E3s(cls, 17);
    }

    public static /* synthetic */ void publishTreeUpdaters$default(PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNI, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        pandoGraphQLConsistencyJNI.publishTreeUpdaters(list, z);
    }

    private final native IPandoGraphQLService.Result subscribeNative(TreeJNI treeJNI, Class cls, NativeCallbacks nativeCallbacks, Executor executor);

    private final native IPandoGraphQLService.Token subscribeWithFlatbufferASTNative(TreeJNI treeJNI, Class cls, NativeCallbacks nativeCallbacks, Executor executor);

    public final PandoConsistencyServiceJNI getInnerConsistencyService() {
        return this.consistencyService;
    }

    public final boolean hasSubscribersRacey() {
        return subscriptionsCountRacey() > 0;
    }

    public final IPandoGraphQLService.Token lookupAndSubscribe(InterfaceC161427h6 interfaceC161427h6, InterfaceC50510OWb interfaceC50510OWb, Executor executor, Function1 function1) {
        C24750yX.A0G(interfaceC161427h6, 0);
        throw AbstractC10760Rg.A04("Unsupported builder type: ", AnonymousClass001.A0Y(interfaceC161427h6));
    }

    public final native void maybeSchedulePrune(boolean z);

    public final native void publish(String str);

    public final void publishBuilders(InterfaceC161427h6... interfaceC161427h6Arr) {
        C24750yX.A0G(interfaceC161427h6Arr, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (0 >= interfaceC161427h6Arr.length) {
            publishTreeUpdaters(arrayListA0t, false);
        } else {
            InterfaceC161427h6 interfaceC161427h6 = interfaceC161427h6Arr[0];
            C24750yX.A0G(interfaceC161427h6, 0);
            throw AbstractC10760Rg.A04("Unsupported builder type: ", AnonymousClass001.A0Y(interfaceC161427h6));
        }
    }

    public final native void publishTreeUpdaters(List list, boolean z);

    public final IPandoGraphQLService.Result subscribe(TreeJNI treeJNI, Class cls, InterfaceC50510OWb interfaceC50510OWb, Executor executor) {
        C24750yX.A0G(treeJNI, 0);
        C18Q.A0W(cls, interfaceC50510OWb, executor);
        IPandoGraphQLService.Result resultSubscribeNative = subscribeNative(treeJNI, cls, new NativeCallbacks(interfaceC50510OWb, null), executor);
        TreeJNI treeJNI2 = (TreeJNI) resultSubscribeNative.tree;
        if (!(treeJNI2 instanceof TreeWithGraphQL) || treeJNI2.areAllSelectionsOptionalOrNonnullNative()) {
            return resultSubscribeNative;
        }
        String strA0Z = AbstractC10760Rg.A0Z("A root field is required but null, or is required and has a recursively required but null child field:\n", AbstractC12100Xa.A0b("\n", "", "", ((AbstractC90474Kd) treeJNI2).A0D(C24750yX.A03(cls)), null, -1));
        C17700kr c17700kr = C17700kr.A00;
        interfaceC50510OWb.onError(new PandoError(strA0Z, "", "", (short) 0, "", 0, "", "", false, false, false, false, 0, "", "", false, c17700kr, 0, c17700kr, null));
        return new IPandoGraphQLService.Result(null, new C92854Wv());
    }

    public final IPandoGraphQLService.Token subscribeWithFlatbufferAST(InterfaceC39441nf interfaceC39441nf, InterfaceC50510OWb interfaceC50510OWb, Executor executor) {
        C24750yX.A0I(interfaceC39441nf, interfaceC50510OWb);
        C24750yX.A0G(executor, 2);
        TreeWithGraphQL treeWithGraphQLA00 = AbstractC47274MfN.A00(interfaceC39441nf);
        return subscribeWithFlatbufferASTNative(treeWithGraphQLA00, treeWithGraphQLA00.getClass(), new NativeCallbacks(interfaceC50510OWb, modelConstructorFromClass(interfaceC39441nf.getClass())), executor);
    }

    public final native int subscriptionsCountRacey();

    public /* synthetic */ PandoGraphQLConsistencyJNI(PandoConsistencyServiceJNI pandoConsistencyServiceJNI, PandoParseConfig pandoParseConfig, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pandoConsistencyServiceJNI, (i & 2) != 0 ? new PandoParseConfig(false, false, null) : pandoParseConfig, (i & 4) != 0 ? null : executor);
    }
}
