package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.Bb3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24144Bb3 extends C1H4 {
    public int A00;
    public C194999Ho A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC78663l7 enumC78663l7 = (EnumC78663l7) this.A01.A01;
        if (enumC78663l7 == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(this.A00);
        Drawable drawableA00 = C22386Akm.A00(c479229a, this, new Object[]{numValueOf}, 28);
        Drawable drawableA002 = C22386Akm.A00(c479229a, this, new Object[]{numValueOf}, 30);
        Drawable drawableA003 = C22386Akm.A00(c479229a, this, new Object[]{numValueOf}, 32);
        Drawable drawableA004 = C22386Akm.A00(c479229a, this, new Object[0], 29);
        Drawable drawableA005 = C22386Akm.A00(c479229a, this, new Object[0], 31);
        C28u c28u = C28u.FLEX_END;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C196389Nh(null, drawableA003, null, C2GD.RELATIVE, 16.08f, 21.44f, 21.44f, -16.0f, 24.0f));
        C2GD c2gd = C2GD.ABSOLUTE;
        c2h4A0V.A00(new C196389Nh(drawableA005, drawableA002, null, c2gd, 21.119999f, 29.92f, 28.16f, -4.0f, 10.0f));
        c2h4A0V.A00(new C196389Nh(drawableA004, drawableA00, enumC78663l7, c2gd, 24.0f, 34.0f, 32.0f, 4.0f, 0.0f));
        return C2H5.A0L(c41681s6, c2h4A0V, null, c28u, enumC49622Gn);
    }
}
