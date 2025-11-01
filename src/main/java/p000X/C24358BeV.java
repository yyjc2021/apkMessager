package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.BeV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24358BeV extends C1H4 {
    public FbUserSession A00;
    public C26845CkV A01;
    public C23933BRk A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C64792wc c64792wc;
        C2H9 c2h9A0g;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C24357BeU c24357BeU = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0T(C61672qw.A00(c29xA0d, num2, 1.0f, 1), zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19000e)), num2, true, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), AbstractC165607oQ.A0q(num2, 1.0f, 1), num2, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V3);
        AbstractC22354AkF.A1W(c93934aXA0h, c2h4A0V3, 2132029037);
        AbstractC22357AkI.A1M(this.A03, c93934aXA0h, zA1b);
        C28261DSh.A01(c2h4A0V3, c93934aXA0h, this, 99);
        c2h4A0V2.A00(C2H5.A0n(c41681s63, c2h4A0V3, null, enumC49622Gn));
        C23933BRk c23933BRk = this.A02;
        UserKey userKey = c23933BRk.A01;
        if (userKey != null) {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme2 = this.A03;
            C53292Zf c53292Zf = AbstractC53282Ze.A0C;
            C24750yX.A0D(c53292Zf);
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            c64792wc = new C64792wc(fbUserSession, C61682qx.A00(C61692qy.A01(null, num, c28u, 1), C0RG.A0A, zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190061)), c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme2, userKey, null, zA1b ? 1 : 0);
        } else {
            c64792wc = null;
        }
        c2h4A0V2.A00(c64792wc);
        String str = c23933BRk.A02;
        if (str != null) {
            C2HE c2heA05 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
            c2heA05.A2q(AbstractC480029j.A09(c2h4A0V2, str, 2132029034));
            AbstractC22357AkI.A1O(c2heA05);
            c2heA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19000e);
            c2heA05.A1M(C01882._name_removed__res_0x7f19000e);
            c2heA05.A1L(C01882._name_removed__res_0x7f19000e);
            c2h9A0g = AbstractC22353AkE.A0g(this.A03, c2heA05);
        } else {
            c2h9A0g = null;
        }
        C2HE c2heA0e = AbstractC22353AkE.A0e(c2h9A0g, c41681s63, c2h4A0V2, zA1b ? 1 : 0);
        c2heA0e.A2p(this.A03);
        AbstractC22358AkJ.A1P(c2heA0e, AbstractC480029j.A08(c2h4A0V2, 2132029033));
        c2heA0e.A2S();
        c2heA0e.A1L(C01882._name_removed__res_0x7f19000e);
        c2heA0e.A1M(C01882._name_removed__res_0x7f19000e);
        c2heA0e.A1o(c28u);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
        Bitmap bitmap = c23933BRk.A00;
        if (bitmap != null || c23933BRk.A06) {
            FbUserSession fbUserSession2 = this.A00;
            boolean z = c23933BRk.A06;
            C24750yX.A0G(fbUserSession2, 1);
            c24357BeU = new C24357BeU();
            c24357BeU.A01 = fbUserSession2;
            c24357BeU.A02 = migColorScheme;
            c24357BeU.A00 = bitmap;
            c24357BeU.A03 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        AbstractC165627oS.A1I(c24357BeU, c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
