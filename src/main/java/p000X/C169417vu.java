package p000X;

import java.util.ArrayList;

/* renamed from: X.7vu */
/* loaded from: classes5.dex */
public final class C169417vu extends C1H4 {
    public final C1GB A00;
    public final C29X A01;
    public final float[] A02;

    public C169417vu(C1GB c1gb, C29X c29x, float[] fArr) {
        C24750yX.A0G(c1gb, 1);
        C24750yX.A0G(fArr, 2);
        this.A00 = c1gb;
        this.A02 = fArr;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1290065y c1290065y = (C1290065y) C2J4.A00(c479229a, new C186528qB(this, 25), new Object[]{this.A02});
        C03R[] c03rArr = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29x2 = new C29X(null, new C61692qy(num, c2gd, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        Integer num2 = C0RG.A01;
        c2h4.A00(new C140606hv(new C29X(c29x2, new C61682qx(num2, 1, jDoubleToRawLongBits)), c1290065y));
        c2h4.A00(this.A00);
        c2h4.A00(new C140616hw(new C29X(new C29X(null, new C61692qy(num, c2gd, 1)), new C61682qx(num2, 1, jDoubleToRawLongBits)), c1290065y));
        return new C2YA(C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, null, null, false), c03rArr, null);
    }
}
