package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6a0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136196a0 {
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public final InterfaceC17960lN A00;
    public final FbSharedPreferences A01;

    static {
        C4JC c4jcA06 = C1DM.A2y.A06("platform_apps/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A04 = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("install_launch_timestamp");
        C24750yX.A0C(c4jcA062);
        A02 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("stats/");
        C24750yX.A0C(c4jcA063);
        A03 = (C28051Cd) c4jcA063;
    }

    public C136196a0() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        this.A01 = fbSharedPreferences;
        this.A00 = interfaceC17960lN;
    }
}
