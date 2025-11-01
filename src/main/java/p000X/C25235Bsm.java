package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.presentation.models.NoteUserProfileStyle;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25235Bsm extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final Note A03;
    public final NotePromptResponse A04;
    public final BS3 A05;
    public final boolean A06;
    public final boolean A07;
    public final int A08;
    public final EnumC34131dQ A09;
    public final EB2 A0A;
    public final Integer A0B;
    public final Function0 A0C;
    public final Function0 A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C25235Bsm(FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, C29X c29x, MigColorScheme migColorScheme, Note note, NotePromptResponse notePromptResponse, BS3 bs3, EB2 eb2, Integer num, Function0 function0, Function0 function02, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, bs3);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A03 = note;
        this.A05 = bs3;
        this.A0A = eb2;
        this.A0E = z;
        this.A0D = function0;
        this.A0C = function02;
        this.A06 = z2;
        this.A0B = num;
        this.A04 = notePromptResponse;
        this.A0F = z3;
        this.A07 = z4;
        this.A09 = enumC34131dQ;
        this.A08 = i;
        this.A01 = c29x;
    }

    private final AbstractC63432tz A05(InterfaceC881248q interfaceC881248q, Note note, boolean z) {
        U9Q c2o6;
        String str;
        float fA05;
        String str2;
        NotePresentation notePresentation;
        AbstractC272018e.A05(68418);
        boolean zA08 = A08(note);
        String str3 = note.A0L;
        boolean z2 = note.A0S;
        FbUserSession fbUserSession = this.A00;
        boolean z3 = this.A06;
        MigColorScheme migColorScheme = this.A02;
        int iA02 = AbstractC22356AkH.A02(interfaceC881248q, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f190037));
        C29T c29t = z ? C29T.A05 : C29T.A03;
        Note note2 = this.A03;
        Integer num = null;
        if (note2 == null || (notePresentation = note2.A0D) == null) {
            P1N p1n = this.A05.A04;
            if (p1n != null) {
                num = (Integer) p1n.A05;
            }
        } else {
            NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
            if (noteBubbleStyle != null) {
                num = noteBubbleStyle.A01;
            }
        }
        C127205z1 c127205z1 = new C127205z1(fbUserSession, c29t, migColorScheme, null, num, str3, null, iA02, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f190004), z ? AbstractC165617oR.A04() : AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f190008), Double.doubleToRawLongBits(220.0d), AbstractC22356AkH.A05(), z2, z3, zA08);
        C2HE c2heA0f = AbstractC22353AkE.A0f(interfaceC881248q.AgU(), note.A0J, 0);
        c2heA0f.A2o(z ? C29T.A04 : C29T.A02);
        if (num != null) {
            int iIntValue = num.intValue();
            c2o6 = new C2O6(iIntValue, iIntValue);
        } else {
            c2o6 = C29V.A0B;
        }
        c2heA0f.A2n(c2o6);
        c2heA0f.A2p(migColorScheme);
        c2heA0f.A2l(zA08 ? C29W.A08 : C29W.A02);
        c2heA0f.A15(0);
        c2heA0f.A2g(1);
        c2heA0f.A2v(true);
        C2H9 c2h9A2N = c2heA0f.A2N();
        if (!zA08) {
            C28u c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            C29X c29xA0P = AbstractC22361AkM.A0P(null, new C22667ApT(47, interfaceC881248q, this, note));
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            if (note.A0C == NoteTypeEnum.A04 && (str = note.A0M) != null && str.length() != 0) {
                C2IM c2imA06 = A06(c2h4A0V, note, str);
                c2imA06.A0s(2.0f);
                c2imA06.A1o(c28u);
                c2h4A0V.A00(c2imA06.A2N());
            }
            c2h4A0V.A00(c127205z1);
            return AbstractC165607oQ.A0a(c2h9A2N, c41681s6AgU, c2h4A0V, c29xA0P);
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0P2 = AbstractC22361AkM.A0P(null, new C22667ApT(46, interfaceC881248q, this, note));
        C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
        long jA05 = AbstractC165617oR.A05();
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA05);
        C41681s6 c41681s6 = c2h4A0V2.A00;
        AbstractC22362AkN.A1O(c41681s6, c2h4A0V2, c29xA00);
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(null, num3, 0.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA0O = AbstractC22362AkN.A0O(AbstractC165637oT.A0O(C61672qw.A00(c29xA002, num4, 0.0f, 1), num2, 60.0d, 0), 8.0d, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        C24151BbA c24151BbA = new C24151BbA();
        c24151BbA.A00 = note;
        c24151BbA.A01 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24151BbA, c41681s6, c2h4A0V3, c2h4A0V2, c29xA0O);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num3, num4, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        Integer num5 = C0RG.A0Y;
        C29X c29xA003 = C61682qx.A00(c29xA0Q, num5, 0, jA04);
        if (A08(note) && note.A0C == NoteTypeEnum.A04 && A07(c2h4A0V2, note)) {
            Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
            DisplayMetrics displayMetrics = resourcesA0E.getDisplayMetrics();
            fA05 = AbstractC165637oT.A05(c2h4A0V2, (int) ((displayMetrics.widthPixels / displayMetrics.density) * 0.75f)) / resourcesA0E.getDisplayMetrics().density;
        } else {
            fA05 = 220.0f;
        }
        C29X c29xA0I = AbstractC165637oT.A0I(c29xA003, (((fA05 - 10.0f) - 60.0f) - 8.0f) - 10.0f, 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA004 = C61682qx.A00(C61672qw.A00(null, num4, 1.0f, 1), num5, 0, jA04);
        C41681s6 c41681s62 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        if (note.A0C == NoteTypeEnum.A04 && (str2 = note.A0M) != null && str2.length() != 0) {
            C2IM c2imA062 = A06(c2h4A0V5, note, str2);
            c2imA062.A0s(2.0f);
            c2imA062.A2w(Layout.Alignment.ALIGN_NORMAL);
            c2imA062.A0F();
            c2h4A0V5.A00(c2imA062.A2N());
        }
        c2h4A0V5.A00(c127205z1);
        C26T c26tA0Y = AbstractC165607oQ.A0Y(c2h9A2N, c41681s62, c2h4A0V5, c29xA004);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
        c22826AsKA05.A2R(c26tA0Y);
        C22827AsL c22827AsL = c22826AsKA05.A01;
        c22827AsL.A09 = true;
        c22826AsKA05.A2P(12.0f);
        c22827AsL.A03 = C28031DJc.A00;
        AbstractC165627oS.A1I(c22826AsKA05.A2N(), c41681s6, c2h4A0V4, c2h4A0V2, c29xA0I);
        AbstractC22362AkN.A1O(c41681s6, c2h4A0V2, C61682qx.A00(null, num2, 0, jA05));
        return C2H5.A0Z(c41681s6AgU2, c2h4A0V2, c29xA0P2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C2IM A06(InterfaceC881248q interfaceC881248q, Note note, String str) {
        Integer num;
        int iB7S;
        NotePresentation notePresentation;
        C27843D9i c27843D9i = C27843D9i.A00;
        FbUserSession fbUserSession = this.A00;
        NoteTypeEnum noteTypeEnum = note != null ? note.A0C : null;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        float fA02 = c27843D9i.A02(fbUserSession, noteTypeEnum, str, AbstractC22358AkJ.A0J(c41681s6AgU).density);
        CharSequence charSequenceA03 = ((C4G5) C272118f.A01(66288)).A03(AbstractC22360AkL.A05(interfaceC881248q, fA02), str);
        if (note != null && this.A0E) {
            charSequenceA03 = ((C81603qZ) C272118f.A01(100429)).A04(fbUserSession, charSequenceA03, note.A0N, this.A0C, true);
        }
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6AgU, charSequenceA03, 0);
        c2imA0h.A2W();
        c2imA0h.A2i(fA02);
        Note note2 = this.A03;
        if (note2 == null || (notePresentation = note2.A0D) == null) {
            P1N p1n = this.A05.A04;
            if (p1n != null) {
                num = (Integer) p1n.A05;
                if (num == null) {
                    iB7S = num.intValue();
                }
            }
            iB7S = this.A02.B7S();
        } else {
            NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
            if (noteBubbleStyle != null) {
                num = noteBubbleStyle.A01;
                if (num == null) {
                }
            }
            iB7S = this.A02.B7S();
        }
        c2imA0h.A2o(iB7S);
        c2imA0h.A2l(this.A08);
        c2imA0h.A0G();
        return c2imA0h;
    }

    public static final boolean A07(InterfaceC881248q interfaceC881248q, Note note) {
        String str;
        return note.A0C == NoteTypeEnum.A04 && (str = note.A0M) != null && str.length() != 0 && C27843D9i.A01(NoteTypeEnum.A07, str, AbstractC22358AkJ.A0J(interfaceC881248q.AgU()).density).getLineCount() > 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A08(Note note) {
        if (AbstractC56632gB.A00(note != null ? note.A0C : null) && note != null) {
            int iA08 = AbstractC22359AkK.A1W(note) ? C18N.A08(AbstractC93734aB.A0o(this.A00, 0), 72624869024663264L) : 0;
            String str = note.A0K;
            if (str != null) {
                boolean z = str.length() == 0;
                if (iA08 == 1 && !z) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        NoteUserProfileStyle noteUserProfileStyle;
        NoteTypeEnum noteTypeEnum;
        C29X c29xA0O;
        C41681s6 c41681s6;
        C2H4 c2h4A0V;
        NotePromptResponse notePromptResponse;
        C1GB c1gbA00;
        C1GB c1gbA002;
        NotePresentation notePresentation;
        String str;
        boolean z;
        AbstractC63432tz abstractC63432tzA03;
        String str2;
        float f;
        C03R c03rA17;
        C29X c29xA00;
        String strA01;
        NotePresentation notePresentation2;
        NoteTypeEnum noteTypeEnum2;
        NotePresentation notePresentation3;
        C24750yX.A0G(c479229a, 0);
        BS3 bs3 = this.A05;
        User user = bs3.A07;
        AbstractC272018e.A05(68418);
        Note note = this.A03;
        GIFMetadata gIFMetadata = note != null ? note.A0A : null;
        P1N p1n = bs3.A04;
        C81653qe c81653qe = p1n != null ? (C81653qe) p1n.A03 : null;
        Function0 function0 = this.A0D;
        String strA09 = function0 != null ? AbstractC480029j.A09(c479229a, AbstractC22358AkJ.A0y(user), 2132029291) : "";
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C28u c28u2 = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u2, 1);
        long jA05 = AbstractC22352AkD.A05(C27843D9i.A00(AbstractC480329m.A00(c479229a)));
        Integer num2 = C0RG.A0j;
        C29X c29xA002 = C61682qx.A00(c29xA01, num2, 1, jA05);
        Integer num3 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, 0.8f, 1);
        C41681s6 c41681s62 = c479229a.A06;
        NoteTypeEnum noteTypeEnum3 = null;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (note != null) {
            noteTypeEnum3 = note.A0C;
        }
        if (noteTypeEnum3 != NoteTypeEnum.A02 || gIFMetadata == null) {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A02;
            UserKey userKey = user.A0n;
            C24750yX.A0C(userKey);
            C53292Zf c53292Zf = this.A07 ? AbstractC53282Ze.A0B : AbstractC53282Ze.A00;
            C24750yX.A0E(c53292Zf);
            if (note == null || (notePresentation3 = note.A0D) == null) {
                noteUserProfileStyle = null;
                if (note == null) {
                    noteTypeEnum = null;
                }
                boolean z2 = this.A0F;
                EnumC34131dQ enumC34131dQ = this.A09;
                int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
                C24818Blv c24818Blv = new C24818Blv();
                c24818Blv.A00 = fbUserSession;
                c24818Blv.A03 = migColorScheme;
                c24818Blv.A07 = userKey;
                c24818Blv.A02 = c53292Zf;
                c24818Blv.A05 = bs3;
                c24818Blv.A08 = strA09;
                c24818Blv.A09 = function0;
                c24818Blv.A06 = noteUserProfileStyle;
                c24818Blv.A04 = noteTypeEnum;
                c24818Blv.A0A = z2;
                c24818Blv.A01 = enumC34131dQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c24818Blv);
                c29xA0O = AbstractC165637oT.A0O(null, num2, C27843D9i.A00(AbstractC480329m.A00(c2h4A0V2)), 1);
                c41681s6 = c2h4A0V2.A00;
                c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                if ((note != null || note.A0M == null) && ((notePromptResponse = this.A04) == null || notePromptResponse.A04 == null)) {
                    c1gbA00 = C2H5.A00(c2h4A0V.A00);
                } else {
                    Object systemService = AbstractC480329m.A00(c2h4A0V).getSystemService("clipboard");
                    C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                    NotePromptResponse notePromptResponse2 = this.A04;
                    if ((notePromptResponse2 == null || (str = notePromptResponse2.A04) == null) && (note == null || (str = note.A0M) == null)) {
                        str = "";
                    }
                    C29X c29xA0Z = AbstractC22362AkN.A0Z(C61682qx.A00(C61692qy.A01(null, C0RG.A03, new HK9(systemService, this, c2h4A0V, str, 15), iA04), C0RG.A15, 0, Double.doubleToRawLongBits(76.0d)), AbstractC22353AkE.A0n(0, AbstractC165627oS.A0C()), 0, AbstractC165617oR.A05());
                    AbstractC272018e.A05(68418);
                    if (A08(note)) {
                        z = true;
                        if (!AbstractC56632gB.A00(note != null ? note.A0C : null)) {
                        }
                        if (note != null) {
                            if (notePromptResponse2 != null) {
                                C41681s6 c41681s63 = c2h4A0V.A00;
                                abstractC63432tzA03 = C2H5.A03(c41681s63, AbstractC165627oS.A0V(c41681s63));
                                C41681s6 c41681s64 = c2h4A0V.A00;
                                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                                if (z) {
                                }
                                C26T c26tA0C = C2H5.A0C(c41681s64, c2h4A0V3, c29xA0Z);
                                AbstractC272018e.A05(68418);
                                boolean zA05 = C35791gc.A05(fbUserSession, C18O.A1W(note != null ? note.A0C : null, NoteTypeEnum.A03));
                                if (AbstractC56632gB.A00(note != null ? note.A0C : null)) {
                                }
                            }
                        }
                    } else {
                        z = false;
                        if (note != null || (noteTypeEnum2 = note.A0C) == null) {
                            if (notePromptResponse2 != null || (str2 = notePromptResponse2.A04) == null) {
                                C41681s6 c41681s632 = c2h4A0V.A00;
                                abstractC63432tzA03 = C2H5.A03(c41681s632, AbstractC165627oS.A0V(c41681s632));
                            } else {
                                C29X c29xA004 = AbstractC22362AkN.A0b(null, EnumC49692Gu.A05, num2, 0).A00(this.A01);
                                C41681s6 c41681s65 = c2h4A0V.A00;
                                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
                                abstractC63432tzA03 = AbstractC165607oQ.A0Y(A06(c2h4A0V4, null, str2).A2N(), c41681s65, c2h4A0V4, c29xA004);
                            }
                            C41681s6 c41681s642 = c2h4A0V.A00;
                            C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s642);
                            if (z) {
                                c2h4A0V32.A00(abstractC63432tzA03);
                            } else {
                                C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V32.A00);
                                c22826AsKA05.A2R(abstractC63432tzA03);
                                C22827AsL c22827AsL = c22826AsKA05.A01;
                                c22827AsL.A09 = true;
                                c22826AsKA05.A2P(12.0f);
                                c22827AsL.A03 = C28032DJd.A00;
                                c2h4A0V32.A00(c22826AsKA05.A2N());
                            }
                            C26T c26tA0C2 = C2H5.A0C(c41681s642, c2h4A0V32, c29xA0Z);
                            AbstractC272018e.A05(68418);
                            boolean zA052 = C35791gc.A05(fbUserSession, C18O.A1W(note != null ? note.A0C : null, NoteTypeEnum.A03));
                            if (AbstractC56632gB.A00(note != null ? note.A0C : null) && A08(note)) {
                                if ((note != null ? note.A0C : null) == NoteTypeEnum.A04 && A07(c2h4A0V, note)) {
                                    Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s642);
                                    DisplayMetrics displayMetrics = resourcesA0E.getDisplayMetrics();
                                    Float fValueOf = Float.valueOf(AbstractC165637oT.A05(c2h4A0V, (int) ((displayMetrics.widthPixels / displayMetrics.density) * 0.75f)) / resourcesA0E.getDisplayMetrics().density);
                                    c03rA17 = new C03R(fValueOf, fValueOf);
                                }
                                float fA00 = C18N.A00(c03rA17.first);
                                float fA002 = C18N.A00(c03rA17.second);
                                C29X c29x = C81613qa.A0C;
                                if (note == null) {
                                    if (notePromptResponse2 != null) {
                                    }
                                    C22449Alp c22449Alp = new C22449Alp(19, c2h4A0V, this);
                                    c29xA00 = C61672qw.A00(AbstractC165637oT.A0O(C61682qx.A00(null, C0RG.A0Y, 0, AbstractC22352AkD.A04(fA00)), num2, fA002, 0), num3, 0.2f, 1);
                                    if (note != null) {
                                        c29xA00 = AbstractC165607oQ.A0d(c29xA00, AbstractC165607oQ.A0t(C0RG.A0N, strA01, 0));
                                    }
                                    c1gbA00 = new C81613qa(fbUserSession, p1n, AbstractC22362AkN.A0b(c29xA00, EnumC49692Gu.A06, num2, 0), migColorScheme, noteBubbleStyle, c28u2, enumC49622Gn, false, num, null, new C22400Al0(22, this, c26tA0C2, zA052), c22449Alp);
                                }
                            } else {
                                float f2 = 58.0f;
                                if (AbstractC56632gB.A00(note != null ? note.A0C : null)) {
                                    f = 160.0f;
                                } else {
                                    f2 = 150.0f;
                                    f = 220.0f;
                                }
                                c03rA17 = C18N.A17(Float.valueOf(f2), Float.valueOf(f));
                                float fA003 = C18N.A00(c03rA17.first);
                                float fA0022 = C18N.A00(c03rA17.second);
                                C29X c29x2 = C81613qa.A0C;
                                NoteBubbleStyle noteBubbleStyle = (note == null || (notePresentation2 = note.A0D) == null) ? null : notePresentation2.A00;
                                if (notePromptResponse2 != null) {
                                    num = num3;
                                }
                                C22449Alp c22449Alp2 = new C22449Alp(19, c2h4A0V, this);
                                c29xA00 = C61672qw.A00(AbstractC165637oT.A0O(C61682qx.A00(null, C0RG.A0Y, 0, AbstractC22352AkD.A04(fA003)), num2, fA0022, 0), num3, 0.2f, 1);
                                if (note != null && (strA01 = note.A01(AbstractC22358AkJ.A0E(c41681s642))) != null) {
                                    c29xA00 = AbstractC165607oQ.A0d(c29xA00, AbstractC165607oQ.A0t(C0RG.A0N, strA01, 0));
                                }
                                c1gbA00 = new C81613qa(fbUserSession, p1n, AbstractC22362AkN.A0b(c29xA00, EnumC49692Gu.A06, num2, 0), migColorScheme, noteBubbleStyle, c28u2, enumC49622Gn, false, num, null, new C22400Al0(22, this, c26tA0C2, zA052), c22449Alp2);
                            }
                        } else {
                            int iOrdinal = noteTypeEnum2.ordinal();
                            if (iOrdinal == 5 || iOrdinal == 0) {
                                NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) C272118f.A01(68417);
                                C41681s6 c41681s66 = c2h4A0V.A00;
                                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
                                String str3 = note.A0M;
                                abstractC63432tzA03 = AbstractC165617oR.A0H(notesAnimatedEmoji.A03(str3) ? new C123705s5(fbUserSession, AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(C0RG.A0I, 0, AbstractC165627oS.A0H()), num, c28u2, 1), null, null, null, str3, 26.0f, 0.002f, true) : A06(c2h4A0V5, note, str3).A2N(), c41681s66, c2h4A0V5);
                            } else if (iOrdinal == iA04) {
                                abstractC63432tzA03 = A05(c2h4A0V, note, false);
                            } else if (iOrdinal == 1) {
                                abstractC63432tzA03 = A05(c2h4A0V, note, true);
                            }
                            C41681s6 c41681s6422 = c2h4A0V.A00;
                            C2H4 c2h4A0V322 = AbstractC165627oS.A0V(c41681s6422);
                            if (z) {
                            }
                            C26T c26tA0C22 = C2H5.A0C(c41681s6422, c2h4A0V322, c29xA0Z);
                            AbstractC272018e.A05(68418);
                            boolean zA0522 = C35791gc.A05(fbUserSession, C18O.A1W(note != null ? note.A0C : null, NoteTypeEnum.A03));
                            if (AbstractC56632gB.A00(note != null ? note.A0C : null)) {
                                float f22 = 58.0f;
                                if (AbstractC56632gB.A00(note != null ? note.A0C : null)) {
                                }
                                c03rA17 = C18N.A17(Float.valueOf(f22), Float.valueOf(f));
                                float fA0032 = C18N.A00(c03rA17.first);
                                float fA00222 = C18N.A00(c03rA17.second);
                                C29X c29x22 = C81613qa.A0C;
                                if (note == null) {
                                }
                            }
                        }
                    }
                }
                c2h4A0V.A00(c1gbA00);
                if (note == null || (notePresentation = note.A0D) == null) {
                    if (c81653qe != null) {
                        c1gbA002 = C4TW.A00(c2h4A0V, c81653qe);
                        c2h4A0V.A00(c1gbA002);
                    }
                    AbstractC22354AkF.A1J(c41681s6, c2h4A0V, c2h4A0V2, c29xA0O);
                } else {
                    NotePresentationDecoration notePresentationDecoration = notePresentation.A02;
                    if (notePresentationDecoration != null && notePresentationDecoration.A01()) {
                        c1gbA002 = new C24891Bn6(fbUserSession, notePresentationDecoration);
                        c2h4A0V.A00(c1gbA002);
                    }
                    AbstractC22354AkF.A1J(c41681s6, c2h4A0V, c2h4A0V2, c29xA0O);
                }
            } else {
                noteUserProfileStyle = notePresentation3.A03;
            }
            noteTypeEnum = note.A0C;
            boolean z22 = this.A0F;
            EnumC34131dQ enumC34131dQ2 = this.A09;
            int iA042 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
            C24818Blv c24818Blv2 = new C24818Blv();
            c24818Blv2.A00 = fbUserSession;
            c24818Blv2.A03 = migColorScheme;
            c24818Blv2.A07 = userKey;
            c24818Blv2.A02 = c53292Zf;
            c24818Blv2.A05 = bs3;
            c24818Blv2.A08 = strA09;
            c24818Blv2.A09 = function0;
            c24818Blv2.A06 = noteUserProfileStyle;
            c24818Blv2.A04 = noteTypeEnum;
            c24818Blv2.A0A = z22;
            c24818Blv2.A01 = enumC34131dQ2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24818Blv2);
            c29xA0O = AbstractC165637oT.A0O(null, num2, C27843D9i.A00(AbstractC480329m.A00(c2h4A0V2)), 1);
            c41681s6 = c2h4A0V2.A00;
            c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            if (note != null) {
                c1gbA00 = C2H5.A00(c2h4A0V.A00);
                c2h4A0V.A00(c1gbA00);
                if (note == null) {
                    if (c81653qe != null) {
                    }
                    AbstractC22354AkF.A1J(c41681s6, c2h4A0V, c2h4A0V2, c29xA0O);
                }
            } else {
                c1gbA00 = C2H5.A00(c2h4A0V.A00);
                c2h4A0V.A00(c1gbA00);
                if (note == null) {
                }
            }
        } else {
            FbUserSession fbUserSession2 = this.A00;
            MigColorScheme migColorScheme2 = this.A02;
            EB2 eb2 = this.A0A;
            String strA012 = note.A01(AbstractC22358AkJ.A0E(c2h4A0V2.A00));
            Integer num4 = this.A0B;
            AbstractC93764aE.A0j(1, fbUserSession2, migColorScheme2, user);
            C25075Bq4 c25075Bq4 = new C25075Bq4();
            c25075Bq4.A00 = fbUserSession2;
            c25075Bq4.A01 = migColorScheme2;
            c25075Bq4.A05 = user;
            c25075Bq4.A02 = gIFMetadata;
            c25075Bq4.A04 = null;
            c25075Bq4.A03 = eb2;
            c25075Bq4.A07 = strA012;
            c25075Bq4.A06 = num4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c25075Bq4);
        }
        return C2H5.A0H(c41681s62, c2h4A0V2, c29xA003, null, null, c28u, enumC49622Gn, null, true);
    }
}
