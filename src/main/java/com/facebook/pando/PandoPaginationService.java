package com.facebook.pando;

import com.facebook.jni.HybridData;
import com.facebook.nativeutil.NativeMap;
import com.facebook.pando.IPandoGraphQLService;
import java.util.Map;
import java.util.concurrent.Executor;
import p000X.AbstractC46698MMd;
import p000X.AbstractC47274MfN;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C18P;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47272MfL;
import p000X.InterfaceC39441nf;

/* loaded from: classes9.dex */
public final class PandoPaginationService {
    public static final C47272MfL Companion = new C47272MfL();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("pando-pagination-jni");
    }

    public PandoPaginationService(PandoConsistencyServiceJNI pandoConsistencyServiceJNI, PandoPrimaryExecution pandoPrimaryExecution, ConnectionManager connectionManager) {
        C18Q.A0W(pandoConsistencyServiceJNI, pandoPrimaryExecution, connectionManager);
        this.mHybridData = initHybridData(pandoConsistencyServiceJNI, pandoPrimaryExecution, connectionManager);
    }

    private final native void appendEdgeNative(String str, TreeJNI treeJNI);

    private final native void deleteEdgeNative(String str, TreeJNI treeJNI);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybridData(PandoConsistencyServiceJNI pandoConsistencyServiceJNI, PandoPrimaryExecution pandoPrimaryExecution, ConnectionManager connectionManager);

    private final native IPandoGraphQLService.Token loadNextPageNative(String str, int i, int i2, boolean z, String str2, int i3, int i4, String str3, Executor executor, NativeMap nativeMap);

    private final native IPandoGraphQLService.Token loadPreviousPageNative(String str, int i, String str2, int i2, int i3, String str3, Executor executor, NativeMap nativeMap);

    private final native void prependEdgeNative(String str, TreeJNI treeJNI);

    public void appendEdge(String str, InterfaceC39441nf interfaceC39441nf) {
        C24750yX.A0I(str, interfaceC39441nf);
        appendEdgeNative(str, AbstractC47274MfN.A00(interfaceC39441nf));
    }

    public void deleteEdge(String str, InterfaceC39441nf interfaceC39441nf) {
        C24750yX.A0I(str, interfaceC39441nf);
        deleteEdgeNative(str, AbstractC47274MfN.A00(interfaceC39441nf));
    }

    public IPandoGraphQLService.Token loadNextPage(String str, int i, int i2, boolean z, String str2, Executor executor, AbstractC46698MMd abstractC46698MMd, Map map) {
        Map mapA0E = map;
        C24750yX.A0G(str, 0);
        C18P.A1K(str2, executor);
        if (abstractC46698MMd != null) {
            throw AnonymousClass001.A0R("getMarkerId");
        }
        NativeMap nativeMap = NativeMap.$redex_init_class;
        if (map == null) {
            mapA0E = C05A.A0E();
        }
        return loadNextPageNative(str, i, i2, z, str2, 0, 0, "", executor, new NativeMap(mapA0E));
    }

    public IPandoGraphQLService.Token loadPreviousPage(String str, int i, String str2, Executor executor, AbstractC46698MMd abstractC46698MMd, Map map) {
        Map mapA0E = map;
        AbstractC93764aE.A0j(0, str, str2, executor);
        if (abstractC46698MMd != null) {
            throw AnonymousClass001.A0R("getMarkerId");
        }
        NativeMap nativeMap = NativeMap.$redex_init_class;
        if (map == null) {
            mapA0E = C05A.A0E();
        }
        return loadPreviousPageNative(str, i, str2, 0, 0, "", executor, new NativeMap(mapA0E));
    }

    public void prependEdge(String str, InterfaceC39441nf interfaceC39441nf) {
        C24750yX.A0I(str, interfaceC39441nf);
        prependEdgeNative(str, AbstractC47274MfN.A00(interfaceC39441nf));
    }
}
