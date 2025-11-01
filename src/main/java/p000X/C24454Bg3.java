package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bg3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24454Bg3 extends C1H4 {
    public int A00;
    public C1GB A01;
    public C29X A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24046BYt c24046BYtA05 = C25410BwA.A05(AbstractC22352AkD.A0N(c479229a));
        c24046BYtA05.A01.A02 = this.A03;
        c24046BYtA05.A02.set(0);
        c24046BYtA05.A2O(this.A01);
        boolean z = this.A04;
        C25410BwA c25410BwA = c24046BYtA05.A01;
        c25410BwA.A03 = z;
        c25410BwA.A00 = this.A00;
        AbstractC49322Fi.A00(c24046BYtA05, this.A02);
        AbstractC88894Cm.A00(c24046BYtA05.A02, c24046BYtA05.A03);
        c24046BYtA05.A0D();
        C25410BwA c25410BwA2 = c24046BYtA05.A01;
        C24750yX.A0C(c25410BwA2);
        return c25410BwA2;
    }
}
