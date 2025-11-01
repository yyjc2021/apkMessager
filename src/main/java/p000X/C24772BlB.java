package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;

/* renamed from: X.BlB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24772BlB extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public InterfaceC162287iU A03;
    public E7D A04;
    public C44811xz A05;
    public EFT A06;
    public MigColorScheme A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        LightColorScheme.A00();
        E7D e7d = this.A04;
        C24750yX.A0G(e7d, 0);
        InterfaceC162287iU interfaceC162287iU = this.A03;
        C24750yX.A0G(interfaceC162287iU, 0);
        MigColorScheme migColorScheme = this.A07;
        C24750yX.A0G(migColorScheme, 0);
        C27315CsV c27315CsV = new C27315CsV(interfaceC162287iU, e7d, migColorScheme, false, this.A08);
        BZE bzeA05 = C25384Bvk.A05(c479229a.A06);
        bzeA05.A2P(this.A01);
        bzeA05.A2Q(c27315CsV);
        bzeA05.A01.A00 = this.A00;
        bzeA05.A11(6.0f);
        bzeA05.A14(R.attr._name_removed__res_0x7f040bca);
        AbstractC22355AkG.A1H(bzeA05, new C22538AnI(24, c479229a, this));
        bzeA05.A1f(C22538AnI.A00(c479229a, this, 25));
        bzeA05.A1a(this.A02);
        C25384Bvk c25384BvkA2N = bzeA05.A2N();
        C24750yX.A0C(c25384BvkA2N);
        return c25384BvkA2N;
    }
}
