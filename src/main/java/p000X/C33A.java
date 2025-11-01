package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.33A, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33A extends C1H4 {
    public MigColorScheme A00;
    public CharSequence A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        c2ijA05.A2H(true);
        c2ijA05.A2D(true);
        C2II c2ii = c2ijA05.A00;
        c2ii.A0a = false;
        c2ijA05.A2W(this.A01);
        c2ijA05.A2U(C2I4.A04.A00(C41681s6.A00(c41681s6)));
        c2ijA05.A2Q(C2IH.A0A.textSizeSp);
        MigColorScheme migColorScheme = this.A00;
        c2ii.A0L = migColorScheme.B7S();
        c2ii.A0B = migColorScheme.AwF();
        c2ijA05.A0y(18.0f);
        c2ijA05.A0x(8.0f);
        c2ijA05.A10(24.0f);
        return c2ijA05.A2N();
    }
}
