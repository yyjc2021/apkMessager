package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class GIN {
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public final InterfaceC17960lN A00;
    public final FbSharedPreferences A01;

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A04, "background_location_reporting/");
        A04 = c28051CdA0S;
        A03 = C18N.A0S(c28051CdA0S, "location_history_enabled");
        A02 = C18N.A0S(c28051CdA0S, "last_refresh_time_ms");
    }

    public GIN() {
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        this.A01 = fbSharedPreferencesA0W;
        this.A00 = interfaceC17960lNA09;
    }
}
