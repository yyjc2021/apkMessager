package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.msys.appstatecache.AppStateTracker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.DataTask;
import com.facebook.msys.mci.DataTaskListener;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NetworkUtils;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.msys.mci.UrlRequest;
import com.facebook.msys.mci.UrlResponse;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.tigon.TigonErrorException;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;

/* renamed from: X.1bI */
/* loaded from: classes2.dex */
public final class C33091bI implements CallerContextable {
    public static final String __redex_internal_original_name = "TigonNetworkSessionListenerManager";
    public int A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final InterfaceC90164Io A09;
    public final DataTaskListener A0A;
    public final Map A0B = Collections.synchronizedMap(AnonymousClass001.A0w());
    public final Random A0C;
    public final boolean A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final File A0I;
    public final String A0J;

    public C33091bI(Context context, FbUserSession fbUserSession, String str, Random random) {
        this.A0J = str;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A09 = interfaceC90164IoA08;
        this.A0H = C271818c.A00(65687);
        this.A0I = AbstractC28831Gk.A00(context).AZT(null, 1488457487);
        this.A0G = C271818c.A00(16900);
        this.A06 = C271818c.A00(65824);
        this.A04 = C271818c.A00(68725);
        this.A0F = C271818c.A00(65727);
        C271818c c271818cA00 = C271818c.A00(67424);
        this.A0E = c271818cA00;
        this.A0C = random;
        this.A03 = fbUserSession;
        c271818cA00.get();
        this.A0D = C18N.A1X(C1CO.A0A(fbUserSession), 36315885527181666L);
        this.A05 = C271818c.A00(16413);
        this.A07 = C271818c.A00(131425);
        this.A08 = C271818c.A00(131424);
        this.A01 = C18N.A08(interfaceC90164IoA08, 36594762040609214L);
        this.A02 = C18N.A08(C1CO.A03(), 72623271295583572L);
        this.A0A = new DataTaskListener() { // from class: X.1bJ
            public C33101bJ() {
            }

            @Override // com.facebook.msys.mci.DataTaskListener
            public void onCancelDataTask(String str2, NetworkSession networkSession) {
                InterfaceC76193ee interfaceC76193ee = (InterfaceC76193ee) this.A00.A0B.get(str2);
                if (interfaceC76193ee != null) {
                    interfaceC76193ee.AEH();
                }
            }

            @Override // com.facebook.msys.mci.DataTaskListener
            public void onNewTask(final DataTask dataTask, final NetworkSession networkSession) {
                int i = dataTask.mTaskType;
                if (i != 4) {
                    final C33091bI c33091bI = this.A00;
                    if (c33091bI.A0D && (c33091bI.A01 & (1 << i)) != 0) {
                        final FbUserSession fbUserSession2 = c33091bI.A03;
                        C02M.A05("HTTP.executeNewTaskAsync", 1766058884);
                        ((Executor) c33091bI.A05.get()).execute(new Runnable() { // from class: X.3ya
                            public static final String __redex_internal_original_name = "TigonNetworkSessionListenerManager$2";

                            @Override // java.lang.Runnable
                            public void run() {
                                C33091bI.A04(fbUserSession2, c33091bI, dataTask, networkSession);
                            }
                        });
                        C02M.A00(-1484600432);
                        return;
                    }
                }
                C33091bI c33091bI2 = this.A00;
                C33091bI.A04(c33091bI2.A03, c33091bI2, dataTask, networkSession);
            }

            @Override // com.facebook.msys.mci.DataTaskListener
            public void onUpdateStreamingDataTask(byte[] bArr, String str2, NetworkSession networkSession) {
                InterfaceC76193ee interfaceC76193ee = (InterfaceC76193ee) this.A00.A0B.get(str2);
                if (interfaceC76193ee != null) {
                    try {
                        interfaceC76193ee.BR6(bArr);
                    } catch (IOException e) {
                        C18960nH.A0S(C33091bI.__redex_internal_original_name, e, "Failed to update streaming DataTask.");
                        throw new RejectedExecutionException("Failed to update streaming DataTask.");
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C85723yy A00(FbUserSession fbUserSession, DataTask dataTask, NetworkSession networkSession, UrlRequest urlRequest, ByteArrayOutputStream byteArrayOutputStream, String str, boolean z) throws IOException {
        HttpGet httpGet;
        boolean z2;
        Object next;
        Integer num;
        Object next2;
        Integer num2;
        Object next3;
        Integer numA0e;
        Integer numA0e2;
        HttpEntity c42o;
        urlRequest.getUrl();
        URI uriCreate = URI.create(urlRequest.getUrl());
        String httpMethod = urlRequest.getHttpMethod();
        byte[] httpBody = urlRequest.getHttpBody();
        if (httpMethod.equals("GET")) {
            httpGet = new HttpGet(uriCreate);
        } else {
            if (!httpMethod.equals("POST")) {
                throw AnonymousClass001.A0H(AbstractC10760Rg.A0k("Method '", httpMethod, "' is not supported"));
            }
            HttpPost httpPost = new HttpPost(uriCreate);
            if (httpBody != null) {
                c42o = new ByteArrayEntity(httpBody);
            } else {
                String str2 = dataTask.mContentUrl;
                httpGet = httpPost;
                if (str2 != null) {
                    httpGet = httpPost;
                    if (str2.startsWith("file://")) {
                        File fileA0G = AnonymousClass001.A0G(str2.substring(7));
                        long length = fileA0G.length();
                        Preconditions.checkArgument(length <= 2147483647L, "file is too long");
                        int iMin = length >= 4194304 ? 12 : length >= 2097152 ? (int) Math.min((length / 2097152.0f) * 6.0f, 12.0f) : 6;
                        this.A0E.get();
                        c42o = new C42O(new C49435NoC(this, networkSession, str, length / iMin, length), fileA0G, 0, (int) length, C18N.A08(C1CO.A0B(fbUserSession, 0), 36594762040412605L));
                    }
                }
            }
            httpPost.setEntity(c42o);
            httpGet = httpPost;
        }
        if (dataTask.mTaskType == 0) {
            z2 = true;
            if (dataTask.mTaskMode == 1) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A09;
                if (!mobileConfigUnsafeContext.Ac4(36322997983858351L) && !mobileConfigUnsafeContext.Ac4(36322997985889975L)) {
                    z2 = false;
                }
            }
        }
        ResponseHandler la6 = z2 ? new LA6(dataTask, networkSession) : new C85513yb(dataTask, networkSession, urlRequest, byteArrayOutputStream, this.A0I, str, z);
        httpGet.addHeader("User-Agent", this.A0J);
        for (Map.Entry entry : urlRequest.getHttpHeaders().entrySet()) {
            String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.US);
            if (!lowerCase.equals("x-meta-e2e-trace-id") && !lowerCase.equals("x-meta-priority-context") && !lowerCase.equals("x-meta-txn-id")) {
                httpGet.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        String strA0V = AbstractC10760Rg.A0V("msysDataTask", dataTask.mTaskType);
        if (urlRequest.getUrl().contains("messaging/lightspeed/cat")) {
            strA0V = AbstractC10760Rg.A0Z(strA0V, "_CATFetch");
        }
        String str3 = (String) urlRequest.getHttpHeaders().get("x-meta-priority-context");
        EnumC61472qa enumC61472qa = EnumC61472qa.A0D;
        HashMap mapA0w = null;
        Class<?> cls = getClass();
        if (cls != null) {
            String strA00 = C03T.A00(cls);
            if (str3 != null) {
                List listA0w = C18O.A0w(str3, ", ", 0);
                Iterator it = listA0w.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (AbstractC18140lj.A0d((String) next, "c=", false)) {
                        break;
                    }
                }
                String str4 = (String) next;
                if (str4 == null || (numA0e2 = AbstractC18180ln.A0e(AbstractC18130li.A0H(str4, "c=", str4))) == null) {
                    num = C0RG.A00;
                } else {
                    int iIntValue = numA0e2.intValue();
                    num = C0RG.A01;
                    if (iIntValue != AbstractC152277Ak.A00(num)) {
                        num = C0RG.A0C;
                        if (iIntValue != AbstractC152277Ak.A00(num)) {
                            num = C0RG.A0N;
                            if (iIntValue != AbstractC152277Ak.A00(num)) {
                                num = C0RG.A0Y;
                                if (iIntValue != AbstractC152277Ak.A00(num)) {
                                    num = C0RG.A00;
                                }
                            }
                        }
                    }
                }
                Iterator it2 = listA0w.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (AbstractC18140lj.A0d((String) next2, "b=", false)) {
                        break;
                    }
                }
                String str5 = (String) next2;
                if (str5 == null || (numA0e = AbstractC18180ln.A0e(AbstractC18130li.A0H(str5, "b=", str5))) == null) {
                    num2 = C0RG.A00;
                } else {
                    int iIntValue2 = numA0e.intValue();
                    num2 = C0RG.A01;
                    if (iIntValue2 != AbstractC152287Al.A00(num2)) {
                        num2 = C0RG.A0C;
                        if (iIntValue2 != AbstractC152287Al.A00(num2)) {
                            num2 = C0RG.A00;
                        }
                    }
                }
                Iterator it3 = listA0w.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (AbstractC18140lj.A0d((String) next3, "d=", false)) {
                        break;
                    }
                }
                String str6 = (String) next3;
                C1292166w c1292166w = new C1292166w(num, num2, str6 != null ? AbstractC18180ln.A0e(AbstractC18130li.A0H(str6, "d=", str6)) : null, listA0w.contains("cr"));
                int iIntValue3 = c1292166w.A02.intValue();
                if (iIntValue3 == 0) {
                    enumC61472qa = EnumC61472qa.A0E;
                } else if (iIntValue3 == 1) {
                    enumC61472qa = EnumC61472qa.A0A;
                } else if (iIntValue3 == 2) {
                    enumC61472qa = EnumC61472qa.A0F;
                } else if (iIntValue3 == 3) {
                    enumC61472qa = EnumC61472qa.A0H;
                }
                int iIntValue4 = c1292166w.A00.intValue();
                if (iIntValue4 == 1) {
                    mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("purpose", "prefetch");
                } else if (iIntValue4 != 2) {
                    mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("purpose", "none");
                } else {
                    mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("purpose", "fetch");
                }
                mapA0w.put("is_e2ee_critical_media", c1292166w.A03 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
            }
            UrlRequest urlRequest2 = dataTask.mUrlRequest;
            C4M1 c4m1A02 = (urlRequest2 == null || this.A02 <= 0) ? null : A02(urlRequest2);
            C2q2 c2q2A00 = C61402qR.A00(strA0V, la6, httpGet);
            C24750yX.A0G(dataTask.mTaskCategory, 0);
            if (strA00 != null) {
                c2q2A00.A05 = new CallerContext(null, strA00, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, mapA0w);
                c2q2A00.A08 = enumC61472qa;
                c2q2A00.A0A = c4m1A02;
                if (urlRequest.getUrl().equals("https://v.whatsapp.net/v2/fb_register_v2?")) {
                    httpGet.addHeader("Content-Type", AbstractC76793hO.A00(5));
                }
                if (this.A00 > 0) {
                    this.A0E.get();
                }
                int iAxI = (int) ((MobileConfigUnsafeContext) this.A09).AxI(36595264572361404L);
                if (iAxI > 0) {
                    c2q2A00.A00 = iAxI;
                }
                C61402qR c61402qRA00 = c2q2A00.A00();
                if (z2) {
                    this.A0B.put(dataTask.mTaskIdentifier, new C49604NrJ((C60192oE) this.A0G.get(), c61402qRA00, (LA6) la6, dataTask, networkSession));
                }
                return ((C60192oE) this.A0G.get()).A00(c61402qRA00);
            }
            C0CO.A02(strA00);
        } else {
            C0CO.A02(cls);
        }
        throw C0RU.createAndThrow();
    }

    public static C5RQ A01(UrlRequest urlRequest) {
        String str;
        if (urlRequest != null && (str = (String) urlRequest.getHttpHeaders().get("x-meta-e2e-trace-id")) != null) {
            List listA0N = AbstractC18130li.A0N(str, new String[]{"-"}, 0);
            if (listA0N.size() == 3) {
                Integer numA0f = AbstractC18180ln.A0f((String) listA0N.get(0), 16);
                Long lA0h = AbstractC18180ln.A0h((String) listA0N.get(2), 16);
                Integer numValueOf = lA0h != null ? Integer.valueOf((int) lA0h.longValue()) : null;
                if (numA0f != null && numValueOf != null) {
                    return new C5RQ(numA0f.intValue(), numValueOf.intValue());
                }
            }
        }
        return null;
    }

    private C4M1 A02(UrlRequest urlRequest) {
        String strA0c;
        int i = this.A02;
        if (i <= 0 || (!(i == 1 || this.A0C.nextInt(i) == 0) || (strA0c = AnonymousClass001.A0c("x-meta-e2e-trace-id", urlRequest.getHttpHeaders())) == null || strA0c.isEmpty())) {
            return null;
        }
        String strA0c2 = AnonymousClass001.A0c("x-meta-txn-id", urlRequest.getHttpHeaders());
        if (strA0c2 == null || strA0c2.isEmpty()) {
            strA0c2 = ConstantsKt.CAMERA_ID_FRONT;
        }
        C4M1 c4m1 = new C4M1("armadillo_media", strA0c2, strA0c);
        c4m1.A00 = true;
        return c4m1;
    }

    public static IOException A03(Throwable th) {
        if (th == null || !(th instanceof TigonErrorException)) {
            return new IOException(th);
        }
        int iOrdinal = ((TigonErrorException) th).tigonError.category.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 1 ? new IOException(th) : new C38K("network cancel", th) : new C38N("network request not supported", th) : new C38M("network invalid request", th) : new C38L("network fatal error", th) : new IOException("network disconnected", th) { // from class: X.38R
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(final FbUserSession fbUserSession, final C33091bI c33091bI, final DataTask dataTask, final NetworkSession networkSession) {
        int i;
        String strA0c;
        int i2;
        C02M.A05("HTTP.executeNewTask", -1498350092);
        int i3 = dataTask.mTaskType;
        if (i3 == 0) {
            final UrlRequest urlRequest = dataTask.mUrlRequest;
            final C5RQ c5rqA01 = A01(urlRequest);
            if (((FbNetworkManager) c33091bI.A06.get()).A0R() || !((AppStateTracker) c33091bI.A04.get()).A00) {
                try {
                    try {
                        C02M.A05("HTTP.handleDataTaskType", 903484124);
                        A05(c5rqA01, c33091bI, "handle_data_task_start");
                        AbstractC85763z2.A01(new C4LW() { // from class: X.3z0
                            @Override // p000X.C4LW
                            public void onFailure(Throwable th) {
                                C18960nH.A0E(C33091bI.__redex_internal_original_name, "handleDataTask failed for handleDataTaskType");
                                C33091bI c33091bI2 = c33091bI;
                                C33091bI.A05(c5rqA01, c33091bI2, "handle_data_task_error_callback");
                                DataTask dataTask2 = dataTask;
                                C33091bI.A06(c33091bI2, dataTask2, networkSession, NetworkUtils.A00(urlRequest), C33091bI.A03(th));
                                c33091bI2.A0B.remove(dataTask2.mTaskIdentifier);
                            }

                            @Override // p000X.C4LW
                            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                C33091bI c33091bI2 = c33091bI;
                                C33091bI.A05(c5rqA01, c33091bI2, "handle_data_task_success");
                                c33091bI2.A0B.remove(dataTask.mTaskIdentifier);
                            }
                        }, c33091bI.A00(fbUserSession, dataTask, networkSession, urlRequest, new ByteArrayOutputStream(), dataTask.mTaskIdentifier, false).A02, C85753z1.A00);
                        i = 1727163430;
                    } catch (IOException e) {
                        C18960nH.A0H(__redex_internal_original_name, "IOException while executing handleDataTaskType", e);
                        A06(c33091bI, dataTask, networkSession, NetworkUtils.A00(urlRequest), e);
                        i = -377539085;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(894591832);
                    throw th;
                }
            } else {
                C18960nH.A0E(__redex_internal_original_name, "skip handleDataTaskType when network disconnected");
                A06(c33091bI, dataTask, networkSession, NetworkUtils.A00(urlRequest), new IOException() { // from class: X.38R
                });
            }
        } else if (i3 == 1) {
            UrlRequest urlRequest2 = dataTask.mUrlRequest;
            try {
                C02M.A05("HTTP.handleDownloadTaskType", -1242527718);
                if (urlRequest2 != null) {
                    urlRequest2.getHttpHeaders();
                    strA0c = AnonymousClass001.A0c(AbstractC44809L6o.A00(111), urlRequest2.getHttpHeaders());
                } else {
                    strA0c = null;
                }
                C85723yy c85723yyA00 = c33091bI.A00(fbUserSession, dataTask, networkSession, urlRequest2, null, dataTask.mTaskIdentifier, true);
                A07(strA0c, null, 0, 561);
                AbstractC85763z2.A01(new C63992v7(dataTask, networkSession, urlRequest2, c33091bI, strA0c, 1), c85723yyA00.A02, C85753z1.A00);
            } catch (IOException e2) {
                C18960nH.A0H(__redex_internal_original_name, "IOException while executing handleDownloadTaskType", e2);
                NetworkUtils.A02(dataTask, networkSession, NetworkUtils.A00(urlRequest2), null, e2, __redex_internal_original_name, null);
            }
        } else if (i3 != 2 && i3 != 3) {
            if (i3 != 4) {
                C02M.A00(-1700238623);
                throw new UnsupportedOperationException(AbstractC10760Rg.A0i("DataTask type ", " not yet supported", dataTask.mTaskType));
            }
            try {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c33091bI.A09;
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36313287063968726L);
                Boolean boolValueOf = Boolean.valueOf(zAc4);
                UrlRequest urlRequest3 = dataTask.mUrlRequest;
                ExecutorService executorService = null;
                C4M1 c4m1A02 = (urlRequest3 == null || c33091bI.A02 <= 0) ? null : c33091bI.A02(urlRequest3);
                int iAxI = (int) mobileConfigUnsafeContext.AxI(36594762045393350L);
                int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36594762045458887L);
                Map map = c33091bI.A0B;
                String str = dataTask.mTaskIdentifier;
                C60192oE c60192oE = (C60192oE) c33091bI.A0G.get();
                C0M4 c0m4 = c33091bI.A0F;
                C47931Mqh c47931Mqh = new C47931Mqh(c33091bI, dataTask);
                if (zAc4) {
                    if (mobileConfigUnsafeContext.AxI(36594762046114248L) > 1) {
                        C47932Mqi c47932Mqi = (C47932Mqi) c33091bI.A08.get();
                        synchronized (c47932Mqi) {
                            int i4 = c47932Mqi.A00;
                            ArrayList arrayList = c47932Mqi.A01;
                            if (i4 == arrayList.size()) {
                                c47932Mqi.A00 = 1;
                                i2 = 1;
                            } else {
                                i2 = i4 + 1;
                                c47932Mqi.A00 = i2;
                            }
                            executorService = (ExecutorService) arrayList.get(i2 - 1);
                        }
                    } else {
                        executorService = (ExecutorService) c33091bI.A07.get();
                    }
                }
                map.put(str, new C49605NrK(c60192oE, c0m4, c33091bI.A0H, c47931Mqh, dataTask, networkSession, c4m1A02, boolValueOf, executorService, iAxI, iAxI2));
            } catch (IOException e3) {
                C18960nH.A0S(__redex_internal_original_name, e3, "Failed to create StreamingUploadDataTask");
                C02M.A00(-300640761);
                throw new RejectedExecutionException("Failed to create StreamingUploadDataTask");
            }
        }
        C02M.A00(1231740436);
    }

    public static void A05(C5RQ c5rq, C33091bI c33091bI, String str) {
        if (c5rq != null) {
            C0M4 c0m4 = c33091bI.A0H;
            ((UserFlowLogger) c0m4.get()).flowMarkPoint(((UserFlowLogger) c0m4.get()).generateFlowId(c5rq.A01, c5rq.A00), str);
        }
    }

    public static void A06(C33091bI c33091bI, DataTask dataTask, NetworkSession networkSession, UrlResponse urlResponse, IOException iOException) {
        if (dataTask.mTaskType == 0 && dataTask.mTaskMode == 1) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c33091bI.A09;
            if (mobileConfigUnsafeContext.Ac4(36322997983858351L) || mobileConfigUnsafeContext.Ac4(36322997985889975L)) {
                NetworkUtils.A03(dataTask, networkSession, urlResponse, iOException);
                return;
            }
        }
        NetworkUtils.A02(dataTask, networkSession, urlResponse, null, iOException, __redex_internal_original_name, null);
    }

    @NeverInline
    public static void A07(String str, List list, int i, int i2) {
        if (str != null) {
            TraceLogger.log(null, 0, null, i2, str, null, i, list);
        }
    }

    public static void A08(HttpResponse httpResponse) throws IOException {
        StatusLine statusLine = httpResponse.getStatusLine();
        C0OO.A00(statusLine);
        int statusCode = statusLine.getStatusCode();
        if (statusCode >= 400 && statusCode <= 500) {
            throw AnonymousClass001.A0H(String.format(null, "errorReason: %s, [HTTP status=%d] Error Content = ", AnonymousClass001.A1a(statusLine.getReasonPhrase(), statusCode)));
        }
    }
}
