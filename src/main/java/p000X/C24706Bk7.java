package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;

/* renamed from: X.Bk7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24706Bk7 extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public MigColorScheme A02;
    public NotePrompt A03;
    public C81433qH A04;
    public DUN A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22362AkN.A0Q(C61682qx.A00(null, C0RG.A0j, 1, AbstractC165617oR.A04()), 16.0d, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029227);
        long jA0B = AbstractC165627oS.A0B();
        Integer num = C0RG.A0D;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA0B);
        MigColorScheme migColorScheme = this.A02;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29978E3t.A00(c2h4A0V, this, 44));
        EnumC112645Ps enumC112645Ps = EnumC112645Ps.A03;
        EnumC94054aj enumC94054aj = EnumC94054aj.A02;
        c2h4A0V.A00(new C25080Bq9(c49332FjA0b, c29xA00, enumC112645Ps, enumC94054aj, migColorScheme, strA08, strA08, true));
        if (!this.A06) {
            i = this.A03.A06.A1m ? 2132029224 : 2132029205;
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
        }
        String strA082 = AbstractC480029j.A08(c2h4A0V, i);
        c2h4A0V.A00(new C25040BpV(AbstractC165607oQ.A0b(C29976E3r.A01(this, 3)), AbstractC165637oT.A0O(null, num, 14.0d, zA1b ? 1 : 0), enumC94054aj, this.A02, strA082, strA082, true));
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
