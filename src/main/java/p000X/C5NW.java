package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5NW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5NW implements InterfaceC22548AnS {
    public static final C33331bj A01;
    public final MigColorScheme A00;

    static {
        C33291be c33291be = new C33291be();
        c33291be.A01 = false;
        c33291be.A00 = true;
        A01 = c33291be.A00();
    }

    public C5NW(MigColorScheme migColorScheme) {
        this.A00 = migColorScheme;
    }

    @Override // p000X.InterfaceC22548AnS
    public boolean BWL() {
        return AnonymousClass001.A1U(this.A00.CsK(A01));
    }

    @Override // p000X.InterfaceC22548AnS
    public int CsH(Integer num) {
        C24750yX.A0G(num, 0);
        return this.A00.CsG(AbstractC78703lB.A00(num));
    }
}
