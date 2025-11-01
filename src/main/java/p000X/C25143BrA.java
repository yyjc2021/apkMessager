package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.StaticLayout;
import android.text.TextWatcher;
import android.view.animation.LinearInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BrA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25143BrA extends C1H4 {
    public float A00;
    public InputFilter A01;
    public TextWatcher A02;
    public FbUserSession A03;
    public P1N A04;
    public C57162hE A05;
    public MigColorScheme A06;
    public MusicData A07;
    public NotePresentation A08;
    public EBA A09;
    public String A0A;
    public String A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    private final Integer A05() {
        NotePresentation notePresentation = this.A08;
        if (notePresentation != null) {
            return notePresentation.A00.A01;
        }
        P1N p1n = this.A04;
        if (p1n != null) {
            return (Integer) p1n.A05;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0526  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Throwable {
        NoteTypeEnum noteTypeEnum;
        boolean z;
        C1GB c1gbA00;
        int i;
        C123705s5 c123705s5;
        U9Q c2o6;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "bubble_scale_animation");
        c51932RwA00.A03(C2IU.A03);
        AbstractC22358AkJ.A14(new LinearInterpolator(), c479229a, c51932RwA00, 80);
        AbstractC272018e.A05(68418);
        P1N p1n = this.A04;
        C81653qe c81653qe = p1n != null ? (C81653qe) p1n.A03 : null;
        NotePresentation notePresentation = this.A08;
        NotePresentationDecoration notePresentationDecoration = notePresentation != null ? notePresentation.A02 : null;
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C28u c28u2 = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u2, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A03;
        UserKey userKey = ((User) C273418w.A0D(AbstractC22354AkF.A0N())).A0n;
        C53292Zf c53292Zf = (AbstractC480629q.A05(AbstractC480329m.A00(c2h4A0V)) && C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340576556684849L)) ? AbstractC53282Ze.A0A : AbstractC53282Ze.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s62);
        c53402ZqA0g.A2S(userKey);
        MigColorScheme migColorScheme = this.A06;
        c53402ZqA0g.A2R(migColorScheme);
        c53402ZqA0g.A2Q(c53292Zf);
        c53402ZqA0g.A1o(c28u2);
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
        float f = this.A00;
        Integer num2 = C0RG.A0Y;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, C61672qw.A00(null, num2, f, 2), EnumC51922Rv.LOCAL, "bubble_scale_animation");
        Integer num3 = C0RG.A0C;
        C29X c29xA012 = C61692qy.A01(c29xA0X, num3, false, 2);
        long jA05 = AbstractC22352AkD.A05(C27843D9i.A00(AbstractC480329m.A00(c2h4A0V)));
        Integer num4 = C0RG.A0j;
        C29X c29xA00 = C61682qx.A00(c29xA012, num4, 1, jA05);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MusicData musicData = this.A07;
        if (musicData != null) {
            String str = this.A0B;
            noteTypeEnum = (str == null || str.length() == 0) ? NoteTypeEnum.A05 : NoteTypeEnum.A04;
            z = true;
        } else {
            noteTypeEnum = NoteTypeEnum.A07;
            z = false;
        }
        Integer num5 = C0RG.A01;
        C29X c29xA013 = C61692qy.A01(null, num5, false, 2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        if (musicData != null) {
            boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession), 72340576552883729L);
            String strA0t = zA1X ? AbstractC22356AkH.A0t(c2h4A0V3, musicData.A0C, musicData.A0B, 2132028820) : null;
            C29X c29xA0R = AbstractC165637oT.A0R(null, num5, 2, zA1X);
            if (strA0t != null) {
                c29xA0R = AbstractC165637oT.A0U(c29xA0R, strA0t, 0);
            }
            C29X c29xA0W = AbstractC22360AkL.A0W(c29xA0R, C22663ApP.A01(this, 46), 2);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            String str2 = musicData.A0C;
            boolean z2 = musicData.A0E;
            int iA02 = AbstractC165617oR.A02(c2h4A0V4, AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190037));
            C29T c29t = C29T.A05;
            Integer numA05 = A05();
            c2h4A0V4.A00(new C127205z1(fbUserSession, c29t, migColorScheme, null, numA05, str2, null, iA02, AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190004), AbstractC165617oR.A04(), Double.doubleToRawLongBits(220.0d), AbstractC22356AkH.A05(), z2, true, false));
            String str3 = musicData.A0B;
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, 0);
            c2heA0p.A2q(str3);
            c2heA0p.A2W();
            if (numA05 != null) {
                int iIntValue = numA05.intValue();
                c2o6 = new C2O6(iIntValue, iIntValue);
            } else {
                c2o6 = C29V.A0B;
            }
            c2heA0p.A2n(c2o6);
            c2heA0p.A2p(migColorScheme);
            c2heA0p.A2S();
            c2heA0p.A0e(220.0f);
            c2heA0p.A15(0);
            c2heA0p.A2g(1);
            c2heA0p.A2v(true);
            AbstractC22361AkM.A1E(c41681s64, c2h4A0V4, c2h4A0V3, c29xA0W, c2heA0p);
        }
        if (this.A0H) {
            C27843D9i c27843D9i = C27843D9i.A00;
            String str4 = this.A0B;
            C41681s6 c41681s65 = c2h4A0V3.A00;
            Context context = c41681s65.A0C;
            NoteTypeEnum noteTypeEnum2 = noteTypeEnum;
            float fA02 = c27843D9i.A02(fbUserSession, noteTypeEnum2, str4, C18O.A08(context).density);
            String str5 = str4;
            if (str4 == null) {
                str5 = "";
            }
            boolean z3 = false;
            if (str5.length() == 0) {
                z3 = true;
                str5 = this.A0A;
            }
            float f2 = C18O.A08(context).density;
            C24750yX.A0G(str5, 1);
            C273418w c273418wA0D = AbstractC22354AkF.A0D();
            StaticLayout staticLayoutA01 = C27843D9i.A01(noteTypeEnum2, str5, f2);
            float f3 = 28.0f * f2;
            if (!z3) {
                C0M4 c0m4 = c273418wA0D.A00;
                if (((InterfaceC77103i2) c0m4.get()).Bbq(str5, 1) || AbstractC56632gB.A00(noteTypeEnum)) {
                    i = 0;
                } else {
                    boolean zBbp = ((InterfaceC77103i2) c0m4.get()).Bbp(str5);
                    i = 50;
                    if (zBbp) {
                        i = 60;
                    }
                }
                int lineWidth = ((int) staticLayoutA01.getLineWidth(0)) + i;
                boolean zA00 = AbstractC56632gB.A00(noteTypeEnum);
                int i2 = (int) (((zA00 ? 150.0f : 58.0f) * f2) - f3);
                int i3 = (int) (((zA00 ? 220.0f : 160.0f) * f2) - f3);
                if (lineWidth >= i2) {
                    i2 = lineWidth;
                    if (lineWidth > i3) {
                        i2 = i3;
                    }
                }
                String str6 = z3 ? this.A0A : "";
                if (str4 == null) {
                    str4 = "";
                }
                if (noteTypeEnum == NoteTypeEnum.A07 && ((NotesAnimatedEmoji) C272118f.A01(68417)).A03(str4)) {
                    long jA0H = AbstractC165627oS.A0H();
                    c123705s5 = new C123705s5(fbUserSession, C61692qy.A01(null, num, c28u2, 1), AbstractC22362AkN.A0X(null, AbstractC22354AkF.A0o(0, jA0H), 0, jA0H), null, null, str4, 24.0f, 0.002f, true);
                } else {
                    c123705s5 = null;
                }
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
                C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num2, C2GD.ABSOLUTE, 1), num, 0);
                C41681s6 c41681s66 = c2h4A0V5.A00;
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                C29X c29xA014 = C61692qy.A01(null, num, c28u2, 1);
                long jA07 = AbstractC165617oR.A07(i2);
                C29X c29xA002 = C61682qx.A00(c29xA014, num, 0, jA07);
                Integer numA052 = A05();
                int iA06 = numA052 != null ? AbstractC43351vP.A06(numA052.intValue(), MapboxConstants.ANIMATION_DURATION_SHORT) : migColorScheme.B5o();
                C29T c29t2 = C29T.A02;
                C41681s6 c41681s67 = c2h4A0V6.A00;
                C24750yX.A0G(migColorScheme, 1);
                Typeface typefaceA00 = AbstractC49822Hj.A00(c41681s67, c29t2, migColorScheme);
                long jA0A = AbstractC165637oT.A0A(fA02);
                int i4 = 0;
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s67, str6, 0, iA06);
                AbstractC165637oT.A1D(c2h4A0V6, c2imA0Y, 0, jA0A);
                AbstractC165647oU.A0r(typefaceA00, c2h4A0V6, c2imA0Y, jA04);
                c2imA0Y.A2Q();
                c2imA0Y.A2k(0);
                c2imA0Y.A2X();
                c2imA0Y.A2V();
                c2imA0Y.A37(false);
                c2imA0Y.A2m(0);
                c2imA0Y.A2l(Integer.MAX_VALUE);
                c2imA0Y.A33(null);
                AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V6, c2imA0Y, jA04), true, false);
                AbstractC165637oT.A14(null, c2h4A0V6, c29xA002, c2imA0Y);
                AbstractC22354AkF.A1J(c41681s66, c2h4A0V6, c2h4A0V5, c29xA0a);
                c2h4A0V5.A00(c123705s5);
                C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165637oT.A0Q(null, num, 0, 2), AbstractC165607oQ.A0t(C0RG.A08, "notes_creation_text_input", 2), num, c28u2, 1);
                if (c123705s5 != null) {
                    jA07 = Double.doubleToRawLongBits(3.0d);
                }
                C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA0N, num, 0, jA07), num, C29978E3t.A00(c2h4A0V5, this, 43));
                if (c123705s5 != null) {
                    c29xA0Y = AbstractC165637oT.A0O(c29xA0Y, num3, 24.0d, 0);
                }
                String str7 = str4 != null ? str4 : "";
                int iIntValue2 = numA052 != null ? numA052.intValue() : migColorScheme.B7S();
                C57162hE c57162hE = this.A05;
                if (!z3 && c123705s5 == null) {
                    i4 = 17;
                }
                Typeface typefaceA002 = AbstractC49822Hj.A00(c41681s66, c29t2, migColorScheme);
                List listA07 = C24750yX.A07(this.A01);
                Function1 function1 = this.A0E;
                Function1 function12 = this.A0F;
                TextWatcher textWatcher = this.A02;
                C169057vI c169057vIA05 = C169037vG.A05(c41681s66, 0);
                c169057vIA05.A2Z(listA07);
                c169057vIA05.A2Y(str7);
                c169057vIA05.A2X(str6);
                c169057vIA05.A2T(ColorStateList.valueOf(iIntValue2));
                c169057vIA05.A2S(ColorStateList.valueOf(0));
                int iA022 = AbstractC165617oR.A02(c2h4A0V5, jA0A);
                C169037vG c169037vG = c169057vIA05.A01;
                c169037vG.A09 = iA022;
                c169037vG.A0C = typefaceA002;
                c169037vG.A08 = 1;
                c169037vG.A01 = i4;
                c169037vG.A0h = true;
                c169037vG.A0i = true;
                c169037vG.A06 = 1;
                c169057vIA05.A2R(Integer.MAX_VALUE);
                c169037vG.A04 = 540673;
                c169037vG.A07 = 0;
                c169037vG.A02 = 33554432;
                c169037vG.A0D = null;
                c169057vIA05.A2V(textWatcher);
                c169057vIA05.A1m(c57162hE);
                AbstractC49322Fi.A00(c169057vIA05, c29xA0Y);
                c169057vIA05.A01.A0j = false;
                if (function12 != null) {
                    c169057vIA05.A2W(AbstractC165607oQ.A0b(function12));
                }
                if (function1 != null) {
                    c169057vIA05.A01.A0L = AbstractC165607oQ.A0b(function1);
                }
                C169037vG c169037vGA2O = c169057vIA05.A2O();
                C24750yX.A0C(c169037vGA2O);
                c2h4A0V5.A00(c169037vGA2O);
                c2h4A0V3.A00(C2H5.A0S(c41681s65, c2h4A0V5));
            }
        } else {
            String str8 = this.A0B;
            if (str8 == null) {
                str8 = "";
            }
            C27843D9i c27843D9i2 = C27843D9i.A00;
            C41681s6 c41681s68 = c2h4A0V3.A00;
            float fA022 = c27843D9i2.A02(fbUserSession, noteTypeEnum, str8, AbstractC22358AkJ.A0J(c41681s68).density);
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s68, ((C4G5) C272118f.A01(66288)).A03(AbstractC165637oT.A05(c2h4A0V3, fA022), str8), 0);
            c2imA0h.A2W();
            c2imA0h.A2i(fA022);
            Integer numA053 = A05();
            c2imA0h.A2o(numA053 != null ? numA053.intValue() : migColorScheme.B7S());
            c2imA0h.A1o(c28u2);
            c2h4A0V3.A00(c2imA0h.A2N());
        }
        C26T c26tA0H = C2H5.A0H(c41681s63, c2h4A0V3, c29xA013, null, null, null, null, null, z);
        C29X c29x = C81613qa.A0C;
        NoteBubbleStyle noteBubbleStyle = notePresentation != null ? notePresentation.A00 : null;
        C22449Alp c22449Alp = new C22449Alp(21, c2h4A0V2, this);
        boolean zA002 = AbstractC56632gB.A00(noteTypeEnum);
        c2h4A0V2.A00(new C81613qa(fbUserSession, p1n, AbstractC22362AkN.A0M(AbstractC165637oT.A0O(AbstractC165637oT.A0O(null, num2, zA002 ? 150.0f : 58.0f, 0), num4, zA002 ? 220.0f : 160.0f, 0), 56.0d, 0), migColorScheme, noteBubbleStyle, null, null, false, num, null, new C29701Dwu(c26tA0H, noteTypeEnum), c22449Alp));
        if (notePresentationDecoration == null || !notePresentationDecoration.A01()) {
            if (notePresentation == null && c81653qe != null) {
                c1gbA00 = C4TW.A00(c2h4A0V2, c81653qe);
            }
            if (this.A0I) {
                C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s63);
                c79063luA0f.A2S(EnumC34141dR.A14);
                AbstractC22353AkE.A1P(c79063luA0f, c2h4A0V2, 2132031590);
                AbstractC165607oQ.A1M(c79063luA0f);
                c79063luA0f.A2Q();
                c79063luA0f.A0p(22.0f);
                c79063luA0f.A0a(22.0f);
                c79063luA0f.A2Y(migColorScheme);
                c79063luA0f.A2V(EnumC41021qm.A0H);
                c79063luA0f.A2W(EnumC50162Iu.A0C);
                c79063luA0f.A0R();
                c79063luA0f.A1v(AnonymousClass277.END, -6.0f);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                c79063luA0f.A1v(anonymousClass277, -22.0f);
                AbstractC22356AkH.A1L(c79063luA0f, C22663ApP.A01(this, 47));
                c79063luA0f.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000e);
                AbstractC22353AkE.A1L(c2h4A0V2, c79063luA0f);
            }
            AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            return C2H5.A0H(c41681s6, c2h4A0V, c29xA01, null, null, c28u, enumC49622Gn, null, true);
        }
        c1gbA00 = new C24891Bn6(fbUserSession, notePresentationDecoration);
        c2h4A0V2.A00(c1gbA00);
        if (this.A0I) {
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0H(c41681s6, c2h4A0V, c29xA01, null, null, c28u, enumC49622Gn, null, true);
    }
}
