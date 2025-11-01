package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaW */
/* loaded from: classes6.dex */
public final class C24111BaW extends C1H4 {
    public MigColorScheme A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (!this.A01) {
            return null;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 100.0f, 0);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA00, num, 100.0f, 0), C0RG.A0u, false, 2);
        MigColorScheme migColorScheme = this.A00;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA01, num, migColorScheme.Abf(), 2);
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC22355AkG.A0I(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Q);
    }
}
