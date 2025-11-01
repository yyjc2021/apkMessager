package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bjf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24678Bjf extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public InterfaceC82763se A02;
    public MigColorScheme A03;
    public E8T A04;
    public ImmutableList A05;
    public List A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        List list = this.A06;
        MigColorScheme migColorScheme = this.A03;
        int i = this.A00;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C120725mb(null, null, EnumC44251wz.A04, null, migColorScheme, EnumC120715ma.A02, this.A04, list, i, true, false, false), c2h4A0V);
        C480129k c480129kA05 = C29h.A05(c41681s6A0M);
        c480129kA05.A2P(this.A01);
        c480129kA05.A2Q(DQ4.A00);
        InterfaceC82763se interfaceC82763se = this.A02;
        C29h c29h = c480129kA05.A01;
        c29h.A05 = interfaceC82763se;
        c29h.A0C = false;
        C24750yX.A0G(migColorScheme, 0);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
        c2h4A0V.A00(c480129kA05.A2N());
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6A0M);
        c22957AuUA05.A2O(this.A05);
        c22957AuUA05.A0K();
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s6A0N, c2h4A0V);
    }
}
