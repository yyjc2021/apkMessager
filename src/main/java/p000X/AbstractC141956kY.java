package p000X;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Absent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.entity.ByteArrayEntity;

/* renamed from: X.6kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC141956kY {
    public static final Pattern A00 = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    public static C61402qR A00(final C6OB c6ob, String str, String str2, Map map, int i, int i2, int i3) {
        HttpRequestBase httpGet;
        RequestPriority requestPriority;
        String string;
        HashMap map2;
        C6OE c6oe;
        C6OE c6oe2;
        Uri uri = c6ob.A06;
        byte[] bArr = c6ob.A0A;
        String string2 = uri.toString();
        if (bArr == null) {
            httpGet = new HttpGet(string2);
        } else {
            HttpPost httpPost = new HttpPost(string2);
            httpPost.setEntity(new ByteArrayEntity(bArr));
            httpGet = httpPost;
        }
        httpGet.addHeader("User-Agent", str);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            httpGet.addHeader(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314365099778438L) && C6OD.A00(c6ob).A0H != null && C6OD.A00(c6ob).A0H.A02 != null) {
            httpGet.addHeader("x-fb-abr-video-id", C6OD.A00(c6ob).A0H.A02);
        }
        httpGet.addHeader("x-fb-info", "True");
        String strA01 = A01(c6ob);
        if (strA01 != null) {
            httpGet.addHeader("Range", strA01);
        }
        long j = 0;
        if (c6ob.A04 != 0 || c6ob.A03 != -1) {
            if (c6ob.A03 == 0) {
                AnonymousClass066.A04(false);
            }
            throw C0RU.createAndThrow();
        }
        if (C6OD.A00(c6ob).A09 > 0 && C6OD.A00(c6ob).A06 > 0) {
            C6OD.A00(c6ob);
        }
        C6OD.A00(c6ob);
        ResponseHandler responseHandler = new ResponseHandler() { // from class: X.6kZ
            @Override // org.apache.http.client.ResponseHandler
            public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
                return null;
            }
        };
        C24750yX.A0G(str2, 1);
        HashMap map3 = null;
        C48S c48s = null;
        boolean z = false;
        int iIncrementAndGet = C2q2.A0H.incrementAndGet();
        String lowerCase = "";
        C61242q8 c61242q8 = new C61242q8();
        Integer num = C0RG.A00;
        EnumC61312qG enumC61312qG = EnumC61312qG.A04;
        RequestPriority requestPriority2 = RequestPriority.NON_INTERACTIVE;
        RequestPriority[] requestPriorityArrValues = RequestPriority.values();
        int length = requestPriorityArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                requestPriority = requestPriority2;
                break;
            }
            requestPriority = requestPriorityArrValues[i4];
            if (requestPriority.requestPriority == i3) {
                break;
            }
            i4++;
        }
        boolean z2 = false;
        for (Map.Entry<String, String> entry : new HashMap<String, String>() { // from class: X.6ka
            {
                if (C6OD.A00(this.val$dataSpec).A0H != null) {
                    if (C6OD.A00(this.val$dataSpec).A0H.A02 != null) {
                        put("videoId", C6OD.A00(this.val$dataSpec).A0H.A02);
                    }
                    put("isPrefetch", C6OD.A00(this.val$dataSpec).A0H.A03 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                }
                put("streamType", EnumC132956Mw.A00(C6OD.A00(this.val$dataSpec).A08).name);
                put(TraceFieldType.Bitrate, Long.toString(C6OD.A00(this.val$dataSpec).A09));
                put("startMs", Integer.toString(C6OD.A00(this.val$dataSpec).A07));
                put("durationMs", Integer.toString(C6OD.A00(this.val$dataSpec).A06));
                put("bufferDurationMs", Integer.toString(C6OD.A00(this.val$dataSpec).A00));
                if (AbstractC141956kY.A01(this.val$dataSpec) != null) {
                    put("rangeRequest", AbstractC141956kY.A01(this.val$dataSpec));
                }
                Map map4 = C6OD.A00(this.val$dataSpec).A0P;
                Object obj = map4.get("x-fb-abr-bwe");
                if (obj != null) {
                    put("x-fb-abr-bwe", obj);
                }
                Object obj2 = map4.get("x-fb-abr-constraint-reason");
                if (obj2 != null) {
                    put("x-fb-abr-constraint-reason", obj2);
                }
                Object obj3 = map4.get("x-fb-abr-decision-reason");
                if (obj3 != null) {
                    put("x-fb-abr-decision-reason", obj3);
                }
                Object obj4 = map4.get("x-fb-abr-constraint");
                if (obj4 != null) {
                    put("x-fb-abr-constraint", obj4);
                }
                Object obj5 = map4.get("x-fb-abr-quality-label");
                if (obj5 != null) {
                    put("x-fb-abr-quality-label", obj5);
                }
                Object obj6 = map4.get("x-fb-abr-goodput");
                if (obj6 != null) {
                    put("x-fb-abr-goodput", obj6);
                }
                Object obj7 = map4.get("x-fb-qpl-ec");
                if (obj7 != null) {
                    put("x-fb-qpl-ec", obj7);
                }
                Iterator it2 = map4.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(it2);
                    if (AnonymousClass001.A0j(entryA132).startsWith("x-fb-abr-inbandbwe-estimate-")) {
                        AbstractC93754aD.A1P(this, entryA132);
                    }
                }
            }
        }.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            C24750yX.A0G(key, 0);
            C24750yX.A0G(value, 1);
            if (map3 == null) {
                map3 = new HashMap();
            }
            map3.put(key, value);
        }
        Integer num2 = C0RG.A01;
        C24750yX.A0G(num2, 0);
        C6OD c6odA00 = C6OD.A00(c6ob);
        if (c6odA00 == null || (c6oe2 = c6odA00.A0H) == null) {
            string = "video_unknown";
        } else {
            String str3 = c6oe2.A00;
            String str4 = XplatRemoteAsset.UNKNOWN;
            if (str3 == null || str3.isEmpty()) {
                str3 = XplatRemoteAsset.UNKNOWN;
            }
            String str5 = c6oe2.A01;
            if (str5 != null && !str5.isEmpty()) {
                str4 = str5;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("player_origin");
            sb.append(':');
            sb.append(str3);
            sb.append(';');
            sb.append("player_suborigin");
            sb.append(':');
            sb.append(str4);
            sb.append(';');
            String str6 = c6oe2.A03 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
            sb.append("prefetch");
            sb.append(':');
            sb.append(str6);
            sb.append(';');
            string = sb.toString();
        }
        C6OD c6odA002 = C6OD.A00(c6ob);
        if (c6odA002 == null || (c6oe = c6odA002.A0H) == null) {
            map2 = null;
        } else {
            String str7 = c6oe.A02;
            if (str7 == null || str7.isEmpty()) {
                str7 = XplatRemoteAsset.UNKNOWN;
            }
            map2 = new HashMap();
            map2.put(TraceFieldType.VideoId, str7);
        }
        if (C6OD.A00(c6ob).A0H != null) {
            lowerCase = AbstractC10760Rg.A0k(C6OD.A00(c6ob).A0H.A00, ":", C6OD.A00(c6ob).A0H.A01).toLowerCase(Locale.ROOT);
            num = C6OD.A00(c6ob).A0H.A03 ? num2 : C0RG.A0C;
        }
        String string3 = Boolean.toString(C6OD.A00(c6ob).A0Q);
        HashMap map4 = new HashMap();
        map4.put("forceHttpsForThirdParty", string3);
        String str8 = C6OD.A00(c6ob).A0N;
        if (str8 != null) {
            map4.put("sanitizedUserAgent", str8);
        }
        if (lowerCase == null) {
            C0CO.A02(lowerCase);
            throw C0RU.createAndThrow();
        }
        map4.put("surface", lowerCase);
        int iIntValue = num.intValue();
        map4.put("purpose", iIntValue != 1 ? iIntValue != 2 ? "none" : "fetch" : "prefetch");
        CallerContext callerContext = new CallerContext(null, "TigonDataSource", string, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, map4);
        int i5 = C6OD.A00(c6ob).A02;
        EnumC61472qa enumC61472qa = EnumC61472qa.A0F;
        HashMap map5 = map2 != null ? map2 : null;
        long jUptimeMillis = SystemClock.uptimeMillis();
        c61242q8.A00 = requestPriority;
        Absent absent = Absent.INSTANCE;
        C24750yX.A0C(absent);
        return new C61402qR(callerContext, c61242q8, c48s, enumC61472qa, enumC61312qG, z ? 1 : 0, absent, num2, str2, map3, map5, responseHandler, httpGet, iIncrementAndGet, i2, i, i5, jUptimeMillis, j, z2);
    }

    public static String A01(C6OB c6ob) {
        long j = c6ob.A04;
        if (j == 0 && c6ob.A03 == -1) {
            return null;
        }
        long j2 = c6ob.A03;
        if (j2 != 0) {
            String strA0X = AbstractC10760Rg.A0X("bytes=", j, "-");
            return j2 != -1 ? AbstractC10760Rg.A0W(strA0X, (j + j2) - 1) : strA0X;
        }
        AnonymousClass066.A04(false);
        throw C0RU.createAndThrow();
    }

    public static HashMap A02(C85823z9 c85823z9) {
        HashMap map = new HashMap();
        for (Map.Entry entry : c85823z9.A01.entrySet()) {
            map.put(entry.getKey(), Arrays.asList((String) entry.getValue()));
        }
        return map;
    }
}
