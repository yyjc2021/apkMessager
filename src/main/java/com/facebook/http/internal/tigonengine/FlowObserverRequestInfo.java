package com.facebook.http.internal.tigonengine;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.fury.context.ReqContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.http.networkstatelogger.NetworkStateLogger;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceEventType;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.iface.FacebookLoggingRequestInfo;
import com.facebook.tigon.iface.TigonRequest;
import com.facebook.tigon.iface.TigonSamplingPolicy;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC61222q5;
import p000X.AbstractC86003zR;
import p000X.AnonymousClass001;
import p000X.C03H;
import p000X.C0GM;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C48S;
import p000X.C56912gl;
import p000X.C57672iA;
import p000X.C60252oL;
import p000X.C61462qZ;
import p000X.C61492qe;
import p000X.C61582qn;
import p000X.C85913zI;
import p000X.C85943zL;
import p000X.C85983zP;
import p000X.C85993zQ;
import p000X.C86013zS;
import p000X.C86033zW;
import p000X.C86043zX;
import p000X.C86063zZ;
import p000X.EnumC61472qa;
import p000X.InterfaceC75963eF;
import p000X.InterfaceC76393fF;
import p000X.InterfaceC76443fK;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class FlowObserverRequestInfo implements HttpContext, CallerContextable {
    public static final String EXCEPTION_FMT = "Observers should not throw! %s threw an exception in %s call";
    public static final String TAG = "FlowObserverRequestInfo";
    public final HttpUriRequest mApacheRequest;
    public HttpResponse mApacheResponse;
    public Set mFlowObservers;
    public C61462qZ mHttpFlowStatistics;
    public final C48S mHttpWireCallback;
    public TigonRequest mOriginalRequest;
    public List mRequestHttpFlowStatisticsCapture;
    public TigonRequest mSentRequest;
    public boolean mStartedInvoked;
    public final C60252oL mTigonFlowStateController;
    public Set mTigonLoggers;
    public TigonSamplingPolicy mTigonSamplingPolicy;
    public int mAttempt = 0;
    public int mTowerIdAtStart = -1;
    public TigonError mTigonError = TigonError.None;
    public final HashMap mContextMap = new HashMap(2);

    public FlowObserverRequestInfo(C60252oL c60252oL, HttpUriRequest httpUriRequest, TigonSamplingPolicy tigonSamplingPolicy, C48S c48s, List list) {
        this.mTigonFlowStateController = c60252oL;
        this.mApacheRequest = httpUriRequest;
        this.mTigonSamplingPolicy = tigonSamplingPolicy;
        this.mHttpWireCallback = c48s;
        this.mRequestHttpFlowStatisticsCapture = list;
    }

    private void decorateStatistics(C85983zP c85983zP, String str) throws NumberFormatException {
        boolean z;
        C61462qZ c61462qZ = this.mHttpFlowStatistics;
        Object obj = c61462qZ;
        if (c61462qZ != null) {
            Object obj2 = c61462qZ.A08;
            obj = obj2;
            if (obj2 != null) {
                Object obj3 = this.mOriginalRequest;
                obj = obj3;
                if (obj3 != null) {
                    C86013zS c86013zS = AbstractC86003zR.A03;
                    C85943zL c85943zL = (C85943zL) c85983zP.A00(c86013zS);
                    EnumC61472qa enumC61472qaRequestCategory = this.mOriginalRequest.requestCategory();
                    EnumC61472qa enumC61472qa = EnumC61472qa.A0F;
                    if (enumC61472qaRequestCategory == enumC61472qa) {
                        C60252oL c60252oL = this.mTigonFlowStateController;
                        Object objA00 = c85983zP.A00(AbstractC86003zR.A00);
                        if (objA00 != null) {
                            c60252oL.mAppNetSessionIdInfo.set(objA00);
                        }
                        C85943zL c85943zL2 = (C85943zL) c85983zP.A00(c86013zS);
                        if (c85943zL2 != null) {
                            Map map = c85943zL2.A01;
                            c60252oL.mClientPublicAddress.set(map.get(TraceFieldType.ClientPublicAddr));
                            c60252oL.mServerCluster.set(map.get(TraceFieldType.ServerCluster));
                            c60252oL.mServerHostEnc.set(map.get(TraceFieldType.ServerHostEnc));
                            c60252oL.mServerDatetime.set(map.get(TraceFieldType.ServerDatetime));
                            if (!AbstractC29281Ij.A0A((CharSequence) map.get(TraceFieldType.HostName)) && !AbstractC29281Ij.A0A((CharSequence) map.get(TraceFieldType.ServerAddr))) {
                                c60252oL.A09.put(map.get(TraceFieldType.HostName), map.get(TraceFieldType.ServerAddr));
                            }
                            C85913zI c85913zI = (C85913zI) c85983zP.A00(AbstractC86003zR.A0A);
                            if (c85913zI != null) {
                                String str2 = (String) c85913zI.A00.get("rmd_original_hostname");
                                if (!AbstractC29281Ij.A0A(str2) && !AbstractC29281Ij.A0A((CharSequence) map.get(TraceFieldType.ServerAddr))) {
                                    c60252oL.A09.put(str2, map.get(TraceFieldType.ServerAddr));
                                }
                            }
                        }
                    }
                    if (c85943zL != null) {
                        Map map2 = c85943zL.A01;
                        if (map2.get(TraceFieldType.RspBodyCompSize) != null && map2.get(TraceEventType.ResponseBodyRead) != null && map2.get(TraceFieldType.RTT) != null) {
                            C60252oL c60252oL2 = this.mTigonFlowStateController;
                            boolean z2 = this.mOriginalRequest.requestCategory() == enumC61472qa;
                            int i = Integer.parseInt((String) map2.get(TraceFieldType.RspBodyCompSize));
                            long j = Long.parseLong((String) map2.get(TraceEventType.ResponseBodyRead));
                            long j2 = Long.parseLong((String) map2.get(TraceFieldType.RTT));
                            if (!z2) {
                                c60252oL2.A02.A00(i, j);
                            }
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                            FbUserSession fbUserSession = C19p.A07;
                            ((C57672iA) c60252oL2.A08.get()).A01(C1BN.A06(interfaceC90234Iy), j2);
                        }
                        if (map2.get(TraceFieldType.ReqHeaderSize) != null) {
                            this.mHttpFlowStatistics.requestHeaderBytes.A00 = Long.parseLong((String) map2.get(TraceFieldType.ReqHeaderSize));
                        }
                        if (map2.get(TraceFieldType.ReqBodySize) != null) {
                            this.mHttpFlowStatistics.requestBodyBytes.A00 = Long.parseLong((String) map2.get(TraceFieldType.ReqBodySize));
                        }
                        if (map2.get(TraceFieldType.RspHeaderSize) != null) {
                            this.mHttpFlowStatistics.responseHeaderBytes.A00 = Long.parseLong((String) map2.get(TraceFieldType.RspHeaderSize));
                        }
                        if (map2.get(TraceFieldType.RspBodyCompSize) != null) {
                            this.mHttpFlowStatistics.responseBodyBytes.A00 = Long.parseLong((String) map2.get(TraceFieldType.RspBodyCompSize));
                        }
                        if (map2.get(TraceFieldType.RspBodySize) != null) {
                            this.mHttpFlowStatistics.bytesReadByApp.A00 = Long.parseLong((String) map2.get(TraceFieldType.RspBodySize));
                        }
                        if (map2.get(TraceFieldType.TTFB) != null) {
                            this.mHttpFlowStatistics.A00 = Long.parseLong((String) map2.get(TraceFieldType.TTFB));
                        }
                        if (map2.get(TraceFieldType.TTLB) != null) {
                            this.mHttpFlowStatistics.A01 = Long.parseLong((String) map2.get(TraceFieldType.TTLB));
                        }
                        if (map2.get(TraceFieldType.ServerUpstreamLatency) != null) {
                            this.mHttpFlowStatistics.A02 = Long.parseLong((String) map2.get(TraceFieldType.ServerUpstreamLatency));
                        }
                        if (map2.get(TraceFieldType.Cwnd) != null) {
                            Long.parseLong((String) map2.get(TraceFieldType.Cwnd));
                        }
                        if (map2.get(TraceFieldType.CwndBytes) != null) {
                            Long.parseLong((String) map2.get(TraceFieldType.CwndBytes));
                        }
                        if (!AbstractC29281Ij.A0A((CharSequence) map2.get(TraceFieldType.ClientPublicAddr))) {
                            map2.get(TraceFieldType.ClientPublicAddr);
                        }
                        if (!AbstractC29281Ij.A0A((CharSequence) map2.get(TraceFieldType.ServerAddr))) {
                            this.mHttpFlowStatistics.A05 = (String) map2.get(TraceFieldType.ServerAddr);
                        }
                        if (!AbstractC29281Ij.A0A((CharSequence) map2.get(TraceFieldType.HostName))) {
                            this.mHttpFlowStatistics.A04 = (String) map2.get(TraceFieldType.HostName);
                        }
                        this.mHttpFlowStatistics.A03 = TriState.valueOf(Boolean.parseBoolean((String) map2.get(TraceFieldType.NewSession)));
                        NetworkStateLogger networkStateLogger = (NetworkStateLogger) this.mTigonFlowStateController.A07.get();
                        synchronized (networkStateLogger) {
                            z = networkStateLogger.A0C;
                        }
                        if (z) {
                            C60252oL c60252oL3 = this.mTigonFlowStateController;
                            String strA0c = AnonymousClass001.A0c(TraceFieldType.ClientPublicAddr, map2);
                            NetworkStateLogger networkStateLogger2 = (NetworkStateLogger) c60252oL3.A07.get();
                            synchronized (networkStateLogger2) {
                                if (networkStateLogger2.A0C && strA0c != null && !strA0c.isEmpty()) {
                                    networkStateLogger2.A04 = strA0c;
                                }
                            }
                        }
                    }
                    if (this.mTigonLoggers != null) {
                        TigonSamplingPolicy tigonSamplingPolicy = this.mTigonSamplingPolicy;
                        TigonRequest tigonRequest = this.mSentRequest;
                        if (tigonRequest == null) {
                            tigonRequest = this.mOriginalRequest;
                        }
                        C61582qn c61582qnA00 = C61582qn.A00(this);
                        C61462qZ c61462qZ2 = this.mHttpFlowStatistics;
                        TigonError tigonError = this.mTigonError;
                        C86033zW c86033zWB1j = ((InterfaceC76443fK) this.mTigonFlowStateController.A06.get()).B1j();
                        C86043zX c86043zX = new C86043zX();
                        c86043zX.A06 = tigonSamplingPolicy;
                        c86043zX.A05 = tigonRequest;
                        c86043zX.A02 = c61582qnA00;
                        c86043zX.A00 = c61462qZ2;
                        c86043zX.A04 = c85983zP;
                        c86043zX.A03 = tigonError;
                        c86043zX.A07 = str;
                        c86043zX.A01 = c86033zWB1j;
                        Iterator it = this.mTigonLoggers.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC75963eF) it.next()).Bh3(c86043zX);
                        }
                        return;
                    }
                    return;
                }
            }
        }
        Preconditions.checkNotNull(obj);
        throw C0RU.createAndThrow();
    }

    private void kickOffObserverFlows() {
        C60252oL c60252oL = this.mTigonFlowStateController;
        C61462qZ c61462qZ = new C61462qZ(c60252oL.A00, this.mHttpWireCallback, c60252oL.A01);
        C0M4 c0m4 = c60252oL.A04;
        c61462qZ.A07 = ((FbNetworkManager) c0m4.get()).A0J();
        c61462qZ.A06 = ((FbNetworkManager) c0m4.get()).A0I();
        ((FbNetworkManager) c0m4.get()).A0K();
        c61462qZ.A09 = ((FbNetworkManager) c0m4.get()).A0U();
        this.mHttpFlowStatistics = c61462qZ;
        List list = this.mRequestHttpFlowStatisticsCapture;
        if (list != null) {
            list.add(c61462qZ);
        }
        this.mStartedInvoked = false;
        this.mTigonLoggers = C272118f.A02(39);
        Set<InterfaceC76393fF> set = (Set) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 23);
        this.mFlowObservers = set;
        for (InterfaceC76393fF interfaceC76393fF : set) {
            if (interfaceC76393fF != null) {
                try {
                    interfaceC76393fF.ABJ(this.mHttpFlowStatistics, this.mApacheRequest, this);
                } catch (Throwable th) {
                    C18960nH.A0K(TAG, EXCEPTION_FMT, th, AnonymousClass001.A0Y(interfaceC76393fF), "beginRequest");
                    throw th;
                }
            }
        }
    }

    private void notifyObserversOfError(IOException iOException) {
        double dAxI;
        Object obj = this.mHttpFlowStatistics;
        if (obj == null || (obj = this.mFlowObservers) == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        if (this.mStartedInvoked) {
            if (this.mTigonError != null && this.mApacheResponse == null) {
                C60252oL c60252oL = this.mTigonFlowStateController;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                C57672iA c57672iA = (C57672iA) c60252oL.A08.get();
                C24750yX.A0G(fbUserSessionA06, 0);
                synchronized (c57672iA) {
                    double[] dArr = c57672iA.A06;
                    dAxI = dArr[6];
                    if (dAxI == 0.0d) {
                        dAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36591819988271280L);
                        dArr[6] = dAxI;
                    }
                }
                if (dAxI > 0.0d) {
                    c57672iA.A01(fbUserSessionA06, dAxI);
                }
            }
            for (InterfaceC76393fF interfaceC76393fF : this.mFlowObservers) {
                if (interfaceC76393fF != null) {
                    try {
                        HttpResponse httpResponse = this.mApacheResponse;
                        interfaceC76393fF.C3T(iOException, httpResponse == null ? "http_client_execute" : "read_response_body", this.mApacheRequest, httpResponse, this);
                    } catch (Throwable th) {
                        C18960nH.A0K(TAG, EXCEPTION_FMT, th, AnonymousClass001.A0Y(interfaceC76393fF), "onError");
                        throw th;
                    }
                }
            }
        }
    }

    private void updateFlowStatisticsInternal(C85983zP c85983zP, IOException iOException) throws NumberFormatException {
        updateFlowStatistics(c85983zP, TigonErrorException.convertExceptionToRequestStatus(iOException), TigonErrorException.formatTigonException(iOException));
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        return this.mContextMap.get(str);
    }

    public C61462qZ getHttpFlowStatistics() {
        return this.mHttpFlowStatistics;
    }

    public HttpUriRequest getRequest() {
        return this.mApacheRequest;
    }

    public InputStream interceptResponseStream(InputStream inputStream) {
        Set set = this.mFlowObservers;
        if (set != null && this.mApacheResponse != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        return inputStream;
    }

    public void onAdded(TigonRequest tigonRequest, int i) {
        CallerContext callerContextA08;
        String str;
        String str2;
        FacebookLoggingRequestInfo facebookLoggingRequestInfo = (FacebookLoggingRequestInfo) tigonRequest.getLayerInformation(AbstractC61222q5.A01);
        if (facebookLoggingRequestInfo == null || (str2 = facebookLoggingRequestInfo.callerClass) == null || str2.isEmpty()) {
            callerContextA08 = CallerContext.A08(FlowObserverRequestInfo.class, null);
            if (facebookLoggingRequestInfo == null) {
                str = StrictModeDI.empty;
            }
            new C61582qn(callerContextA08, tigonRequest.requestCategory(), str, RequestPriority.A00.toString()).A01(this);
            this.mOriginalRequest = tigonRequest;
            kickOffObserverFlows();
        }
        callerContextA08 = CallerContext.A0C(str2, facebookLoggingRequestInfo.analyticsTag);
        str = facebookLoggingRequestInfo.logName;
        new C61582qn(callerContextA08, tigonRequest.requestCategory(), str, RequestPriority.A00.toString()).A01(this);
        this.mOriginalRequest = tigonRequest;
        kickOffObserverFlows();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [org.apache.http.HttpRequest, org.apache.http.client.methods.HttpUriRequest] */
    public void onEOM(C85983zP c85983zP) throws NumberFormatException {
        if (this.mFlowObservers == null || this.mApacheResponse == null) {
            return;
        }
        C61462qZ c61462qZ = this.mHttpFlowStatistics;
        C61462qZ c61462qZ2 = c61462qZ;
        if (c61462qZ != null) {
            ?? r0 = this.mApacheRequest;
            c61462qZ2 = r0;
            if (r0 != 0) {
                r0.getParams().getLongParameter("fb_request_tailing_wait_time", 0L);
                this.mTigonError = TigonError.None;
                updateFlowStatisticsInternal(c85983zP, null);
                for (InterfaceC76393fF interfaceC76393fF : this.mFlowObservers) {
                    if (interfaceC76393fF != null) {
                        try {
                            interfaceC76393fF.ClJ(this.mApacheResponse, this);
                        } catch (Throwable th) {
                            C18960nH.A0K(TAG, EXCEPTION_FMT, th, AnonymousClass001.A0Y(interfaceC76393fF), "receivedResponseBody");
                            throw th;
                        }
                    }
                }
                return;
            }
        }
        Preconditions.checkNotNull(c61462qZ2);
        throw C0RU.createAndThrow();
    }

    public void onError(C85983zP c85983zP, IOException iOException) throws NumberFormatException {
        if (this.mFlowObservers != null) {
            TigonError tigonErrorA00 = C85993zQ.A00(iOException);
            if (tigonErrorA00 != null) {
                this.mTigonError = tigonErrorA00;
            }
            updateFlowStatisticsInternal(c85983zP, iOException);
            notifyObserversOfError(iOException);
        }
    }

    public void onResponse(HttpResponse httpResponse) {
        Set<InterfaceC76393fF> set = this.mFlowObservers;
        if (set != null) {
            this.mApacheResponse = httpResponse;
            for (InterfaceC76393fF interfaceC76393fF : set) {
                if (interfaceC76393fF != null) {
                    try {
                        interfaceC76393fF.ClK(this.mApacheResponse, this);
                    } catch (Throwable th) {
                        C18960nH.A0K(TAG, EXCEPTION_FMT, th, AnonymousClass001.A0Y(interfaceC76393fF), "receivedResponseHeaders");
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [org.apache.http.HttpRequest, org.apache.http.client.methods.HttpUriRequest] */
    public void onStarted(TigonRequest tigonRequest) {
        int iA0S;
        this.mSentRequest = tigonRequest;
        for (Map.Entry entry : tigonRequest.headers().entrySet()) {
            this.mApacheRequest.setHeader((String) entry.getKey(), (String) entry.getValue());
        }
        if (this.mFlowObservers != null) {
            C61462qZ c61462qZ = this.mHttpFlowStatistics;
            C61462qZ c61462qZ2 = c61462qZ;
            if (c61462qZ != null) {
                this.mStartedInvoked = true;
                this.mTigonFlowStateController.A00.now();
                ?? r0 = this.mApacheRequest;
                c61462qZ2 = r0;
                if (r0 != 0) {
                    r0.getParams().getLongParameter("fb_request_creation_time", 0L);
                    C61492qe c61492qe = (C61492qe) tigonRequest.getLayerInformation(AbstractC61222q5.A07);
                    if (c61492qe != null && c61492qe.A03) {
                        C86063zZ c86063zZ = (C86063zZ) this.mTigonFlowStateController.A05.get();
                        ReqContext reqContextA04 = C03H.A04("TigonLogUtils", 0);
                        try {
                            if (C86063zZ.A01(c86063zZ)) {
                                iA0S = ((C56912gl) C273418w.A0D(c86063zZ.A02)).A00().A0S();
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                            } else {
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                iA0S = -1;
                            }
                            this.mTowerIdAtStart = iA0S;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                C0GM.A00(reqContextA04, th);
                                throw th2;
                            }
                        }
                    }
                    for (InterfaceC76393fF interfaceC76393fF : this.mFlowObservers) {
                        if (interfaceC76393fF != null) {
                            try {
                                interfaceC76393fF.Ci7(this.mApacheRequest, this);
                            } catch (Throwable th3) {
                                C18960nH.A0K(TAG, EXCEPTION_FMT, th3, AnonymousClass001.A0Y(interfaceC76393fF), "preRequestSend");
                                throw th3;
                            }
                        }
                    }
                    return;
                }
            }
            Preconditions.checkNotNull(c61462qZ2);
            throw C0RU.createAndThrow();
        }
    }

    public void onWillRetry(TigonError tigonError, C85983zP c85983zP, int i) throws NumberFormatException {
        try {
        } catch (IllegalStateException e) {
            C18N.A0I(this.mTigonFlowStateController.A03).DBK("Tigon retry state", String.format(Locale.US, "att:%d/%d", AnonymousClass001.A1a(Integer.valueOf(i), this.mAttempt)), e, 1);
        }
        if (i != this.mAttempt) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        TigonErrorException tigonErrorException = new TigonErrorException(tigonError);
        this.mTigonError = tigonError;
        updateFlowStatisticsInternal(c85983zP, tigonErrorException);
        notifyObserversOfError(tigonErrorException);
        this.mAttempt++;
        this.mApacheResponse = null;
        kickOffObserverFlows();
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object removeAttribute(String str) {
        return this.mContextMap.remove(str);
    }

    @Override // org.apache.http.protocol.HttpContext
    public void setAttribute(String str, Object obj) {
        this.mContextMap.put(str, obj);
    }

    public void updateFlowStatistics(C85983zP c85983zP, String str, String str2) throws NumberFormatException {
        Preconditions.checkNotNull(this.mHttpFlowStatistics);
        this.mHttpFlowStatistics.A08 = str;
        if (c85983zP != null) {
            decorateStatistics(c85983zP, str2);
        }
    }
}
