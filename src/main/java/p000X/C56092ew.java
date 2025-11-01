package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ew */
/* loaded from: classes2.dex */
public final class C56092ew implements C4H4, C44G, InterfaceC89954Hn, InterfaceC76113eW, InterfaceC883149n {
    public C52696Pro A00;
    public C53757QaQ A01;
    public final C56132f0 A02;
    public final C56122ez A03;

    public C56092ew() throws JSONException {
        String strBGU;
        String strBGU2;
        String strBGU3;
        boolean zAcD;
        C56102ex c56102ex = (C56102ex) C272118f.A01(66003);
        C24750yX.A0G(c56102ex, 0);
        if (c56102ex.A0X) {
            strBGU = c56102ex.A08;
        } else {
            strBGU = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830451168070L);
            c56102ex.A08 = strBGU;
            c56102ex.A0X = true;
        }
        List listA00 = AbstractC56112ey.A00(strBGU);
        if (c56102ex.A0W) {
            strBGU2 = c56102ex.A07;
        } else {
            strBGU2 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830453986126L);
            c56102ex.A07 = strBGU2;
            c56102ex.A0W = true;
        }
        List listA002 = AbstractC56112ey.A00(strBGU2);
        if (c56102ex.A0Y) {
            strBGU3 = c56102ex.A09;
        } else {
            strBGU3 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830454641487L);
            c56102ex.A09 = strBGU3;
            c56102ex.A0Y = true;
        }
        this.A03 = new C56122ez(listA00, listA002, AbstractC56112ey.A00(strBGU3));
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C56132f0 c56132f0 = new C56132f0(contextA00);
        this.A02 = c56132f0;
        if (c56102ex.A1X) {
            zAcD = c56102ex.A1W;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c56102ex.A1c).AcD(C1DO.A09, 36314880495592375L);
            c56102ex.A1W = zAcD;
            c56102ex.A1X = true;
        }
        if (zAcD) {
            C52696Pro c52696ProA00 = A00(contextA00, c56102ex);
            this.A00 = c52696ProA00;
            this.A01 = new C53757QaQ(contextA00, c52696ProA00, c56132f0, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C52696Pro A00(Context context, C56102ex c56102ex) throws JSONException {
        boolean zA1V;
        boolean z;
        boolean zA1V2;
        boolean zA1V3;
        String strBGU;
        boolean zA1V4;
        boolean zA1V5;
        String strBGU2;
        Map linkedHashMap;
        boolean zA1V6;
        boolean zA1V7;
        boolean zA1V8;
        String strBGU3;
        boolean zA1V9;
        boolean zA1V10;
        boolean zA1V11;
        double dAkV;
        long jA0A;
        boolean zA1V12;
        boolean zA1V13;
        boolean zA1V14;
        int iA0A;
        boolean zA1V15;
        boolean zA1V16;
        boolean zA1V17;
        boolean zA1V18;
        boolean zA1V19;
        boolean zA1V20;
        boolean zA1V21;
        String strBGU4;
        String[] strArrSplit;
        int length;
        String strBGU5;
        C24750yX.A0G(context, 0);
        String strBGU6 = null;
        if (c56102ex.A10) {
            zA1V = c56102ex.A0z;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880503784474L);
            c56102ex.A0z = zA1V;
            c56102ex.A10 = true;
        }
        if (zA1V) {
            if (c56102ex.A11) {
                strBGU5 = c56102ex.A0E;
            } else {
                strBGU5 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830457262929L);
                c56102ex.A0E = strBGU5;
                c56102ex.A11 = true;
            }
            C24750yX.A0G(strBGU5, 0);
            if (strBGU5.length() != 0) {
                try {
                    JSONObject jSONObjectA18 = C18N.A18(strBGU5);
                    if (jSONObjectA18.getDouble(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY) < 2.0d) {
                        JSONArray jSONArray = jSONObjectA18.getJSONObject("params").getJSONArray("allowlist");
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int length2 = jSONArray.length();
                        for (int i = 0; i < length2; i++) {
                            String string = jSONArray.getString(i);
                            C24750yX.A0C(string);
                            arrayListA0t.add(string);
                        }
                        C24750yX.A0C(jSONObjectA18.getString("mode"));
                        strBGU6 = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t, null);
                        z = true;
                    }
                } catch (JSONException unused) {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        List listA0m = C17700kr.A00;
        int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
        long scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        long j = scaledDoubleTapSlop * scaledDoubleTapSlop;
        C08540Fu c08540FuA0E = C05A.A0E();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c56102ex.A1Z) {
            zA1V2 = c56102ex.A1Y;
        } else {
            zA1V2 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880495920058L);
            c56102ex.A1Y = zA1V2;
            c56102ex.A1Z = true;
        }
        if (c56102ex.A0y) {
            zA1V3 = c56102ex.A0x;
        } else {
            zA1V3 = C18N.A1V(C1DO.A09, c56102ex.A1c, 2342157889709679547L);
            c56102ex.A0x = zA1V3;
            c56102ex.A0y = true;
        }
        if (c56102ex.A0a) {
            strBGU = c56102ex.A0B;
        } else {
            strBGU = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830451430217L);
            c56102ex.A0B = strBGU;
            c56102ex.A0a = true;
        }
        List listA00 = AbstractC56112ey.A00(strBGU);
        if (c56102ex.A1V) {
            zA1V4 = c56102ex.A1U;
        } else {
            zA1V4 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880499262431L);
            c56102ex.A1U = zA1V4;
            c56102ex.A1V = true;
        }
        if (c56102ex.A1N) {
            zA1V5 = c56102ex.A1M;
        } else {
            zA1V5 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880497427409L);
            c56102ex.A1M = zA1V5;
            c56102ex.A1N = true;
        }
        if (c56102ex.A0T) {
            strBGU2 = c56102ex.A05;
        } else {
            strBGU2 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830452872012L);
            c56102ex.A05 = strBGU2;
            c56102ex.A0T = true;
        }
        if (TextUtils.isEmpty(strBGU2) || (length = (strArrSplit = strBGU2.split(";")).length) <= 0) {
            linkedHashMap = c08540FuA0E;
        } else {
            linkedHashMap = new LinkedHashMap(length);
            int i2 = 0;
            do {
                String[] strArrSplit2 = strArrSplit[i2].split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                if (strArrSplit2.length == 2) {
                    linkedHashMap.put(strArrSplit2[0], strArrSplit2[1]);
                }
                i2++;
            } while (i2 < length);
        }
        if (c56102ex.A0S) {
            zA1V6 = c56102ex.A0R;
        } else {
            zA1V6 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880499327968L);
            c56102ex.A0R = zA1V6;
            c56102ex.A0S = true;
        }
        if (c56102ex.A0v) {
            zA1V7 = c56102ex.A0u;
        } else {
            zA1V7 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880498213847L);
            c56102ex.A0u = zA1V7;
            c56102ex.A0v = true;
        }
        boolean z2 = zA1V7 || (z && strBGU6 != null);
        if (!z || strBGU6 == null) {
            if (c56102ex.A0w) {
                strBGU6 = c56102ex.A0D;
            } else {
                strBGU6 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830451692362L);
                c56102ex.A0D = strBGU6;
                c56102ex.A0w = true;
            }
        }
        List listA002 = AbstractC56112ey.A00(strBGU6);
        if (c56102ex.A0s) {
            zA1V8 = c56102ex.A0r;
        } else {
            zA1V8 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880500179946L);
            c56102ex.A0r = zA1V8;
            c56102ex.A0s = true;
        }
        if (c56102ex.A0t) {
            strBGU3 = c56102ex.A0C;
        } else {
            strBGU3 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830453658445L);
            c56102ex.A0C = strBGU3;
            c56102ex.A0t = true;
        }
        List listA003 = AbstractC56112ey.A00(strBGU3);
        if (c56102ex.A0e) {
            zA1V9 = c56102ex.A0d;
        } else {
            zA1V9 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880500966387L);
            c56102ex.A0d = zA1V9;
            c56102ex.A0e = true;
        }
        if (c56102ex.A0P) {
            zA1V10 = c56102ex.A0O;
        } else {
            zA1V10 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880503260178L);
            c56102ex.A0O = zA1V10;
            c56102ex.A0P = true;
        }
        if (zA1V10) {
            if (c56102ex.A0Q) {
                strBGU4 = c56102ex.A04;
            } else {
                strBGU4 = ((MobileConfigUnsafeContext) c56102ex.A1c).BGU(C1DO.A09, 36877830456607568L);
                c56102ex.A04 = strBGU4;
                c56102ex.A0Q = true;
            }
            C24750yX.A0G(strBGU4, 0);
            if (strBGU4.length() != 0) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                try {
                    JSONArray jSONArray2 = new JSONArray(strBGU4);
                    int length3 = jSONArray2.length();
                    for (int i3 = 0; i3 < length3; i3++) {
                        arrayListA0t2.add(new QIZ(jSONArray2.getJSONObject(i3)));
                    }
                    listA0m = AbstractC12100Xa.A0m(arrayListA0t2);
                } catch (JSONException unused2) {
                }
            }
        }
        C3CJ c3cj = new C3CJ();
        c3cj.A09 = zA1V2;
        c3cj.A04 = listA00;
        c3cj.A0C = zA1V3;
        c3cj.A0E = zA1V4;
        c3cj.A01 = 40;
        c3cj.A00 = doubleTapTimeout;
        c3cj.A02 = j;
        c3cj.A0A = zA1V5;
        c3cj.A07 = linkedHashMap;
        c3cj.A08 = c08540FuA0E;
        c3cj.A0B = zA1V6;
        c3cj.A0F = z2;
        c3cj.A05 = listA002;
        c3cj.A0G = zA1V8;
        c3cj.A06 = listA003;
        c3cj.A0D = zA1V9;
        c3cj.A03 = listA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c56102ex.A1R) {
            zA1V11 = c56102ex.A1Q;
        } else {
            zA1V11 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880495657912L);
            c56102ex.A1Q = zA1V11;
            c56102ex.A1R = true;
        }
        if (c56102ex.A0c) {
            dAkV = c56102ex.A00;
        } else {
            dAkV = ((MobileConfigUnsafeContext) c56102ex.A1c).AkV(C1DO.A09, 37159305425846706L);
            c56102ex.A00 = dAkV;
            c56102ex.A0c = true;
        }
        if (c56102ex.A0b) {
            jA0A = c56102ex.A02;
        } else {
            jA0A = C18N.A0A(C1DO.A09, c56102ex.A1c, 36596355472559288L);
            c56102ex.A02 = jA0A;
            c56102ex.A0b = true;
        }
        if (c56102ex.A0g) {
            zA1V12 = c56102ex.A0f;
        } else {
            zA1V12 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880495788985L);
            c56102ex.A0f = zA1V12;
            c56102ex.A0g = true;
        }
        if (c56102ex.A1D) {
            zA1V13 = c56102ex.A1C;
        } else {
            zA1V13 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880500704239L);
            c56102ex.A1C = zA1V13;
            c56102ex.A1D = true;
        }
        QX2 qx2 = new QX2(dAkV, jA0A, zA1V11, zA1V12, zA1V13);
        if (c56102ex.A0G) {
            zA1V14 = c56102ex.A0F;
        } else {
            zA1V14 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880498344920L);
            c56102ex.A0F = zA1V14;
            c56102ex.A0G = true;
        }
        if (c56102ex.A0U) {
            iA0A = c56102ex.A01;
        } else {
            iA0A = (int) C18N.A0A(C1DO.A09, c56102ex.A1c, 36596355475115194L);
            c56102ex.A01 = iA0A;
            c56102ex.A0U = true;
        }
        long j2 = iA0A;
        if (c56102ex.A13) {
            zA1V15 = c56102ex.A12;
        } else {
            zA1V15 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880503718937L);
            c56102ex.A12 = zA1V15;
            c56102ex.A13 = true;
        }
        QIY qiy = new QIY();
        qiy.A01 = zA1V14;
        qiy.A00 = j2;
        qiy.A02 = zA1V15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c56102ex.A0k) {
            zA1V16 = c56102ex.A0j;
        } else {
            zA1V16 = C18N.A1V(C1DO.A09, c56102ex.A1c, 2342157889710400454L);
            c56102ex.A0j = zA1V16;
            c56102ex.A0k = true;
        }
        if (c56102ex.A0o) {
            zA1V17 = c56102ex.A0n;
        } else {
            zA1V17 = C18N.A1V(C1DO.A09, c56102ex.A1c, 2342157889717806110L);
            c56102ex.A0n = zA1V17;
            c56102ex.A0o = true;
        }
        if (c56102ex.A0m) {
            zA1V18 = c56102ex.A0l;
        } else {
            zA1V18 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880502408200L);
            c56102ex.A0l = zA1V18;
            c56102ex.A0m = true;
        }
        if (c56102ex.A0i) {
            zA1V19 = c56102ex.A0h;
        } else {
            zA1V19 = C18N.A1V(C1DO.A09, c56102ex.A1c, 2342157889717871647L);
            c56102ex.A0h = zA1V19;
            c56102ex.A0i = true;
        }
        if (c56102ex.A0N) {
            zA1V20 = c56102ex.A0M;
        } else {
            zA1V20 = C18N.A1V(C1DO.A09, c56102ex.A1c, 2342157889718068258L);
            c56102ex.A0M = zA1V20;
            c56102ex.A0N = true;
        }
        if (c56102ex.A1F) {
            zA1V21 = c56102ex.A1E;
        } else {
            zA1V21 = C18N.A1V(C1DO.A09, c56102ex.A1c, 36314880504439843L);
            c56102ex.A1E = zA1V21;
            c56102ex.A1F = true;
        }
        C52696Pro c52696Pro = new C52696Pro();
        c52696Pro.A02 = c3cj;
        c52696Pro.A00 = qx2;
        c52696Pro.A01 = qiy;
        c52696Pro.A05 = zA1V16;
        c52696Pro.A06 = zA1V18;
        c52696Pro.A07 = zA1V17;
        c52696Pro.A04 = zA1V19;
        c52696Pro.A03 = zA1V20;
        c52696Pro.A08 = zA1V21;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52696Pro;
    }

    @NeverInline
    public static final String A01(String str, Map map) {
        if (map == null || map.get(str) == null || !(map.get(str) instanceof String)) {
            return null;
        }
        return AnonymousClass001.A0c(str, map);
    }

    private void A02(C53757QaQ c53757QaQ, InterfaceC55812eU interfaceC55812eU) {
        c53757QaQ.A02(interfaceC55812eU);
        C56122ez c56122ez = this.A03;
        C24750yX.A0G(c56122ez, 1);
        if (c56122ez.A01.contains(interfaceC55812eU.Ajg()) || AbstractC12100Xa.A15(c56122ez.A00, interfaceC55812eU.Ajf()) || AbstractC12100Xa.A15(c56122ez.A02, interfaceC55812eU.Axo())) {
            String strAjg = interfaceC55812eU.Ajg();
            String strAjf = interfaceC55812eU.Ajf();
            String strAjh = interfaceC55812eU.Ajh();
            C24750yX.A0G(strAjg, 0);
            c53757QaQ.A01(new QIX(strAjg, strAjf, strAjh));
        }
    }

    public void A03(Intent intent, String str) {
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ == null || str == null) {
            return;
        }
        if (C24750yX.A0W("fbrpc", 1, str) || C24750yX.A0W(C33651cP.A0d, 1, str) || C24750yX.A0W("fb-messenger://user-thread/", 1, str)) {
            String dataString = intent.getDataString();
            if (dataString != null && (C24750yX.A0W("http://", 1, dataString) || C24750yX.A0W("https://", 1, dataString) || C24750yX.A0W("market://", 1, dataString))) {
                str = dataString;
            }
            c53757QaQ.A01(new QIX("", "ExternalNavigationModule", str));
        }
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        String str;
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ != null) {
            C0Js c0Js = this.A02.A04;
            C24750yX.A0G(c48442Bl, 0);
            String str2 = c48442Bl.A05;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = c48442Bl.A04;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c48442Bl.A03;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = c48442Bl.A02;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = (String) c48442Bl.A02("dest_module_uri");
            Map mapA05 = c48442Bl.A05();
            String strOptString = null;
            Object obj = mapA05 != null ? mapA05.get("last_event_context") : null;
            if ((obj instanceof String) && (str = (String) obj) != null) {
                try {
                    strOptString = C18N.A18(str).optString("event_trace_id", null);
                } catch (JSONException unused) {
                }
            }
            A02(c53757QaQ, new C3VV(c0Js, strOptString, "navigation_v2", str2, str3, str4, str5, str6, (String) c48442Bl.A02("manual_logging_reason")));
        }
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "GlobalGestureListener";
    }

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.InterfaceC76113eW
    public void CEM(C672332t c672332t) {
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ != null) {
            C24750yX.A0G(c672332t, 0);
            ((C4C8) C273418w.A0D(c53757QaQ.A09.A06)).Chn(new RunnableC54837RPo(c53757QaQ, new C69763Hf(c672332t)));
        }
    }

    @Override // p000X.InterfaceC76113eW
    public void CEN(C672332t c672332t) {
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ != null) {
            String str = c672332t.A0K;
            if (str != null && (C24750yX.A0W("fbrpc", 1, str) || C24750yX.A0W(C33651cP.A0d, 1, str) || C24750yX.A0W("fb-messenger://user-thread/", 1, str))) {
                c53757QaQ.A01(new QIX("", "ExternalNavigationModule", str));
            }
            C0Js c0Js = this.A02.A04;
            String str2 = c672332t.A0C;
            if (str2 == null) {
                str2 = "";
            }
            c53757QaQ.A02(new C3VV(c0Js, c672332t.A0D, str2, "", null, "", null, c672332t.A0K, null));
        }
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        String str3;
        String str4 = str2;
        String str5 = str;
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ != null) {
            C0Js c0Js = this.A02.A04;
            if (str == null) {
                str5 = "";
            }
            String strA01 = A01("source_module_class", map);
            if (str2 == null) {
                str4 = "";
            }
            String strA012 = A01("dest_module_class", map);
            String strA013 = A01("dest_module_uri", map);
            String strOptString = null;
            Object obj = map != null ? map.get("last_event_context") : null;
            if ((obj instanceof String) && (str3 = (String) obj) != null) {
                try {
                    strOptString = C18N.A18(str3).optString("event_trace_id", null);
                } catch (JSONException unused) {
                }
            }
            A02(c53757QaQ, new C3VV(c0Js, strOptString, "navigation", str5, strA01, str4, strA012, strA013, null));
        }
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ != null) {
            C51722OzI c51722OzI = c53757QaQ.A0A;
            C24750yX.A0G(motionEvent, 0);
            c51722OzI.A02.onTouchEvent(motionEvent);
        }
    }

    @Override // p000X.C44G
    public void Caf(MotionEvent motionEvent) {
        C52696Pro c52696Pro;
        C53757QaQ c53757QaQ = this.A01;
        if (c53757QaQ == null || (c52696Pro = this.A00) == null) {
            return;
        }
        Object obj = this.A02.A0E.get();
        C3CJ c3cj = c52696Pro.A02;
        C24750yX.A0G(c3cj, 1);
        if (!c3cj.A0F || (obj != null && c3cj.A05.contains(obj))) {
            if (c3cj.A0G && obj != null && c3cj.A06.contains(obj)) {
                return;
            }
            C51722OzI c51722OzI = c53757QaQ.A0A;
            C24750yX.A0G(motionEvent, 0);
            c51722OzI.A02.onTouchEvent(motionEvent);
        }
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
