package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.GRo */
/* loaded from: classes7.dex */
public final class C34433GRo {
    @NeverInline
    public static final void A00(int i) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1744));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0F("action_type");
            C62112rg.A07(c62112rgA0A, "upsell_type", i);
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(int i, int i2) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1745));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "upsell_type", i);
            c62112rgA0A.A6X("seen_times", C18N.A0l(i2));
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(FbUserSession fbUserSession, String str, String str2, String str3, String str4, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_interop_reachability_setting_client_interaction");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FNM.valueOf(str), "setting_name");
            c62112rgA0A.A0H("interaction_type");
            c62112rgA0A.A5q(FNN.valueOf(str2), "setting_from_value");
            c62112rgA0A.A5q(FNN.valueOf(str3), "setting_to_value");
            c62112rgA0A.A5N("setting_change_succeeded", Boolean.valueOf(z));
            c62112rgA0A.A7f(TraceFieldType.RequestID, str4);
            c62112rgA0A.Beo();
        }
    }

    public static final void A03(String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_interop_reachability_setting_client_interaction");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FNM.valueOf(str), "setting_name");
            c62112rgA0A.A0F("interaction_type");
            c62112rgA0A.Beo();
        }
    }
}
