package p000X;

import java.util.ArrayList;

/* renamed from: X.3ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78973ll extends C1H4 {
    public final float A00;
    public final float A01;
    public final int A02;

    public C78973ll(int i, float f, float f2) {
        this.A02 = i;
        this.A01 = f;
        this.A00 = f2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C02M.A05("UnreadBadgeComponent.render", 429372241);
        try {
            C29Y c29y = C29X.A02;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A00);
            C29X c29x = new C29X(new C29X(null, new C61682qx(C0RG.A00, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A0C, 0, jDoubleToRawLongBits));
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
            C78993ln c78993lnA05 = C78983lm.A05(c2h4.A00);
            c78993lnA05.A2R(this.A02);
            c78993lnA05.A2Q(this.A01);
            c2h4.A00(c78993lnA05.A2O());
            AnonymousClass271 anonymousClass271A0g = C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, enumC49622Gn, null, false);
            C02M.A00(-1808654421);
            return anonymousClass271A0g;
        } catch (Throwable th) {
            C02M.A00(-364342595);
            throw th;
        }
    }
}
