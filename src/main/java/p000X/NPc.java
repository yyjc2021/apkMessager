package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NPc {
    public final C273418w A03 = AbstractC93734aB.A0X();
    public final EnumC56835SXy A02 = EnumC56835SXy.A0F;
    public String A01 = AbstractC104534v3.A01();
    public String A00 = "";

    public static final LinkedHashMap A00(Map map, boolean z) {
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("api_type", z ? C18M.A00(286) : "GraphAPI"));
        if (map != null) {
            linkedHashMapA07.putAll(map);
        }
        return linkedHashMapA07;
    }

    public static final C03R A01(MI9 mi9) {
        String str;
        String strA0Z;
        switch (mi9.ordinal()) {
            case 0:
            case 23:
            case 25:
                str = "PROVIDER";
                strA0Z = mi9.resultMessage;
                break;
            case 1:
            case 11:
                str = "SETUP";
                strA0Z = mi9.resultMessage;
                break;
            case 2:
            case 7:
            case 8:
            case 12:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
                str = "DCP";
                strA0Z = mi9.resultMessage;
                break;
            case 3:
            case 22:
            case 24:
                str = "SUCCESS";
                strA0Z = mi9.resultMessage;
                break;
            case 4:
            case 9:
            case 10:
            case 13:
            case 21:
            case 27:
            default:
                strA0Z = AbstractC10760Rg.A0Z(AbstractC165597oP.A00(393), mi9.resultMessage);
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
            case 5:
            case 6:
            case 17:
            case 26:
            case 28:
                str = "USER";
                strA0Z = mi9.resultMessage;
                break;
        }
        return C18N.A17(str, strA0Z);
    }

    public static void A02(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, NPc nPc, String str) {
        abstractC09640Lv.A01(anonymousClass088, "flow_step");
        abstractC09640Lv.A07(TraceFieldType.RequestID, str);
        abstractC09640Lv.A07("view_name", "instant_game_iap_purchases");
        abstractC09640Lv.A06("app_id", Long.valueOf(Long.parseLong(nPc.A00)));
        c62112rg.A7h(abstractC09640Lv, "event_payload");
    }

    public static void A03(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, NPc nPc, Map map, boolean z) {
        abstractC09640Lv.A06("app_id", Long.valueOf(Long.parseLong(nPc.A00)));
        c62112rg.A7h(abstractC09640Lv, "event_payload");
        c62112rg.A6Z("extra_data", A00(map, z));
    }

    public static void A04(C62112rg c62112rg, NPc nPc, String str) {
        c62112rg.A7f("session_id", str);
        c62112rg.A5q(nPc.A02, "product_type");
        c62112rg.A5q(AbstractC48715NMr.A00, "platform");
        c62112rg.A6X("actual_event_time", Long.valueOf(System.currentTimeMillis()));
    }

    public static final void A05(NPc nPc, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPc.A03), "client_create_instantgameiap_fail");
        if (c62112rgA0A.isSampled()) {
            String str = nPc.A01;
            A04(c62112rgA0A, nPc, str);
            AbstractC44813L6s.A0y(C45107LOy.A00(str), c62112rgA0A, map);
        }
    }

    public static final void A06(NPc nPc, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPc.A03), "client_load_instantgameiap_fail");
        if (c62112rgA0A.isSampled()) {
            String str = nPc.A01;
            A04(c62112rgA0A, nPc, str);
            C45107LOy c45107LOyA00 = C45107LOy.A00(str);
            AbstractC44810L6p.A1B(c45107LOyA00, "instant_game_iap_purchases");
            AbstractC44813L6s.A0y(c45107LOyA00, c62112rgA0A, map);
        }
    }

    public final void A07(MI9 mi9, String str, String str2, Map map) {
        String str3;
        String str4;
        boolean zA0V = C24750yX.A0V(str, str2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_purchase_gamingteamiap_fail");
        if (c62112rgA0A.isSampled()) {
            C03R c03rA01 = mi9 != null ? A01(mi9) : null;
            String str5 = this.A01;
            A04(c62112rgA0A, this, str5);
            A03(C45106LOx.A00(str5, str), c62112rgA0A, this, map, zA0V);
            if (c03rA01 != null && (str4 = (String) c03rA01.second) != null) {
                str2 = str4;
            }
            c62112rgA0A.A7f("error_message", str2);
            if (c03rA01 == null || (str3 = (String) c03rA01.first) == null) {
                str3 = "";
            }
            c62112rgA0A.A7f(TraceFieldType.ErrorCode, str3);
            c62112rgA0A.Beo();
        }
    }

    public final void A08(String str, Map map, boolean z) {
        C24750yX.A0G(str, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_consume_gamingteamiap_init");
        if (c62112rgA0A.isSampled()) {
            String str2 = this.A01;
            A04(c62112rgA0A, this, str2);
            C45106LOx c45106LOx = new C45106LOx();
            c45106LOx.A01(MKZ.CONSUME, "flow_step");
            c45106LOx.A07(TraceFieldType.RequestID, str2);
            c45106LOx.A06("purchase_token", C18O.A0c(str));
            A03(c45106LOx, c62112rgA0A, this, map, z);
            c62112rgA0A.Beo();
        }
    }

    public final void A09(String str, Map map, boolean z) {
        C24750yX.A0G(str, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_consume_gamingteamiap_success");
        if (c62112rgA0A.isSampled()) {
            String str2 = this.A01;
            A04(c62112rgA0A, this, str2);
            C45106LOx c45106LOx = new C45106LOx();
            c45106LOx.A01(MKZ.CONSUME, "flow_step");
            c45106LOx.A07(TraceFieldType.RequestID, str2);
            c45106LOx.A06("purchase_token", C18O.A0c(str));
            A03(c45106LOx, c62112rgA0A, this, map, z);
            c62112rgA0A.Beo();
        }
    }

    public final void A0A(String str, Map map, boolean z) {
        C24750yX.A0G(str, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_load_gamingteamiap_fail");
        if (c62112rgA0A.isSampled()) {
            String str2 = this.A01;
            A04(c62112rgA0A, this, str2);
            A02(MKZ.GET_CATALOG, new C45106LOx(), c62112rgA0A, this, str2);
            AbstractC22352AkD.A1E(c62112rgA0A, A00(map, z));
            c62112rgA0A.A7f("error_message", str);
            c62112rgA0A.Beo();
        }
    }

    public final void A0B(String str, Map map, boolean z) {
        C24750yX.A0G(str, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_load_gamingteamiap_fail");
        if (c62112rgA0A.isSampled()) {
            String str2 = this.A01;
            A04(c62112rgA0A, this, str2);
            A02(MKZ.GET_PURCHASES, new C45106LOx(), c62112rgA0A, this, str2);
            AbstractC22352AkD.A1E(c62112rgA0A, A00(map, z));
            c62112rgA0A.A7f("error_message", str);
            c62112rgA0A.Beo();
        }
    }

    public final void A0C(Map map, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_load_gamingteamiap_init");
        if (c62112rgA0A.isSampled()) {
            String str = this.A01;
            A04(c62112rgA0A, this, str);
            A02(MKZ.GET_CATALOG, new C45106LOx(), c62112rgA0A, this, str);
            AbstractC44811L6q.A0y(c62112rgA0A, A00(map, z));
        }
    }

    public final void A0D(Map map, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_load_gamingteamiap_success");
        if (c62112rgA0A.isSampled()) {
            String str = this.A01;
            A04(c62112rgA0A, this, str);
            A02(MKZ.GET_CATALOG, new C45106LOx(), c62112rgA0A, this, str);
            AbstractC44811L6q.A0y(c62112rgA0A, A00(map, z));
        }
    }

    public final void A0E(Map map, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_load_gamingteamiap_init");
        if (c62112rgA0A.isSampled()) {
            String str = this.A01;
            A04(c62112rgA0A, this, str);
            A02(MKZ.GET_PURCHASES, new C45106LOx(), c62112rgA0A, this, str);
            AbstractC44811L6q.A0y(c62112rgA0A, A00(map, z));
        }
    }

    public final void A0F(Map map, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "client_load_gamingteamiap_success");
        if (c62112rgA0A.isSampled()) {
            String str = this.A01;
            A04(c62112rgA0A, this, str);
            A02(MKZ.GET_PURCHASES, new C45106LOx(), c62112rgA0A, this, str);
            AbstractC44811L6q.A0y(c62112rgA0A, A00(map, z));
        }
    }
}
