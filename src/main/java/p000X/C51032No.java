package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2No */
/* loaded from: classes2.dex */
public final class C51032No {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1Ae A04;

    public C51032No(C1Ae c1Ae) {
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 98371);
        this.A02 = C273318u.A03(interfaceC76673fl, 16689);
        this.A03 = C273318u.A03(interfaceC76673fl, 67053);
    }

    public final boolean A00() {
        return ((C40321pS) this.A02.A00.get()).A00().A02() && ((C40331pT) this.A03.A00.get()).A03() && ((FbSharedPreferences) this.A00.A00.get()).Ac7(C1DM.A3D, true);
    }

    @NeverInline
    public final boolean A01() {
        return ((FbSharedPreferences) this.A00.A00.get()).Ac7(C1DM.A0H, true);
    }
}
