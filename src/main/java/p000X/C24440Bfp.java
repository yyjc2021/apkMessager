package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bfp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24440Bfp extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A0G();
        c2heA0p.A2p(this.A03);
        int i = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(this.A00);
        c2heA0p.A2q(StringFormatUtil.formatStrLocaleSafe("%s/%s", numValueOf, numValueOf2));
        c2heA0p.A2L(AbstractC22356AkH.A0t(c2h4A0V, numValueOf, numValueOf2, 2132029193));
        c2heA0p.A2W();
        c2heA0p.A2n(i < 55 ? C29V.A0B : C29V.A06);
        c2heA0p.A1z(AnonymousClass277.TOP, 2132344837);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
