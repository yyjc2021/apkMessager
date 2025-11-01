package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41870Jqq {
    public C41870Jqq() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final LinkedHashMap A00() {
        return C05A.A07(AbstractC22356AkH.A1b("is_from_switcher", ConstantsKt.CAMERA_ID_FRONT, C18N.A17("is_from_logged_out", ConstantsKt.CAMERA_ID_FRONT)));
    }

    public static final void A01(String str) {
        LinkedHashMap linkedHashMapA00 = A00();
        C62112rg c62112rgA0A = C18O.A0A(((C41599JkF) C273418w.A0D(JJN.A00)).A00, "caa_aymh_client_events_fb");
        if (c62112rgA0A.isSampled()) {
            C37704HvH c37704HvH = new C37704HvH();
            c37704HvH.A07("event", str);
            c37704HvH.A07("event_flow", "aymh");
            c37704HvH.A07("event_step", "home_page");
            c37704HvH.A07("event_category", "aymh_home_page_interaction");
            c37704HvH.A07("waterfall_id", C41599JkF.A00());
            c37704HvH.A07("access_flow_version", "F2_FLOW");
            c37704HvH.A09("extra_client_data", linkedHashMapA00);
            c37704HvH.A06(AbstractC44809L6o.A00(7), 0L);
            c37704HvH.A07("exception_message", "");
            c37704HvH.A07(AbstractC44809L6o.A00(52), C18O.A0e());
            c62112rgA0A.A7h(c37704HvH, "core");
            c62112rgA0A.A7h(new C37703HvG(), "aymh_params");
            c62112rgA0A.Beo();
        }
    }

    @NeverInline
    public final void A02(String str, String str2, Map map) {
        C24750yX.A0G(str2, 1);
        LinkedHashMap linkedHashMapA00 = A00();
        linkedHashMapA00.put("fblite_client_id", "");
        AbstractC33121bL.A0L(str, "login_manual", "login_home_page_interaction", str2, C05A.A05(linkedHashMapA00, map));
    }
}
