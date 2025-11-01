package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.consumption.reactions.ReactionsUtils;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24775BlE extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Note A02;
    public BS3 A03;
    public EB5 A04;
    public User A05;
    public String A06;
    public List A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0J;
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        FbUserSession fbUserSession = this.A00;
        boolean zA02 = C35791gc.A02(fbUserSession);
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(zA1Z);
        if (zA02) {
            Note note = this.A02;
            if (AbstractC56632gB.A00(note.A0C) && note.A09 != 0) {
                z = true;
            }
        }
        C81433qH c81433qH = (C81433qH) AbstractC29061Hl.A06(fbUserSession, 83211);
        AbstractC272018e.A05(83131);
        List list = this.A07;
        List listA00 = ReactionsUtils.A00(list);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C29679DwY.A00(this, c81433qH, 45));
        BS3 bs3 = this.A03;
        C29Y c29y = C29X.A02;
        C41681s6 c41681s6 = c479229a.A06;
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C123305rI(c41681s6, enumC51922Rv, "self_note_animation"));
        Integer num = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num, boolValueOf, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme = this.A01;
        Note note2 = this.A02;
        boolean zA0Q = C24750yX.A0Q(zA1Z ? 1 : 0, fbUserSession2, migColorScheme);
        int iA0A = AbstractC165627oS.A0A(note2, bs3, 2);
        c2h4A0V.A00(new C25235Bsm(fbUserSession2, null, null, migColorScheme, note2, null, bs3, null, null, null, function0A00, Integer.MAX_VALUE, zA0Q, z, zA0Q, zA1Z));
        C26T c26tA0Y = AbstractC165607oQ.A0Y(new C9NH(fbUserSession2, migColorScheme, AbstractC22358AkJ.A0y(this.A05), this.A06, note2.A04), c41681s6, c2h4A0V, c29xA01);
        C44301x5 c44301x5 = new C44301x5();
        AbstractC22360AkL.A1E(c26tA0Y, c41681s6, c44301x5, zA1Z ? 1 : 0);
        int i = c44301x5.A00;
        float f = AbstractC22358AkJ.A0J(c41681s6).heightPixels;
        boolean z2 = this.A08;
        float fA05 = z2 ? (((f / 2.0f) - (i / 2)) - AbstractC165637oT.A05(c479229a, 36.0d)) - AbstractC165637oT.A05(c479229a, 30.0d) : 0.0f;
        EnumC51922Rv enumC51922Rv2 = AbstractC51872Rq.A04;
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(enumC51922Rv2, "self_note_animation");
        AbstractC165607oQ.A1R(c51932RwA0L, 180);
        C2S1.A00(c479229a, c51932RwA0L);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv2, "self_note_fade_animation");
        AbstractC22352AkD.A1L(c51932RwA00);
        AbstractC165607oQ.A1R(c51932RwA00, 180);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        C2S1.A00(c479229a, c51932RwA00);
        C29X c29xA012 = C61692qy.A01(null, num, boolValueOf, 2);
        Integer num2 = C0RG.A01;
        C29X c29xA013 = C61692qy.A01(AbstractC22362AkN.A0b(AbstractC165637oT.A0R(AbstractC165637oT.A0P(c29xA012, num2, zA1Z ? 1 : 0), num2, 2, zA0Q), EnumC49692Gu.A04, C0RG.A0j, zA1Z ? 1 : 0), C0RG.A04, C22663ApP.A01(this, 26), 2);
        MigColorScheme migColorScheme2 = this.A01;
        int iBHB = migColorScheme2.BHB();
        Integer num3 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(c29xA013, num3, iBHB, 2), num3, C29978E3t.A00(c81433qH, this, 36));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        User user = this.A05;
        Note note3 = this.A02;
        Long l = note3.A0G;
        EB5 eb5 = this.A04;
        C24750yX.A0G(fbUserSession, zA0Q ? 1 : 0);
        C18O.A1O(user, iA0A, eb5);
        C24648BjB c24648BjB = new C24648BjB();
        c24648BjB.A00 = fbUserSession;
        c24648BjB.A01 = migColorScheme2;
        c24648BjB.A03 = user;
        c24648BjB.A04 = l;
        c24648BjB.A05 = z2;
        c24648BjB.A02 = eb5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24648BjB);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0N, zA0Q ? 1 : 0, AbstractC165617oR.A07((int) fA05));
        C41681s6 c41681s62 = c2h4A0V2.A00;
        c2h4A0V2.A00(C2H5.A0C(c41681s62, AbstractC22360AkL.A0O(c26tA0Y, c41681s62), c29xA00));
        if (z) {
            String strValueOf = String.valueOf(note3.A09);
            String str = note3.A0H;
            long j = note3.A08;
            C39141IhD c39141IhD = new C39141IhD(c81433qH, this);
            PlayerOrigin playerOrigin = PlayerOrigin.A0Q;
            C24750yX.A0G(str, iA0A);
            C24742Bkh c24742Bkh = new C24742Bkh();
            c24742Bkh.A02 = fbUserSession;
            c24742Bkh.A06 = strValueOf;
            c24742Bkh.A05 = str;
            c24742Bkh.A01 = j;
            c24742Bkh.A00 = LocationComponentOptions.STALE_STATE_DELAY_MS;
            c24742Bkh.A03 = playerOrigin;
            c24742Bkh.A07 = zA0Q;
            c24742Bkh.A04 = c39141IhD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24742Bkh);
        }
        if (z2) {
            AbstractC22362AkN.A1O(c41681s62, c2h4A0V2, C61672qw.A00(null, num2, 1.0f, zA0Q ? 1 : 0));
            C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC22362AkN.A0a(AbstractC165627oS.A0X(c41681s62, null, enumC51922Rv, "self_note_fade_animation"), AbstractC165607oQ.A0t(num, boolValueOf, 2), num3, zA1Z ? 1 : 0), 12.0d, zA1Z ? 1 : 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            if (!listA00.isEmpty() || C18N.A1X(AbstractC93734aB.A0o(fbUserSession, zA1Z ? 1 : 0), 72340576555374117L)) {
                C29685Dwe c29685DweA01 = C29685Dwe.A01(this, 37);
                C24750yX.A0G(list, iA0A);
                C24704Bk5 c24704Bk5 = new C24704Bk5();
                c24704Bk5.A01 = migColorScheme2;
                c24704Bk5.A00 = fbUserSession;
                c24704Bk5.A04 = list;
                c24704Bk5.A05 = listA00;
                c24704Bk5.A03 = bs3;
                c24704Bk5.A02 = note3;
                c24704Bk5.A06 = c29685DweA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c24704Bk5);
            }
            AbstractC22362AkN.A1O(c2h4A0V3.A00, c2h4A0V3, C61672qw.A00(null, num2, 1.0f, zA0Q ? 1 : 0));
            String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132031619);
            C29685Dwe c29685DweA012 = C29685Dwe.A01(this, 38);
            C24439Bfo c24439Bfo = new C24439Bfo();
            c24439Bfo.A02 = strA08;
            c24439Bfo.A03 = c29685DweA012;
            c24439Bfo.A00 = migColorScheme2;
            c24439Bfo.A01 = "self_note_fade_animation";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0J = AbstractC165617oR.A0J(c24439Bfo, c41681s62, c2h4A0V3, c29xA0I);
        } else {
            int iA05 = i + AbstractC165637oT.A05(c2h4A0V2, 36.0d);
            C22663ApP c22663ApPA01 = C22663ApP.A01(this, 27);
            C22663ApP c22663ApPA012 = C22663ApP.A01(this, 28);
            C24750yX.A0G(list, iA0A);
            C25072Bq1 c25072Bq1 = new C25072Bq1();
            c25072Bq1.A01 = fbUserSession;
            c25072Bq1.A02 = migColorScheme2;
            c25072Bq1.A05 = list;
            c25072Bq1.A00 = iA05;
            c25072Bq1.A04 = bs3;
            c25072Bq1.A03 = note3;
            c25072Bq1.A06 = c22663ApPA01;
            c25072Bq1.A07 = c22663ApPA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0J = c25072Bq1;
        }
        return AbstractC165607oQ.A0Y(c1gbA0J, c41681s6, c2h4A0V2, c29xA0Y);
    }
}
