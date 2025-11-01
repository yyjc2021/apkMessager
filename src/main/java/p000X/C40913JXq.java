package p000X;

import com.facebook.location.platform.api.Location;
import java.util.Map;

/* renamed from: X.JXq */
/* loaded from: classes8.dex */
public final class C40913JXq {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C273518x.A00(83180);

    public final void A00(C6HV c6hv, String str, String str2) {
        if (((C40850JVc) C273418w.A0D(this.A00)).A00(C1BN.A02())) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "montage_client_unification_debug_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str2);
            String strName = c6hv != null ? c6hv.name() : null;
            if (strName == null) {
                strName = "";
            }
            AbstractC93734aB.A1M(c62112rgA0A, strName);
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("montage_session_id", str);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(C6HV c6hv, String str, String str2, Map map) {
        AbstractC93754aD.A1L(c6hv, map);
        if (((C40850JVc) C273418w.A0D(this.A00)).A00(C1BN.A02())) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "montage_client_unification_debug_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str2);
            AbstractC93734aB.A1M(c62112rgA0A, c6hv.name());
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("montage_session_id", str);
            c62112rgA0A.A6Z(Location.EXTRAS, map);
            c62112rgA0A.Beo();
        }
    }
}
