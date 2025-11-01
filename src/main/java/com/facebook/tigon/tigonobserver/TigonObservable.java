package com.facebook.tigon.tigonobserver;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.jni.HybridData;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.tigonobserver.interfaces.TigonBodyObservation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executor;
import p000X.AnonymousClass001;
import p000X.C07e;
import p000X.C0NI;
import p000X.C0w1;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C20050pB;
import p000X.InterfaceC76253eq;
import p000X.InterfaceC76483fP;
import p000X.RunnableC60332oV;

/* loaded from: classes2.dex */
public class TigonObservable {
    public static final String TAG;
    public final ArrayList mDebugObservers;
    public final Executor mExecutor;
    public final HybridData mHybridData;
    public final C07e mObjectPool;
    public final ArrayList mObservers;

    static {
        C20050pB.loadLibrary("tigonobserver");
        TAG = "TigonObservable";
    }

    public TigonObservable(TigonXplatService tigonXplatService, boolean z, boolean z2, Executor executor, InterfaceC76483fP[] interfaceC76483fPArr, InterfaceC76253eq[] interfaceC76253eqArr) {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C0NI c0ni = new C0NI() { // from class: X.2oX
            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ Object AJB() {
                return new RunnableC60332oV(this.A00);
            }

            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ void COl(Object obj) {
                RunnableC60332oV runnableC60332oV = (RunnableC60332oV) obj;
                if (runnableC60332oV == null) {
                    AnonymousClass066.A00(runnableC60332oV);
                    throw C0RU.createAndThrow();
                }
                runnableC60332oV.A00 = -1;
                runnableC60332oV.A01 = null;
                TigonBodyObservation tigonBodyObservation = runnableC60332oV.A02;
                if (tigonBodyObservation != null) {
                    tigonBodyObservation.cleanup();
                    runnableC60332oV.A02 = null;
                }
            }
        };
        if (awakeTimeSinceBootClock == null) {
            throw AnonymousClass001.A0L("Must add a clock to the object pool builder");
        }
        this.mObjectPool = new C07e(c0ni, awakeTimeSinceBootClock, RunnableC60332oV.class, 16, 1024, 16);
        if (executor == null) {
            throw AnonymousClass001.A0R("Executor is required");
        }
        if (!tigonXplatService.isObservable()) {
            throw AnonymousClass001.A0L("Tigon stack is not Observable");
        }
        this.mObservers = new ArrayList(Arrays.asList(interfaceC76483fPArr == null ? new InterfaceC76483fP[0] : interfaceC76483fPArr));
        this.mDebugObservers = new ArrayList(Arrays.asList(interfaceC76253eqArr == null ? new InterfaceC76253eq[0] : interfaceC76253eqArr));
        this.mExecutor = executor;
        this.mHybridData = initHybrid(tigonXplatService, z, z2);
    }

    private native HybridData initHybrid(TigonXplatService tigonXplatService, boolean z, boolean z2);

    private void onAdded(TigonObserverData tigonObserverData) {
        if (tigonObserverData.submittedRequest() == null) {
            C18960nH.A0O("TigonObservable", "SubmittedRequest was null before Java onAdded for id %d", C18N.A1a(tigonObserverData.requestId()));
        }
        runExecutor(0, tigonObserverData);
    }

    private void onDownloadBody(TigonBodyObservation tigonBodyObservation) {
        runDebugExecutor(7, tigonBodyObservation);
    }

    private void onEOM(TigonObserverData tigonObserverData) {
        runExecutor(3, tigonObserverData);
    }

    private void onError(TigonObserverData tigonObserverData) {
        runExecutor(4, tigonObserverData);
    }

    private void onResponse(TigonObserverData tigonObserverData) {
        runExecutor(2, tigonObserverData);
    }

    private void onStarted(TigonObserverData tigonObserverData) {
        runExecutor(1, tigonObserverData);
    }

    private void onUploadBody(TigonBodyObservation tigonBodyObservation) {
        runDebugExecutor(6, tigonBodyObservation);
    }

    private void onWillRetry(TigonObserverData tigonObserverData) {
        runExecutor(5, tigonObserverData);
    }

    private void runDebugExecutor(int i, TigonBodyObservation tigonBodyObservation) {
        RunnableC60332oV runnableC60332oV = (RunnableC60332oV) this.mObjectPool.A01();
        runnableC60332oV.A00 = i;
        runnableC60332oV.A02 = tigonBodyObservation;
        this.mExecutor.execute(C0w1.A01(runnableC60332oV, "TigonObservable_runDebugExecutor", ReqContextTypeResolver.sProvider == null ? 0 : 7));
    }

    private void runExecutor(int i, TigonObserverData tigonObserverData) {
        RunnableC60332oV runnableC60332oV = (RunnableC60332oV) this.mObjectPool.A01();
        runnableC60332oV.A00 = i;
        runnableC60332oV.A01 = tigonObserverData;
        if (tigonObserverData.submittedRequest() == null) {
            C18960nH.A0O(runnableC60332oV.A03, "SubmittedRequest was null after initStep for id %d", C18N.A1a(tigonObserverData.requestId()));
        }
        this.mExecutor.execute(C0w1.A01(runnableC60332oV, "TigonObservable_runExecutor", ReqContextTypeResolver.sProvider == null ? 0 : 7));
    }
}
