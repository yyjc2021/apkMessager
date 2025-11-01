package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.util.clickid.BloomFilter;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.client.methods.HttpGet;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class Nh2 implements OZT {
    public static final C273418w A03 = C273518x.A00(16900);
    public static final C273418w A04 = AbstractC93734aB.A0b();
    public Context A00;
    public IABAdsContext A01;
    public C273418w A02;

    @Override // p000X.OZT
    public WebResourceResponse BQn(WebResourceRequest webResourceRequest, MQ3 mq3, AbstractC46988MZj abstractC46988MZj) throws NumberFormatException {
        Object objA01;
        boolean z;
        Integer num;
        String str;
        Uri uriA0C;
        String queryParameter;
        boolean zA1Y = AbstractC22357AkI.A1Y(mq3);
        String strA03 = C24750yX.A03(webResourceRequest.getUrl());
        HttpGet httpGet = new HttpGet(strA03);
        Uri uriA0C2 = AbstractC44812L6r.A0C(strA03);
        C0M4 c0m4 = A04.A00;
        boolean zAc5 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac5(36318874815642305L, zA1Y);
        if (uriA0C2 != null) {
            Uri.Builder builderBuildUpon = uriA0C2.buildUpon();
            boolean booleanQueryParameter = uriA0C2.getBooleanQueryParameter("rr", zA1Y);
            if (!C18N.A1X((InterfaceC90164Io) c0m4.get(), 36318874815314620L) || mq3.A01) {
                z = false;
            } else {
                Uri url = webResourceRequest.getUrl();
                C24750yX.A0C(url);
                C46832MRx c46832MRx = mq3.A00;
                z = false;
                if (c46832MRx != null && (queryParameter = url.getQueryParameter("id")) != null) {
                    try {
                        long j = Long.parseLong(queryParameter);
                        C47079Mbx c47079Mbx = BloomFilter.Companion;
                        z = !new BloomFilter(BloomFilter.initHybrid0(c46832MRx.A01, c46832MRx.A00, c46832MRx.A02)).contains(j);
                    } catch (NumberFormatException e) {
                        C18960nH.A0H("BufferedRequest", "Failed to parse pixel id", e);
                    }
                }
            }
            if (!z) {
                C24750yX.A0F(builderBuildUpon);
                num = C0RG.A01;
            } else if (uriA0C2.getQueryParameter("fbc") == null) {
                boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36318874815380157L);
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                String strA0c = AnonymousClass001.A0c("Origin", requestHeaders);
                if (zA1X && strA0c == null) {
                    strA0c = AbstractC93744aC.A0t("Referer", requestHeaders);
                }
                String host = null;
                if (strA0c != null && (uriA0C = AbstractC44812L6r.A0C(strA0c)) != null) {
                    host = uriA0C.getHost();
                }
                C48011Ms3 c48011Ms3A07 = abstractC46988MZj.A07(host);
                String str2 = c48011Ms3A07.A01;
                if (str2 != null && str2.length() != 0) {
                    Long lA06 = c48011Ms3A07.A00;
                    if (lA06 == null || lA06.longValue() == 0) {
                        lA06 = AnonymousClass002.A06();
                    }
                    long jLongValue = lA06.longValue();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("fb.1.");
                    sbA0k.append(jLongValue);
                    sbA0k.append('.');
                    builderBuildUpon.appendQueryParameter("fbc", AnonymousClass001.A0e(str2, sbA0k));
                    num = C0RG.A00;
                }
            } else {
                C24750yX.A0F(builderBuildUpon);
                num = C0RG.A0C;
            }
            switch (num.intValue()) {
                case 0:
                    str = ConstantsKt.CAMERA_ID_BACK;
                    break;
                case 1:
                    str = "2";
                    break;
                default:
                    str = "3";
                    break;
            }
            C24750yX.A0G(builderBuildUpon, 3);
            if (zAc5 && !booleanQueryParameter) {
                builderBuildUpon.appendQueryParameter("rr", str);
            }
            String strA032 = C24750yX.A03(builderBuildUpon.build());
            httpGet = new HttpGet(strA032);
            BjC(strA032);
        }
        Map<String, String> requestHeaders2 = webResourceRequest.getRequestHeaders();
        C24750yX.A0C(requestHeaders2);
        Iterator itA12 = AnonymousClass001.A12(requestHeaders2);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            httpGet.setHeader(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        C2q2 c2q2A00 = AbstractC85523yc.A00("pixel_buffered_request", OJo.A00, httpGet);
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        c2q2A00.A04 = 120000L;
        C61402qR c61402qRA00 = c2q2A00.A00();
        C273418w.A0C(this.A02).markerStart(721495742);
        WebResourceResponse webResourceResponse = new WebResourceResponse("image/gif", null, null);
        try {
            objA01 = ((C60192oE) C273418w.A0D(A03)).A01(c61402qRA00);
        } catch (IOException e2) {
            C18960nH.A0H("PixelRequestBuffer", "Request failed", e2);
        }
        if (objA01 == null) {
            throw AnonymousClass001.A0O();
        }
        webResourceResponse = (WebResourceResponse) objA01;
        C273418w.A0C(this.A02).markerAnnotate(721495742, AbstractC76793hO.A00(4), webResourceResponse.getStatusCode());
        C273418w.A0C(this.A02).markerEnd(721495742, webResourceResponse.getStatusCode() > 0 ? (short) 2 : (short) 3);
        return webResourceResponse;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6 A[Catch: Exception -> 0x01ec, TryCatch #1 {Exception -> 0x01ec, blocks: (B:8:0x0058, B:10:0x0062, B:12:0x006b, B:14:0x0077, B:16:0x0083, B:18:0x0097, B:21:0x00a1, B:23:0x00a9, B:26:0x00b0, B:28:0x00b6, B:31:0x00be, B:33:0x00d7, B:36:0x00e3, B:38:0x00eb, B:39:0x00ee, B:41:0x00fa, B:43:0x0104, B:44:0x0112, B:46:0x0118, B:48:0x0124, B:49:0x0142, B:51:0x0148, B:52:0x014c, B:54:0x0152, B:56:0x0164, B:58:0x0170, B:59:0x017e, B:61:0x0186, B:63:0x018d, B:64:0x01a1, B:66:0x01bc, B:67:0x01bf, B:69:0x01d0, B:71:0x01d6, B:72:0x01d9, B:74:0x01e1, B:35:0x00e0), top: B:126:0x0058, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0210  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // p000X.OZT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BjC(String str) {
        String str2;
        Boolean boolValueOf;
        Iterator it;
        String strA17;
        Long lA0g;
        String strA172;
        Long lA0g2;
        String queryParameter;
        if (((MobileConfigUnsafeContext) AbstractC93744aC.A0L(A04)).Ac5(36318874815576768L, false)) {
            FbUserSession fbUserSessionA01 = AbstractC35491g3.A01((InterfaceC90234Iy) C273318u.A05(this.A00, 65552));
            C48165Mv5 c48165Mv5 = (C48165Mv5) AbstractC29061Hl.A06(fbUserSessionA01, 131373);
            if (C18N.A1X(AbstractC93744aC.A0L(c48165Mv5.A01), 36322662976343306L)) {
                HashMap mapA0w = AnonymousClass001.A0w();
                String str3 = "parseEncodedRFC2396";
                try {
                    Uri uriA0F = AbstractC93734aB.A0F(str);
                    String queryParameter2 = uriA0F.getQueryParameter("id");
                    if (queryParameter2 != null) {
                        mapA0w.put("id", queryParameter2);
                        String queryParameter3 = uriA0F.getQueryParameter("ev");
                        if (queryParameter3 != null) {
                            mapA0w.put("ev", queryParameter3);
                            String queryParameter4 = uriA0F.getQueryParameter("dpo");
                            boolean z = false;
                            if (queryParameter4 == null || !AbstractC93754aD.A0t(queryParameter4).equals("LDU")) {
                                boolValueOf = Boolean.valueOf(z);
                                if (boolValueOf != null) {
                                    mapA0w.put("dpo", boolValueOf.booleanValue() ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                                    str3 = "getCustomData";
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    String queryParameter5 = uriA0F.getQueryParameter("coo");
                                    if (C24750yX.areEqual(queryParameter5, "false") || C24750yX.areEqual(queryParameter5, "true")) {
                                        linkedHashMapA10.put("coo", queryParameter5);
                                    }
                                    String queryParameter6 = uriA0F.getQueryParameter("es");
                                    if (queryParameter6 != null) {
                                        linkedHashMapA10.put("es", queryParameter6);
                                    }
                                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                                    String query = uriA0F.getQuery();
                                    if (query != null) {
                                        LinkedHashMap linkedHashMapA103 = C18N.A10();
                                        try {
                                            Iterator it2 = AbstractC18130li.A0N(query, new String[]{"&"}, 0).iterator();
                                            while (it2.hasNext()) {
                                                String strA0h = AnonymousClass001.A0h(it2);
                                                if (AbstractC18130li.A0V(strA0h, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, false)) {
                                                    List listA0N = AbstractC18130li.A0N(strA0h, new String[]{InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR}, 0);
                                                    linkedHashMapA103.put(C18N.A0w(listA0N, 0), URLDecoder.decode(C18N.A0w(listA0N, 1), "UTF-8"));
                                                }
                                            }
                                            if (!linkedHashMapA103.isEmpty()) {
                                                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA103);
                                                while (itA10.hasNext()) {
                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                                    String strA0j = AnonymousClass001.A0j(entryA13);
                                                    Object value = entryA13.getValue();
                                                    if (strA0j.length() > 0) {
                                                        C10610Qo c10610QoA00 = C03L.A00(strA0j, AbstractC22352AkD.A0y("^cd\\[(.+)\\]$"));
                                                        if (c10610QoA00 != null) {
                                                            linkedHashMapA10.put(c10610QoA00.A01().get(1), value);
                                                        } else if (c48165Mv5.A05.contains(strA0j)) {
                                                            linkedHashMapA102.put(strA0j, value);
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            mapA0w.put("error_message", AbstractC10760Rg.A0Z("getParameters|", AbstractC22810u3.A00(e)));
                                            C48165Mv5.A00(c48165Mv5, C24750yX.A03(uriA0F), mapA0w);
                                        }
                                    }
                                    linkedHashMapA10.put("cd_extra", AbstractC44811L6q.A0j(linkedHashMapA102));
                                    mapA0w.put("cd", C24750yX.A03(new JSONObject(linkedHashMapA10)));
                                    String queryParameter7 = uriA0F.getQueryParameter(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP);
                                    if (queryParameter7 != null) {
                                        mapA0w.put(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, queryParameter7);
                                    }
                                    if (C18N.A1X(AbstractC93744aC.A0L(c48165Mv5.A01), 36322662976736527L) && (queryParameter = uriA0F.getQueryParameter("fbc")) != null) {
                                        mapA0w.put("fbc", queryParameter);
                                    }
                                    CharSequence charSequence = (CharSequence) mapA0w.get("error_message");
                                    if (charSequence == null) {
                                        it = AbstractC12100Xa.A0m(c48165Mv5.A04).iterator();
                                        while (it.hasNext()) {
                                        }
                                    } else if (charSequence.length() == 0) {
                                        it = AbstractC12100Xa.A0m(c48165Mv5.A04).iterator();
                                        while (it.hasNext()) {
                                            it.next();
                                            if (C24750yX.areEqual(mapA0w.get("dpo"), ConstantsKt.CAMERA_ID_BACK) && !c48165Mv5.A03.contains("OnDeviceIABPixelEventHandler")) {
                                                break;
                                            }
                                            if (C18N.A1X(C1CO.A0B(c48165Mv5.A00, 0), 36322662976539916L)) {
                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "on_device_iab_pixel");
                                                if (c62112rgA0A.isSampled() && (strA17 = AbstractC93734aB.A17("id", mapA0w)) != null && (lA0g = AbstractC18180ln.A0g(strA17)) != null && (strA172 = AbstractC93734aB.A17("ev", mapA0w)) != null) {
                                                    String strA173 = AbstractC93734aB.A17(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, mapA0w);
                                                    long jLongValue = (strA173 == null || (lA0g2 = AbstractC18180ln.A0g(strA173)) == null) ? 0L : lA0g2.longValue();
                                                    c62112rgA0A.A6X("pixel_id", lA0g);
                                                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA172);
                                                    String strA174 = AbstractC93734aB.A17("cd", mapA0w);
                                                    if (strA174 == null) {
                                                        strA174 = "";
                                                    }
                                                    c62112rgA0A.A7f("cd", strA174);
                                                    String strA175 = AbstractC93734aB.A17("dpo", mapA0w);
                                                    if (strA175 == null) {
                                                        strA175 = "";
                                                    }
                                                    c62112rgA0A.A7f("dpo", strA175);
                                                    c62112rgA0A.A6X("client_ts", Long.valueOf(jLongValue));
                                                    String strA176 = AbstractC93734aB.A17("fbc", mapA0w);
                                                    c62112rgA0A.A7f("fbc", strA176 != null ? strA176 : "");
                                                    c62112rgA0A.Beo();
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                String queryParameter8 = uriA0F.getQueryParameter("dpoco");
                                String queryParameter9 = uriA0F.getQueryParameter("dpost");
                                if (!C24750yX.areEqual(queryParameter8, ConstantsKt.CAMERA_ID_BACK) || !C24750yX.areEqual(queryParameter9, "1000")) {
                                    if (C24750yX.areEqual(queryParameter8, ConstantsKt.CAMERA_ID_FRONT) && C24750yX.areEqual(queryParameter9, ConstantsKt.CAMERA_ID_FRONT)) {
                                        z = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z);
                                    if (boolValueOf != null) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    mapA0w.put("error_message", AbstractC10760Rg.A0b(str3, AbstractC22810u3.A00(e2), '|'));
                    C48165Mv5.A00(c48165Mv5, str, mapA0w);
                }
            }
            IABAdsContext iABAdsContext = this.A01;
            if (iABAdsContext == null || (str2 = iABAdsContext.A0K) == null || str2.length() <= 0) {
                return;
            }
            MQV mqv = (MQV) AbstractC29061Hl.A06(fbUserSessionA01, 132552);
            if (C18N.A1X(C1CO.A03(), 72343419817109441L)) {
                long jGenerateNewFlowId = AbstractC93744aC.A0O(mqv.A01).generateNewFlowId(863514468);
                C18O.A1I(AbstractC93744aC.A0O(mqv.A01), "knots_pixel", jGenerateNewFlowId, false);
                AbstractC93744aC.A0O(mqv.A01).flowMarkPoint(jGenerateNewFlowId, "received_pixel");
                AbstractC42681u7.A02(null, null, new C50311OLj(mqv, str2, str, null, 0, jGenerateNewFlowId), AbstractC93754aD.A10(), 3);
            }
        }
    }
}
