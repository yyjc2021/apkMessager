package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;

/* renamed from: X.5wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126115wb {
    public final int A00;
    public final C273418w A03 = C273518x.A00(16494);
    public final C273418w A01 = C273518x.A00(68641);
    public final HashMap A02 = new HashMap();

    public C126115wb(int i) {
        this.A00 = i;
    }

    public static final QuickPerformanceLogger A00(C126115wb c126115wb) {
        return (QuickPerformanceLogger) c126115wb.A03.A00.get();
    }

    public final void A01(Integer num) {
        C24750yX.A0G(num, 1);
        A00(this).markerStart(3488631, this.A00, false);
        A03("logger_environment", num.intValue() != 0 ? "MIB_TYPES" : "FB4A_ALL_TYPES");
        A05("is_network_connected", ((C126125wc) C272118f.A01(65825)).A00.A0T());
        A05("is_freemode", ((AbstractC90794Lp) C272118f.A01(98397)).A0R());
    }

    public final void A02(String str) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        int i = this.A00;
        if (quickPerformanceLoggerA00.isMarkerOn(3488631, i)) {
            A00(this).markerPoint(3488631, i, str);
        }
    }

    public final void A03(String str, String str2) {
        if (str2 != null) {
            QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
            int i = this.A00;
            if (quickPerformanceLoggerA00.isMarkerOn(3488631, i)) {
                A00(this).markerAnnotate(3488631, i, str, str2);
                this.A02.put(str, str2);
            }
        }
    }

    public final void A04(String str, String str2, String str3, String str4, short s) {
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (216 == s && C18N.A1X(C1CO.A08(), 36323543444771116L)) {
            C273418w.A0G(this.A01);
            C24750yX.A0G(fbUserSessionA02, 0);
            InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
            C24750yX.A0G(interfaceC12540aGA0K, 0);
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, "cnp_push_notif_suppressed");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("ndid", str2);
                c62112rgA0A.A7f("pi_nid", str3);
                c62112rgA0A.A7f("push_source", str4);
                c62112rgA0A.Beo();
            }
            if ((str2 == null || str3 == null) && A00(this).isMarkerOn(3488631, this.A00)) {
                if (str2 == null) {
                    A05("unsuccessful_null_ndid", true);
                }
                if (str3 == null) {
                    A05("unsuccessful_null_pinid", true);
                }
            }
        }
        if (A00(this).isMarkerOn(3488631, this.A00)) {
            A03("unsuccessful_reason", str);
            if (3 == s) {
                A06((short) 3);
            } else if (216 == s) {
                A06((short) 216);
            }
        }
    }

    public final void A05(String str, boolean z) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        int i = this.A00;
        if (quickPerformanceLoggerA00.isMarkerOn(3488631, i)) {
            A00(this).markerAnnotate(3488631, i, str, z);
            this.A02.put(str, String.valueOf(z));
        }
    }

    public final void A06(short s) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        int i = this.A00;
        if (quickPerformanceLoggerA00.isMarkerOn(3488631, i)) {
            A00(this).markerEnd(3488631, i, s);
        }
    }
}
