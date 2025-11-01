package com.facebook.http.internal.tigonengine;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.TigonBodyProvider;
import com.facebook.tigon.TigonRequestToken;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.HttpPriorityContext;
import com.facebook.tigon.iface.TigonRequestBuilder;
import com.facebook.tigon.iface.TigonSamplingPolicy;
import com.facebook.tigon.tigonobserver.TigonObservable;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.apache.http.impl.client.RequestWrapper;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C16320gt;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C3QA;
import p000X.C42R;
import p000X.C45U;
import p000X.C48S;
import p000X.C4GG;
import p000X.C60242oK;
import p000X.C60252oL;
import p000X.C60302oQ;
import p000X.C61262qA;
import p000X.C61362qM;
import p000X.C61392qQ;
import p000X.C61402qR;
import p000X.C61562ql;
import p000X.C61572qm;
import p000X.InterfaceC75333cs;
import p000X.InterfaceC76253eq;
import p000X.InterfaceC76483fP;

/* loaded from: classes2.dex */
public class TigonHttpClientAdapterImpl {
    public static final boolean LOG_RESPONSE_BODY = false;
    public static final String TAG = "TigonHttpClientAdapterImpl";
    public final ArrayList mAbortAllListeners;
    public final C0M4 mBackgroundExecutor;
    public final C0M4 mFbHttpRequestPreProcessor;
    public TigonObservable mNativeObserver;
    public final C0M4 mRequestBuilder;
    public final C60242oK mRequestStates;
    public final C0M4 mResponseHandlerExecutor;
    public final boolean mRethrowGeneralExceptions;
    public final C0M4 mTigonFlowStateContoller;
    public TigonObservable mTigonObservable;
    public final C0M4 mTigonSamplingPolicy;
    public final C0M4 mTigonService;

    public TigonHttpClientAdapterImpl() {
        C271818c c271818c = new C271818c(65858);
        this.mTigonService = c271818c;
        C271818c c271818c2 = new C271818c(16904);
        this.mTigonFlowStateContoller = c271818c2;
        this.mRequestBuilder = new C271918d(16918);
        C271818c c271818c3 = new C271818c(66314);
        this.mBackgroundExecutor = c271818c3;
        this.mResponseHandlerExecutor = new C271818c(66313);
        C271818c c271818c4 = new C271818c(66251);
        this.mTigonSamplingPolicy = c271818c4;
        this.mFbHttpRequestPreProcessor = new C271818c(16919);
        this.mRequestStates = new C60242oK();
        this.mAbortAllListeners = new ArrayList();
        Context contextA00 = FbInjector.A00();
        C24750yX.A0G(contextA00, 0);
        this.mRethrowGeneralExceptions = C16320gt.A01(contextA00).A9N;
        TigonXplatService tigonXplatService = (TigonXplatService) c271818c.get();
        Executor executor = (Executor) c271818c3.get();
        if (tigonXplatService != null && tigonXplatService.isAvailable() && tigonXplatService.isObservable()) {
            C60302oQ[] c60302oQArr = {new C60302oQ((C60252oL) c271818c2.get(), (TigonSamplingPolicy) c271818c4.get())};
            this.mNativeObserver = new TigonObservable(tigonXplatService, false, true, executor, c60302oQArr, c60302oQArr);
            Set setA02 = C272118f.A02(126);
            Set setA022 = C272118f.A02(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
            if (setA02.isEmpty() && setA022.isEmpty()) {
                return;
            }
            this.mTigonObservable = new TigonObservable(tigonXplatService, false, false, executor, (InterfaceC76483fP[]) setA02.toArray(new InterfaceC76483fP[0]), (InterfaceC76253eq[]) setA022.toArray(new InterfaceC76253eq[0]));
        }
    }

    /* renamed from: _UL__ULSEP_com_facebook_http_internal_tigonengine_TigonHttpClientAdapterImpl_ULSEP_FACTORY_METHOD */
    public static final TigonHttpClientAdapterImpl m66xbc5c8f1e(int i, C45U c45u, Object obj) {
        return new TigonHttpClientAdapterImpl();
    }

    public static int convertToHttpPriority(RequestPriority requestPriority) {
        int iOrdinal = requestPriority.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? 7 : 3;
        }
        return 0;
    }

    private synchronized void notifyAbortAllListeners() {
        Iterator it = this.mAbortAllListeners.iterator();
        while (it.hasNext()) {
            ((C3QA) ((InterfaceC75333cs) it.next())).A00.A01();
        }
    }

    public void abortOutstandingRequests() {
        ((TigonXplatService) this.mTigonService.get()).cancelAllRequests();
        notifyAbortAllListeners();
    }

    public synchronized void addAbortAllListener(InterfaceC75333cs interfaceC75333cs) {
        this.mAbortAllListeners.add(interfaceC75333cs);
    }

    public void cancel(int i) {
        TigonRequestToken tigonRequestToken;
        C61392qQ c61392qQA00 = this.mRequestStates.A00(i);
        if (c61392qQA00 == null || (tigonRequestToken = c61392qQA00.A04) == null) {
            return;
        }
        tigonRequestToken.cancel();
    }

    public void changeHttpPriority(int i, RequestPriority requestPriority, boolean z) {
        TigonRequestToken tigonRequestToken;
        C61392qQ c61392qQA00 = this.mRequestStates.A00(i);
        if (c61392qQA00 == null || (tigonRequestToken = c61392qQA00.A04) == null) {
            return;
        }
        tigonRequestToken.changeHttpPriority(convertToHttpPriority(requestPriority), z);
    }

    public void cleanup(int i) {
        C60242oK c60242oK = this.mRequestStates;
        synchronized (c60242oK) {
            if (c60242oK.A00(i) != null) {
                c60242oK.A00.delete(i);
            }
        }
    }

    public void executeAsync(C61402qR c61402qR, SettableFuture settableFuture) {
        int iPosition;
        RequestWrapper requestWrapperA00 = ((C61572qm) this.mFbHttpRequestPreProcessor.get()).A00(c61402qR);
        int i = c61402qR.A03;
        C48S c48s = c61402qR.A08;
        String str = c61402qR.A0E;
        C61562ql c61562ql = (C61562ql) this.mRequestBuilder.get();
        try {
            TigonBodyProvider tigonBodyProviderA03 = c61562ql.A03(str, requestWrapperA00);
            ByteBuffer[] byteBufferArr = null;
            C42R c42rA01 = tigonBodyProviderA03 == null ? C61562ql.A01(requestWrapperA00) : null;
            FlowObserverRequestInfo flowObserverRequestInfo = new FlowObserverRequestInfo((C60252oL) this.mTigonFlowStateContoller.get(), requestWrapperA00, (TigonSamplingPolicy) this.mTigonSamplingPolicy.get(), c48s, (List) c61402qR.A0C.orNull());
            CallerContext callerContext = c61402qR.A06;
            C61362qM c61362qM = new C61362qM(c48s, this, callerContext != null ? callerContext.A0G() : "", i);
            TigonXplatService tigonXplatService = (TigonXplatService) this.mTigonService.get();
            C61392qQ c61392qQA01 = this.mRequestStates.A01(flowObserverRequestInfo, tigonXplatService, settableFuture, str, c61402qR.A01(), i);
            try {
                TigonRequestBuilder.TigonRequestImpl tigonRequestImplA04 = c61562ql.A04(c61402qR, new C61262qA(), -1);
                flowObserverRequestInfo.onAdded(tigonRequestImplA04, i);
                ExecutorService executorService = (ExecutorService) this.mBackgroundExecutor.get();
                if (tigonBodyProviderA03 != null) {
                    TigonRequestToken tigonRequestTokenSendRequest = tigonXplatService.sendRequest(tigonRequestImplA04, tigonBodyProviderA03, c61362qM, executorService);
                    synchronized (c61392qQA01) {
                        try {
                            c61392qQA01.A04 = tigonRequestTokenSendRequest;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (c42rA01 == null) {
                    iPosition = 0;
                } else {
                    if (c42rA01.A01) {
                        ArrayList arrayList = c42rA01.A00;
                        if (arrayList.size() != 1 || ((Buffer) arrayList.get(0)).remaining() != 0) {
                            Preconditions.checkState(false);
                            throw C0RU.createAndThrow();
                        }
                    }
                    ArrayList arrayList2 = c42rA01.A00;
                    byteBufferArr = (ByteBuffer[]) arrayList2.toArray(new ByteBuffer[arrayList2.size()]);
                    iPosition = 0;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        iPosition += ((Buffer) arrayList2.get(i2)).position();
                    }
                }
                TigonRequestToken tigonRequestTokenSendRequest2 = tigonXplatService.sendRequest(tigonRequestImplA04, byteBufferArr, iPosition, c61362qM, executorService);
                synchronized (c61392qQA01) {
                    try {
                        c61392qQA01.A04 = tigonRequestTokenSendRequest2;
                    } catch (Throwable th2) {
                    }
                }
            } catch (Exception e) {
                settableFuture.setException(e);
                if (c61392qQA01.A04 == null) {
                    cleanup(i);
                }
            }
        } catch (IOException e2) {
            settableFuture.setException(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getInternalDebugState() {
        int i;
        SparseArray sparseArray;
        boolean zA1O;
        boolean z;
        boolean z2;
        C60242oK c60242oK = this.mRequestStates;
        ImmutableList.Builder builder = ImmutableList.builder();
        synchronized (c60242oK) {
            i = 0;
            int i2 = 0;
            while (true) {
                sparseArray = c60242oK.A00;
                if (i2 >= sparseArray.size()) {
                    break;
                }
                builder.add(sparseArray.valueAt(i2));
                i2++;
            }
        }
        C4GG it = builder.build().iterator();
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            C61392qQ c61392qQ = (C61392qQ) next;
            synchronized (next) {
                zA1O = AnonymousClass001.A1O(c61392qQ.A00);
            }
            if (zA1O) {
                i++;
            } else {
                synchronized (next) {
                    z = c61392qQ.A00 == 1;
                }
                if (z) {
                    i3++;
                } else {
                    synchronized (next) {
                        byte b = c61392qQ.A00;
                        if (b != 2) {
                            z2 = b == 3;
                        }
                    }
                    if (z2) {
                        i4++;
                    }
                }
            }
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("TigonRequestStates:");
        sbA0o.append(" outstanding(");
        sbA0o.append(sparseArray.size());
        sbA0o.append(")");
        sbA0o.append(" waiting(");
        sbA0o.append(i);
        sbA0o.append(")");
        sbA0o.append(" handling(");
        sbA0o.append(i3);
        sbA0o.append(")");
        sbA0o.append(" handled(");
        sbA0o.append(i4);
        sbA0o.append(")");
        return AnonymousClass001.A0e("\n", sbA0o);
    }

    public void init() {
    }

    public boolean isAvailable() {
        return ((TigonXplatService) this.mTigonService.get()).isAvailable();
    }

    public int numPendingRequests() {
        int size;
        C60242oK c60242oK = this.mRequestStates;
        synchronized (c60242oK) {
            size = c60242oK.A00.size();
        }
        return size;
    }

    public void updateHttpPriorityContext(int i, HttpPriorityContext httpPriorityContext) {
        TigonRequestToken tigonRequestToken;
        C61392qQ c61392qQA00 = this.mRequestStates.A00(i);
        if (c61392qQA00 == null || (tigonRequestToken = c61392qQA00.A04) == null) {
            return;
        }
        tigonRequestToken.updateHttpPriorityContext(httpPriorityContext);
    }
}
