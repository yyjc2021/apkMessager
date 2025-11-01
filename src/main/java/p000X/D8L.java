package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DeuteranopiaColorScheme;
import com.facebook.mig.scheme.schemes.ProtanopiaColorScheme;
import com.facebook.mig.scheme.schemes.TritanopiaColorScheme;

/* loaded from: classes6.dex */
public final class D8L {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final String A01 = C18P.A0i();

    public static final int A00(MigColorScheme migColorScheme) {
        if (migColorScheme instanceof TritanopiaColorScheme) {
            return 0;
        }
        if (migColorScheme instanceof ProtanopiaColorScheme) {
            return 2;
        }
        return migColorScheme instanceof DeuteranopiaColorScheme ? 1 : 3;
    }

    public static void A01(C62112rg c62112rg, D8L d8l) {
        c62112rg.A7f("msgr_setting_accessibility_session_id", d8l.A01);
        c62112rg.A7f("msgr_setting_accessibilty_subsection_session_id", "");
        c62112rg.A0F("accessibility_type");
    }
}
