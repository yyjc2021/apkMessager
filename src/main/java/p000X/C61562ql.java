package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.Execution;
import com.facebook.tigon.TigonBodyProvider;
import com.facebook.tigon.TigonBodyStream;
import com.facebook.tigon.TigonXplatBodyProvider;
import com.facebook.tigon.TigonXplatTailingFileBodyProvider;
import com.facebook.tigon.iface.FacebookLoggingRequestInfo;
import com.facebook.tigon.iface.RedirectRequestInfo;
import com.facebook.tigon.iface.TigonRequestBuilder;
import com.facebook.tigon.requestprioritization.FBHttpPriorityContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.Executor;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.impl.client.RequestWrapper;

/* renamed from: X.2ql */
/* loaded from: classes2.dex */
public final class C61562ql {
    public AndroidAsyncExecutorFactory A00;
    public Executor A01;
    public final C0M4 A05 = new C271818c(66313);
    public final C0M4 A04 = new C271818c(65786);
    public final C0M4 A03 = new C271818c(16386);
    public final C0M4 A08 = new C271818c(98394);
    public final C0M4 A06 = new C271818c(16919);
    public final C0M4 A07 = new C271818c(16907);
    public final C0M4 A02 = new C271818c(67712);

    @NeverInline
    private C1AL A00(String str) {
        C0M4 c0m4 = this.A03;
        if (c0m4.get() != null) {
            return ((InterfaceC89034De) c0m4.get()).AKJ(EnumC275319x.A01, str, 10);
        }
        C18960nH.A0G("VideoUploadExecutor", "null combinedThreadPool");
        throw AnonymousClass001.A0P("null combinedThreadPool");
    }

    public static C42R A01(HttpRequest httpRequest) throws IOException {
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) httpRequest;
            if (httpEntityEnclosingRequest.getEntity() != null) {
                HttpEntity entity = httpEntityEnclosingRequest.getEntity();
                long contentLength = entity.getContentLength();
                boolean z = contentLength <= 2147483647L;
                if (!z) {
                    Preconditions.checkArgument(z, "Unexpected request length while extracting body: %d", contentLength);
                    throw C0RU.createAndThrow();
                }
                if (contentLength != 0) {
                    C42R c42r = contentLength < 0 ? new C42R() : new C42R((int) contentLength);
                    entity.writeTo(c42r);
                    return c42r;
                }
            }
        }
        return null;
    }

    public static void A02(TigonRequestBuilder tigonRequestBuilder, Header header) {
        tigonRequestBuilder.addHeader(header.getName(), header.getValue() != null ? header.getValue() : "");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TigonBodyProvider A03(String str, HttpRequest httpRequest) {
        Executor executorA14;
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory;
        TigonXplatTailingFileBodyProvider tigonXplatTailingFileBodyProvider = null;
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) httpRequest;
            if (httpEntityEnclosingRequest.getEntity() != null) {
                HttpEntity entity = httpEntityEnclosingRequest.getEntity();
                if (entity instanceof C42O) {
                    if (entity.getContentLength() >= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
                        TigonXplatBodyProvider tigonXplatBodyProvider = TigonXplatBodyProvider.$redex_init_class;
                        synchronized (this) {
                            if (!str.contains("Resumable-Upload") || this.A03.get() == null) {
                                executorA14 = C18N.A14(this.A05);
                            } else {
                                executorA14 = this.A01;
                                if (executorA14 == null) {
                                    try {
                                        executorA14 = A00("VideoUploadEntityExecutor");
                                        this.A01 = executorA14;
                                    } catch (IllegalStateException unused) {
                                        executorA14 = C18N.A14(this.A05);
                                        this.A01 = executorA14;
                                    }
                                }
                            }
                        }
                        return new C677335j(executorA14, entity, (int) C18P.A0N((Context) ((C58822kk) this.A08.get()).A00.get()).A22);
                    }
                } else if (entity instanceof C42P) {
                    C42P c42p = (C42P) entity;
                    C38F c38fA01 = c42p.A01();
                    C3EX c3ex = TigonXplatTailingFileBodyProvider.Companion;
                    String path = c38fA01.getPath();
                    synchronized (this) {
                        if (!str.contains("Resumable-Upload") || this.A03.get() == null) {
                            androidAsyncExecutorFactory = (AndroidAsyncExecutorFactory) this.A04.get();
                        } else {
                            androidAsyncExecutorFactory = this.A00;
                            if (androidAsyncExecutorFactory == null) {
                                try {
                                    AndroidAsyncExecutorFactory androidAsyncExecutorFactory2 = AndroidAsyncExecutorFactory.$redex_init_class;
                                    androidAsyncExecutorFactory = new AndroidAsyncExecutorFactory(A00("VideoUploadExecutorFactory"));
                                    this.A00 = androidAsyncExecutorFactory;
                                } catch (IllegalStateException unused2) {
                                    androidAsyncExecutorFactory = (AndroidAsyncExecutorFactory) this.A04.get();
                                    this.A00 = androidAsyncExecutorFactory;
                                }
                            }
                        }
                    }
                    int iA00 = c42p.A00();
                    C24750yX.A0H(path, 1, androidAsyncExecutorFactory);
                    tigonXplatTailingFileBodyProvider = new TigonXplatTailingFileBodyProvider();
                    tigonXplatTailingFileBodyProvider.mHybridData = TigonXplatTailingFileBodyProvider.initHybrid(path, androidAsyncExecutorFactory, iA00, 0, 20480, Constants.LOAD_RESULT_PGO, true);
                    c38fA01.mListener = new C70913Oa(this, tigonXplatTailingFileBodyProvider, httpEntityEnclosingRequest);
                    if (c38fA01.mIsClosed) {
                        tigonXplatTailingFileBodyProvider.close();
                        return tigonXplatTailingFileBodyProvider;
                    }
                } else {
                    if (entity instanceof C42Q) {
                        TigonXplatBodyProvider tigonXplatBodyProvider2 = TigonXplatBodyProvider.$redex_init_class;
                        entity.getContentLength();
                        final C47763Mnn c47763MnnA00 = ((C42Q) entity).A00();
                        return new TigonXplatBodyProvider(c47763MnnA00) { // from class: X.35i
                            public final C47763Mnn A00;

                            {
                                this.A00 = c47763MnnA00;
                                C5RN c5rn = this.mInfo;
                                if (c5rn == null) {
                                    c5rn = new C5RN();
                                    this.mInfo = c5rn;
                                }
                                C5RP c5rp = C5RO.A00;
                                C194979Hm c194979Hm = new C194979Hm(true, false, 9);
                                C24750yX.A0G(c5rp, 0);
                                c5rn.A00.put(c5rp, c194979Hm);
                            }

                            @Override // com.facebook.tigon.TigonBodyProvider
                            public void beginStream(TigonBodyStream tigonBodyStream) {
                                C47763Mnn c47763Mnn = this.A00;
                                C49605NrK c49605NrK = c47763Mnn.A00;
                                c49605NrK.A05 = tigonBodyStream;
                                tigonBodyStream.reportBodyLength(c49605NrK.A0E.intValue());
                                Execution.executeOnNetworkContext(new C46300Lvs(c47763Mnn), 0, 0L, false);
                            }
                        };
                    }
                    if (entity.getContentLength() >= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
                    }
                }
            }
        }
        return tigonXplatTailingFileBodyProvider;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TigonRequestBuilder.TigonRequestImpl A04(C61402qR c61402qR, C61262qA c61262qA, int i) {
        String host;
        int port;
        String str;
        EnumC61312qG enumC61312qG;
        boolean zContains;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        RequestWrapper requestWrapperA00 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323732423201379L) ? ((C61102pq) this.A07.get()).A00(c61402qR) : ((C61572qm) this.A06.get()).A00(c61402qR);
        TigonRequestBuilder tigonRequestBuilder = new TigonRequestBuilder(requestWrapperA00.getMethod(), requestWrapperA00.getURI().toString());
        tigonRequestBuilder.startupStatusOnAdded = -1;
        tigonRequestBuilder.addedToMiddlewareSinceEpochMS = c61402qR.A04;
        C4M1 c4m1 = c61402qR.A0B;
        if (c4m1 != null) {
            C61302qF c61302qF = AbstractC61222q5.A08;
            C61272qB c61272qB = new C61272qB();
            c61272qB.A01.put(c4m1.A04, c4m1);
            tigonRequestBuilder.addLayerInformation(c61302qF, c61272qB);
        }
        for (Header header : requestWrapperA00.getAllHeaders()) {
            A02(tigonRequestBuilder, header);
        }
        URI uri = requestWrapperA00.getURI();
        if (uri == null) {
            host = null;
            port = -1;
        } else {
            host = uri.getHost();
            port = uri.getPort();
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36310641379902536L)) {
            String strBGD = mobileConfigUnsafeContext.BGD(36873591333257353L);
            if (!strBGD.isEmpty() && host != null && (host.endsWith(AnonymousClass000.A00(161)) || host.endsWith(".facebook.com"))) {
                tigonRequestBuilder.addHeader("x-fb-session-gk", strBGD);
            }
        }
        if (requestWrapperA00.getFirstHeader("Host") == null && host != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(host);
            if (port != -1) {
                sb.append(":");
                sb.append(port);
            }
            tigonRequestBuilder.addHeader("Host", sb.toString());
        }
        if (requestWrapperA00.getFirstHeader("User-Agent") == null) {
            tigonRequestBuilder.addHeader("User-Agent", (String) AbstractC272018e.A05(98450));
        }
        if (requestWrapperA00 instanceof HttpEntityEnclosingRequest) {
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) requestWrapperA00;
            if (httpEntityEnclosingRequest.getEntity() != null) {
                HttpEntity entity = httpEntityEnclosingRequest.getEntity();
                if (entity.isChunked() || entity.getContentLength() < 0) {
                    tigonRequestBuilder.addHeader("Transfer-Encoding", "chunked");
                } else {
                    tigonRequestBuilder.addHeader("Content-Length", String.valueOf(entity.getContentLength()));
                }
                if (entity.getContentEncoding() != null) {
                    A02(tigonRequestBuilder, entity.getContentEncoding());
                }
                if (entity.getContentType() != null) {
                    A02(tigonRequestBuilder, entity.getContentType());
                }
            }
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext2.Ac4(36322345148828491L)) {
            String strBGD2 = mobileConfigUnsafeContext2.BGD(36885295102363247L);
            String strBGD3 = mobileConfigUnsafeContext2.BGD(36885295102166638L);
            if (!strBGD3.isEmpty()) {
                if (!strBGD2.isEmpty()) {
                    strBGD2 = AbstractC10760Rg.A0Z(strBGD2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                strBGD2 = AbstractC10760Rg.A0Z(strBGD2, strBGD3);
            }
            if (!strBGD2.isEmpty() && host != null) {
                tigonRequestBuilder.addHeader("x-fb-tasos-td-config", strBGD2);
            }
            C61542qj c61542qj = (C61542qj) this.A02.get();
            synchronized (c61542qj) {
                zContains = c61542qj.A01.contains(c61542qj.A00);
            }
            if (zContains) {
                tigonRequestBuilder.addHeader("x-fb-traffic-telemetry", "logging-upsample:1,");
            }
        }
        C61532qi c61532qi = new C61532qi();
        CallerContext callerContext = c61402qR.A06;
        if (callerContext != null) {
            Map map = callerContext.A06;
            if (map != null) {
                C52792Wy c52792Wy = new C52792Wy(map);
                c61532qi.A00.putAll(c52792Wy);
                String str2 = (String) c52792Wy.get("purpose");
                if (str2 != null) {
                    switch (str2.hashCode()) {
                        case -1288666633:
                            if (str2.equals("prefetch")) {
                                enumC61312qG = EnumC61312qG.A05;
                                break;
                            } else {
                                enumC61312qG = EnumC61312qG.A04;
                                break;
                            }
                        case -795012128:
                            if (str2.equals("warmup")) {
                                enumC61312qG = EnumC61312qG.A07;
                                break;
                            }
                            break;
                        case 97322682:
                            if (str2.equals("fetch")) {
                                enumC61312qG = EnumC61312qG.A03;
                                break;
                            }
                            break;
                        case 1085444827:
                            if (str2.equals("refresh")) {
                                enumC61312qG = EnumC61312qG.A06;
                                break;
                            }
                            break;
                    }
                    tigonRequestBuilder.purpose = enumC61312qG;
                }
            }
        }
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A06, c61532qi);
        C61302qF c61302qF2 = AbstractC61222q5.A01;
        String str3 = c61402qR.A0E;
        String strA0G = XplatRemoteAsset.UNKNOWN;
        if (callerContext == null) {
            str = XplatRemoteAsset.UNKNOWN;
        } else {
            str = callerContext.A02;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            strA0G = callerContext.A0G();
        }
        tigonRequestBuilder.addLayerInformation(c61302qF2, new FacebookLoggingRequestInfo(str3, str, strA0G));
        tigonRequestBuilder.retryable = c61402qR.A0J;
        tigonRequestBuilder.replaySafe = c61402qR.A0D == C0RG.A01;
        tigonRequestBuilder.setRequestCategory(c61402qR.A09);
        tigonRequestBuilder.setConnectionTimeoutMS(c61402qR.A00);
        tigonRequestBuilder.setIdleTimeoutMS(c61402qR.A01);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A02, new C61622qr(2, new C61372qO("", null), c61402qR.A0G));
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A04, !HttpClientParams.isRedirecting(requestWrapperA00.getParams()) ? new RedirectRequestInfo(false, -1) : new RedirectRequestInfo(true, i));
        long j = c61402qR.A05;
        if (j > 0) {
            tigonRequestBuilder.setRequestTimeoutMS(j);
        }
        tigonRequestBuilder.httpPriority = c61262qA;
        Map map2 = c61402qR.A0F;
        C61252q9 c61252q9 = FBHttpPriorityContext.Companion;
        FBHttpPriorityContext fBHttpPriorityContextA00 = C61252q9.A00(c61402qR);
        this.A08.get();
        tigonRequestBuilder.httpPriorityContext = fBHttpPriorityContextA00;
        if (map2 != null && !map2.isEmpty()) {
            tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A05, new C61502qf(map2));
        }
        return new TigonRequestBuilder.TigonRequestImpl(tigonRequestBuilder);
    }
}
