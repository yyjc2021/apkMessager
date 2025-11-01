package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;

/* renamed from: X.Bhl */
/* loaded from: classes6.dex */
public final class C24560Bhl extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public NotePromptResponse A02;
    public BS3 A03;
    public EB2 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, zA1b ? 1 : 0));
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA01 = C61692qy.A01(c29xA0d, C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2);
        Integer num2 = C0RG.A0C;
        Boolean boolValueOf = Boolean.valueOf(zA1b);
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(c29xA01, num2, boolValueOf, 2), C22663ApP.A01(this, 16), 2);
        EnumC49692Gu enumC49692Gu = EnumC49692Gu.A04;
        Integer num3 = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(c29xA0W, enumC49692Gu, num3, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s63);
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V2, 2132029241);
        AbstractC165617oR.A1D(c93934aXA05, EnumC45451zD.A04);
        c93934aXA05.A2T(this.A01);
        c93934aXA05.A2Q();
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(AbstractC165607oQ.A09(c41681s63).getString(2132029240));
        c141436jZ.A00(this.A01);
        AbstractC22353AkE.A1E(EnumC34131dQ.A2l, c45761zkA0O, c141436jZ);
        c141436jZ.A04 = new DS1(this, 4);
        c141436jZ.A09 = true;
        c93934aXA05.A2W(new C114015Wm(c141436jZ));
        c93934aXA05.A2Z(zA1b);
        c93934aXA05.A0a(44.0f);
        C28260DSg.A01(c93934aXA05, this, 68);
        c93934aXA05.A2a(zA1b);
        AbstractC22353AkE.A1H(c93934aXA05, c2h4A0V2, 2132029241);
        AbstractC22355AkG.A1L(c2h4A0V2, c93934aXA05);
        C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        FbUserSession fbUserSession = this.A00;
        NotePrompt notePrompt = this.A02.A02;
        c2h4A0V3.A00(new C25160BrR(fbUserSession, migColorScheme, notePrompt, AbstractC22356AkH.A1Y(fbUserSession, notePrompt.A06.A17)));
        C29X c29xA012 = C61692qy.A01(null, num2, boolValueOf, 2);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A01;
        BS3 bs3 = this.A03;
        c2h4A0V4.A00(new C25235Bsm(fbUserSession2, null, null, migColorScheme2, null, this.A02, bs3, this.A04, null, null, null, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b));
        User user = bs3.A07;
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC165637oT.A0O(null, num3, C27843D9i.A00(C41681s6.A00(c41681s65)), 1), AbstractC22353AkE.A00(), zA1b ? 1 : 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
        Name name = user.A0a;
        String strA00 = name.A00();
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        AbstractC165627oS.A1I(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, strA00, null, name.A00(), 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, true), c41681s65, c2h4A0V5, c2h4A0V4, c29xA0J);
        AbstractC22354AkF.A1J(c41681s64, c2h4A0V4, c2h4A0V3, c29xA012);
        AbstractC165627oS.A1I(C2H5.A0C(c41681s63, c2h4A0V3, c29xA002), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA0b);
    }
}
