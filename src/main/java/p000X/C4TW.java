package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.4TW, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4TW {
    public static final C1GB A00(InterfaceC881248q interfaceC881248q, C81653qe c81653qe) {
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), C0RG.A00, 0, Double.doubleToRawLongBits(c81653qe.A03)), C0RG.A0C, 0, Double.doubleToRawLongBits(c81653qe.A00)), C0RG.A0N, 1, Double.doubleToRawLongBits(c81653qe.A02)), C0RG.A0u, 1, Double.doubleToRawLongBits(c81653qe.A01)), new C61672qw(C0RG.A01, 0.0f, 2));
        if (c81653qe.A05) {
            Integer num = c81653qe.A04;
            if (num != null) {
                return new C5LK(null, null, c29x, num, null, "notes_easter_egg", "decoration", 1.0f, 0, c81653qe.A06);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Integer num2 = c81653qe.A04;
        if (num2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Drawable drawableA07 = AbstractC480029j.A07(interfaceC881248q, num2.intValue());
        C49312Fh c49312FhA05 = C49302Fg.A05(interfaceC881248q.AgU(), 0);
        c49312FhA05.A2S(drawableA07);
        c49312FhA05.A2Q();
        c49312FhA05.A2P();
        AbstractC49322Fi.A00(c49312FhA05, c29x);
        return c49312FhA05.A2N();
    }
}
