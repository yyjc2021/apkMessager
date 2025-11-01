package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7p5, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C7p5 {
    public static final void A00(C146676sx c146676sx, C146646su c146646su, C140626hx c140626hx, C0K4 c0k4, C0K4 c0k42, boolean z, boolean z2) {
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        C0K4 c0k4AmX = c149256xQ.AmX();
        C0K4 c0k4AzV = c149256xQ.AzV();
        C7p6 c7p6 = new C7p6();
        C72q c72q = z2 ? new C72q(new C149296xU(c140626hx.AZ5(), c140626hx.Ar1()), "zero_messaging_stickers_placeholder") : null;
        C24750yX.A0G(c0k4AmX, 1);
        C24750yX.A0G(c0k4AzV, 3);
        c140626hx.A0C(new C165967p9(c140626hx, c7p6, c72q, c0k4AmX, c0k4AzV, c0k4, c0k42, new C187238rR(c140626hx, 23), new E52(c140626hx, 4), z));
        c140626hx.A0B(new C22394Aku(27, c146676sx, c140626hx, c146646su));
    }

    public static final void A01(C140626hx c140626hx) {
        C131586Hi c131586Hi = (C131586Hi) AbstractC272018e.A05(68202);
        C146646su c146646su = (C146646su) C272118f.A01(68199);
        C146666sw c146666sw = (C146666sw) C272118f.A01(68494);
        A00(new C146676sx(c140626hx.Ao0(), c140626hx.Ao4(), c131586Hi, new C137236bs(c140626hx.AZ5()), c140626hx.Adn(), c146666sw), c146646su, c140626hx, null, null, true, true);
    }

    @NeverInline
    public static final void A02(C140626hx c140626hx) {
        A00(null, null, c140626hx, new C149536xs(new C186578qG(c140626hx, 33)), new C149536xs(new C186578qG(c140626hx, 34)), false, false);
    }
}
