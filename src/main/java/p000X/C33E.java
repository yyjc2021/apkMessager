package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.33E, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33E extends C1H4 {
    public float A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        c2ijA05.A2W(this.A02);
        c2ijA05.A2U(C2I4.A04.A00(C41681s6.A00(c41681s6)));
        c2ijA05.A2Q(C2IH.A07.textSizeSp);
        MigColorScheme migColorScheme = this.A01;
        int iB7S = migColorScheme.B7S();
        C2II c2ii = c2ijA05.A00;
        c2ii.A0L = iB7S;
        c2ii.A0B = migColorScheme.AwF();
        c2ijA05.A1t(AnonymousClass277.START, this.A00);
        return c2ijA05.A2N();
    }
}
