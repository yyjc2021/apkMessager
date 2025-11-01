package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.p096ui.consumption.reactions.ReactionsUtils;
import com.facebook.user.model.User;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkj */
/* loaded from: classes6.dex */
public final class C24744Bkj extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public NotePromptResponse A02;
    public BS3 A03;
    public EB5 A04;
    public List A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0J;
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        AbstractC272018e.A05(83131);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        NotePromptResponse notePromptResponse = this.A02;
        User user = notePromptResponse.A03;
        Long lValueOf = Long.valueOf(notePromptResponse.A00 * 1000);
        boolean z = this.A07;
        EB5 eb5 = this.A04;
        C18Q.A0W(fbUserSession, migColorScheme, user);
        C24750yX.A0G(eb5, 6);
        C24648BjB c24648BjB = new C24648BjB();
        c24648BjB.A00 = fbUserSession;
        c24648BjB.A01 = migColorScheme;
        c24648BjB.A03 = user;
        c24648BjB.A04 = lValueOf;
        c24648BjB.A05 = z;
        c24648BjB.A02 = eb5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NotePrompt notePrompt = notePromptResponse.A02;
        boolean z2 = this.A06;
        C25160BrR c25160BrR = new C25160BrR(fbUserSession, migColorScheme, notePrompt, z2);
        BS3 bs3 = this.A03;
        C25235Bsm c25235Bsm = new C25235Bsm(fbUserSession, null, null, migColorScheme, null, notePromptResponse, bs3, null, null, null, null, Integer.MAX_VALUE, zA1Z, zA1Z, true, zA1Z);
        String strA08 = z2 ? AbstractC480029j.A08(c479229a, 2132029248) : AbstractC22353AkE.A0z(user);
        long j = notePrompt.A02 * 1000;
        C24750yX.A0F(strA08);
        C9NH c9nh = new C9NH(fbUserSession, migColorScheme, strA08, null, j);
        String strA082 = AbstractC480029j.A08(c479229a, 2132029245);
        C29685Dwe c29685DweA01 = C29685Dwe.A01(this, 35);
        C24750yX.A0G(migColorScheme, 3);
        C24439Bfo c24439Bfo = new C24439Bfo();
        c24439Bfo.A02 = strA082;
        c24439Bfo.A03 = c29685DweA01;
        c24439Bfo.A00 = migColorScheme;
        c24439Bfo.A01 = "self_consumption_fade_animation_key";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "self_consumption_fade_animation_key");
        AbstractC22352AkD.A1L(c51932RwA00);
        AbstractC165607oQ.A1R(c51932RwA00, 180);
        AbstractC22358AkJ.A1J(c51932RwA00);
        C2S1.A00(c479229a, c51932RwA00);
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(enumC51922Rv, "self_consumption_translation_animation");
        AbstractC165607oQ.A1R(c51932RwA0L, 180);
        C2S1.A00(c479229a, c51932RwA0L);
        C41681s6 c41681s6 = c479229a.A06;
        float f = AbstractC22358AkJ.A0J(c41681s6).heightPixels;
        C44301x5 c44301x5 = new C44301x5();
        AbstractC22360AkL.A1E(c25160BrR, c41681s6, c44301x5, zA1Z ? 1 : 0);
        int i = c44301x5.A00;
        C44301x5 c44301x52 = new C44301x5();
        AbstractC22360AkL.A1E(c25235Bsm, c41681s6, c44301x52, zA1Z ? 1 : 0);
        int i2 = c44301x52.A00;
        float fA05 = z ? (((((f / 2.0f) - (i2 / 2)) - AbstractC165637oT.A05(c479229a, 36.0d)) - AbstractC165637oT.A05(c479229a, 30.0d)) - i) - AbstractC165637oT.A05(c479229a, 40.0d) : 0.0f;
        int iA05 = AbstractC165637oT.A05(c479229a, 36.0d) + AbstractC165637oT.A05(c479229a, 30.0d) + i + i2;
        List list = this.A05;
        List listA00 = ReactionsUtils.A00(list);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        Boolean boolValueOf = Boolean.valueOf(zA1Z);
        C29X c29xA01 = C61692qy.A01(null, num, boolValueOf, 2);
        Integer num2 = C0RG.A01;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA01, num2, zA1Z ? 1 : 0);
        int iBHB = migColorScheme.BHB();
        Integer num3 = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0Q(c29xA0P, num3, iBHB, 2), C0RG.A04, C22663ApP.A01(this, 18), 2);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c24648BjB, c41681s6);
        C41681s6 c41681s62 = c2h4A0O.A00;
        EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.LOCAL;
        C29X c29xA00 = C61682qx.A00(AbstractC165627oS.A0X(c41681s62, null, enumC51922Rv2, "self_consumption_translation_animation"), C0RG.A0N, 1, AbstractC165617oR.A07((int) fA05));
        C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c25160BrR, c41681s62);
        c2h4A0O2.A00(c25235Bsm);
        AbstractC22359AkK.A1K(c9nh, c41681s62, c2h4A0O2, c2h4A0O, c29xA00);
        if (z) {
            AbstractC22362AkN.A1O(c41681s62, c2h4A0O, C61672qw.A00(null, num2, 1.0f, 1));
            C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC22362AkN.A0a(AbstractC165627oS.A0X(c41681s62, null, enumC51922Rv2, "self_consumption_fade_animation_key"), AbstractC165607oQ.A0t(num, boolValueOf, 2), num3, zA1Z ? 1 : 0), 12.0d, zA1Z ? 1 : 0);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            if (!listA00.isEmpty() || C18N.A1X(AbstractC93734aB.A0o(fbUserSession, zA1Z ? 1 : 0), 72340576555374117L)) {
                C29685Dwe c29685DweA012 = C29685Dwe.A01(this, 34);
                C24750yX.A0G(fbUserSession, 2);
                C18O.A1N(list, 3, bs3);
                C24704Bk5 c24704Bk5 = new C24704Bk5();
                c24704Bk5.A01 = migColorScheme;
                c24704Bk5.A00 = fbUserSession;
                c24704Bk5.A04 = list;
                c24704Bk5.A05 = listA00;
                c24704Bk5.A03 = bs3;
                c24704Bk5.A02 = null;
                c24704Bk5.A06 = c29685DweA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(c24704Bk5);
            }
            AbstractC22362AkN.A1O(c2h4A0V.A00, c2h4A0V, C61672qw.A00(null, num2, 1.0f, 1));
            c1gbA0J = AbstractC165617oR.A0J(c24439Bfo, c41681s62, c2h4A0V, c29xA0I);
        } else {
            C22663ApP c22663ApPA01 = C22663ApP.A01(this, 19);
            C22663ApP c22663ApPA012 = C22663ApP.A01(this, 20);
            C24750yX.A0G(fbUserSession, 1);
            C18O.A1N(list, 3, bs3);
            C25072Bq1 c25072Bq1 = new C25072Bq1();
            c25072Bq1.A01 = fbUserSession;
            c25072Bq1.A02 = migColorScheme;
            c25072Bq1.A05 = list;
            c25072Bq1.A00 = iA05;
            c25072Bq1.A04 = bs3;
            c25072Bq1.A03 = null;
            c25072Bq1.A06 = c22663ApPA01;
            c25072Bq1.A07 = c22663ApPA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0J = c25072Bq1;
        }
        return AbstractC165607oQ.A0Y(c1gbA0J, c41681s6, c2h4A0O, c29xA012);
    }
}
