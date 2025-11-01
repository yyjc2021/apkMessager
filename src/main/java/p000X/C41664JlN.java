package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.JlN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41664JlN {
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public final C273418w A00 = C18N.A0L();

    static {
        C28051Cd c28051Cd = C1DM.A2T;
        A02 = C18O.A0K(c28051Cd, "should_show_sayt_disclosure_banner");
        A01 = C18O.A0K(c28051Cd, "sayt_disclosure_banner_shown");
    }

    public final void A00() {
        C0M4 c0m4 = this.A00.A00;
        if (C18N.A1W((FbSharedPreferences) c0m4.get(), A01)) {
            return;
        }
        AbstractC22359AkK.A1Q(((FbSharedPreferences) c0m4.get()).edit(), A02);
    }
}
