package p000X;

import java.util.ArrayList;

/* renamed from: X.85z */
/* loaded from: classes5.dex */
public final class C1730085z extends C1H4 {
    public final long A00;
    public final C46F A01;

    public C1730085z(C46F c46f, long j) {
        this.A00 = j;
        this.A01 = c46f;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AnonymousClass865.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, AnonymousClass866.A00);
        C2JI.A00(c479229a, new C186738qX(13, c2jgA002, this, c2jgA00), new Object[]{Long.valueOf(this.A00)});
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61672qw(C0RG.A0u, 50.0f, 1)), new C61672qw(C0RG.A15, 50.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-26.0d);
        C29X c29x2 = new C29X(new C29X(null, new C61682qx(C0RG.A0C, 1, jDoubleToRawLongBits)), new C61682qx(C0RG.A0N, 1, jDoubleToRawLongBits));
        C2GO c2goA00 = C2GL.A00(c2h4.A00);
        c2goA00.A2P(new AnonymousClass867(((Number) c2jgA002.A00()).floatValue()));
        AbstractC49322Fi.A00(c2goA00, c29x2);
        c2h4.A00(((Boolean) c2jgA00.A00()).booleanValue() ? c2goA00.A2N() : null);
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
