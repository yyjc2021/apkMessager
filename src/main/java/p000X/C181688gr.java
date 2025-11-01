package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181688gr extends C1H4 {
    public final InterfaceC187048r6 A00;
    public final C6ZT A01;
    public final EnumC181448gJ A02;
    public final Capabilities A03;
    public final C1GB A04;

    public C181688gr(C1GB c1gb, InterfaceC187048r6 interfaceC187048r6, C6ZT c6zt, EnumC181448gJ enumC181448gJ, Capabilities capabilities) {
        this.A04 = c1gb;
        this.A02 = enumC181448gJ;
        this.A00 = interfaceC187048r6;
        this.A03 = capabilities;
        this.A01 = c6zt;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C49332Fj c49332Fj = this.A01 != null ? new C49332Fj(new C186618qK(this, 40)) : null;
        C2GO c2goA00 = C2GL.A00(c479229a.A06);
        c2goA00.A2P(this.A04);
        c2goA00.A1g(c49332Fj);
        return c2goA00.A2N();
    }
}
