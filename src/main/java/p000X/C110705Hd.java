package p000X;

import com.facebook.inject.FbInjector;

/* renamed from: X.5Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110705Hd {
    public final C02P A00;
    public final C0M4 A01;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A07 = new C271818c(114698);
    public final C0M4 A02 = new C271818c(65663);

    public C110705Hd() {
        this.A0B = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16826);
        this.A03 = new C271918d(115239);
        this.A0A = new C271818c(131185);
        this.A08 = new C271818c(16674);
        this.A05 = new C271818c(66262);
        this.A04 = new C271818c(49161);
        this.A01 = new C271818c(65727);
        this.A09 = new C271818c(131186);
        this.A00 = (C02P) C272118f.A01(131141);
        this.A06 = C273518x.A00(131090);
    }

    public boolean A00() {
        return (((C57422hk) this.A0B.get()).A02().contains("mobile") || C18N.A0Q(this.A02).Ac7(C18N.A0T(C18O.A0N().A01), false)) ? false : true;
    }
}
