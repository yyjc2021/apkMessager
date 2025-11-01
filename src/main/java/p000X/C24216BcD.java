package p000X;

import android.text.SpannableString;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24216BcD extends C1H4 {
    public FbUserSession A00;
    public C26849CkZ A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0I = AbstractC22361AkM.A0I(C61692qy.A01(AbstractC165637oT.A0V(num, c28u, 1), num, AbstractC22357AkI.A0M(this.A02), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2S(2132022217);
        MigColorScheme migColorScheme = this.A02;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(zA1b);
        C28261DSh.A02(migColorScheme, c93934aXA05, this, MinidumpReader.MODULE_FULL_SIZE);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        DBB dbbA00 = AbstractC22358AkJ.A0k().A00(c41681s62, this.A02);
        dbbA00.A0D(2132022175);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022197);
        C29671DwQ c29671DwQA00 = C29671DwQ.A00(this, 2);
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        c27858DAoA00.A09(strA08);
        C27858DAo.A04(c27858DAoA00, c29671DwQA00, 62);
        c27858DAoA00.A04 = CJ8.DESTRUCTIVE;
        C27858DAo.A01(dbbA00, c27858DAoA00);
        SpannableString spannableStringA00 = D0T.A00(C41681s6.A00(c41681s62), new C22580Anz(this, C29671DwQ.A00(this, 3), 12), c2h4A0V, 2132029120, 2132022174);
        int i = D9Y.A00;
        int iA03 = AbstractC22355AkG.A03(spannableStringA00, zA1b ? 1 : 0);
        MigColorScheme migColorScheme2 = this.A02;
        C24750yX.A0G(migColorScheme2, zA1b ? 1 : 0);
        DBB.A07(dbbA00, migColorScheme2, spannableStringA00, iA03, i);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0I, dbbA00);
    }
}
