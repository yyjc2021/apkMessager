package p000X;

import android.content.Context;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextWatcher;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25228Bsf extends C1H4 {
    public static final C45441zC A0M = new C45441zC(Float.valueOf(1.0f));
    public float A00;
    public int A01;
    public InputFilter A02;
    public TextWatcher A03;
    public LifecycleCoroutineScope A04;
    public EnumC81693qi A05;
    public EnumC131656Hr A06;
    public FbUserSession A07;
    public C57162hE A08;
    public MigColorScheme A09;
    public GIFMetadata A0A;
    public C81443qI A0B;
    public BSc A0C;
    public LyricsEntry A0D;
    public MusicData A0E;
    public EBA A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    private final boolean A05(InterfaceC881248q interfaceC881248q) {
        C271918d c271918dA00 = C271918d.A00(68418);
        if (AbstractC480629q.A05(AbstractC480329m.A00(interfaceC881248q))) {
            return false;
        }
        c271918dA00.get();
        return C18N.A08(C1CO.A05(this.A07), 72622051528213430L) == 1;
    }

    private final boolean A06(C2JG c2jg, List list) {
        if (this.A0C.A08) {
            return AbstractC165607oQ.A1b(list);
        }
        if (this.A0A != null) {
            return true;
        }
        boolean z = AbstractC26561Cfk.A00(AbstractC22352AkD.A0q(c2jg)) <= this.A01;
        return this.A0E != null ? z : z && AbstractC93744aC.A0r(AbstractC22352AkD.A0q(c2jg)).length() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x042b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        int iA01;
        boolean z3;
        BT2 bt2;
        String str;
        String str2;
        C25143BrA c25143BrA;
        C24152BbB c24152BbB;
        List list;
        C26T c26tA0S;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22464Am4(this, 2));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29549DuS.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29550DuT.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29546DuP.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C29547DuQ.A00);
        C2JG c2jgA006 = C2JB.A00(c479229a, C29548DuR.A00);
        C2JG c2jgA007 = C2JB.A00(c479229a, C29551DuU.A00);
        int iA00 = AbstractC22359AkK.A00(c479229a, new C22464Am4(c2jgA00, 4), new Object[]{c2jgA00.A00()});
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C26086CRe c26086CRe = new C26086CRe();
        c26086CRe.A00 = contextA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29679DwY c29679DwYA00 = C29679DwY.A00(c2jgA006, c26086CRe, 48);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        if (Build.VERSION.SDK_INT <= 34) {
            c03gA0x.element = new ViewTreeObserverOnGlobalLayoutListenerC27930DFd(c29679DwYA00, 2);
        }
        C22663ApP c22663ApPA01 = C22663ApP.A01(c03gA0x, 42);
        BSc bSc = this.A0C;
        boolean z4 = bSc.A08;
        C2JI.A00(c479229a, new C22552AnX(11, c2jgA005, c479229a, c29679DwYA00, this, c22663ApPA01, c03gA0x), AbstractC93744aC.A1a(z4));
        if (this.A0E == null && this.A0A == null && !this.A0K) {
            z = true;
            if (this.A0C.A08) {
            }
        } else {
            z = false;
        }
        boolean z5 = this.A0D == null;
        FbUserSession fbUserSession = this.A07;
        boolean z6 = this.A0K;
        String strA08 = AbstractC480029j.A08(c479229a, z6 ? 2132029222 : 2132029298);
        MigColorScheme migColorScheme = this.A09;
        boolean z7 = this.A0L;
        AbstractC272018e.A05(68418);
        if (C18N.A08(AbstractC93734aB.A0o(this.A07, 0), 72622051528213430L) != 2) {
            z2 = A05(c479229a) ? false : true;
        }
        AbstractC272018e.A05(68418);
        boolean zA1P = AnonymousClass001.A1P(C18N.A08(AbstractC93734aB.A0o(this.A07, 0), 72622051528213430L), 3);
        List list2 = this.A0I;
        boolean zA06 = A06(c2jgA00, list2);
        EBA eba = this.A0F;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC165617oR.A1U(migColorScheme, 3, eba);
        C24747Bkm c24747Bkm = new C24747Bkm();
        c24747Bkm.A00 = fbUserSession;
        c24747Bkm.A03 = strA08;
        c24747Bkm.A01 = migColorScheme;
        c24747Bkm.A05 = z7;
        c24747Bkm.A06 = zA1P;
        c24747Bkm.A07 = z2;
        c24747Bkm.A04 = zA06;
        c24747Bkm.A02 = eba;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C03G c03gA0x2 = AbstractC22352AkD.A0x();
        NoteEasterEggManager noteEasterEggManager = (NoteEasterEggManager) AbstractC29061Hl.A06(fbUserSession, 82484);
        User userA0Y = C18P.A0Y();
        GIFMetadata gIFMetadata = this.A0A;
        if (gIFMetadata != null) {
            AbstractC22357AkI.A1T(fbUserSession, migColorScheme, 2);
            C24750yX.A0G(userA0Y, 3);
            C25075Bq4 c25075Bq4 = new C25075Bq4();
            c25075Bq4.A00 = fbUserSession;
            c25075Bq4.A01 = migColorScheme;
            c25075Bq4.A05 = userA0Y;
            c25075Bq4.A02 = gIFMetadata;
            c25075Bq4.A04 = eba;
            c25075Bq4.A03 = null;
            c25075Bq4.A07 = null;
            c25075Bq4.A06 = null;
            c25143BrA = c25075Bq4;
        } else if (z4) {
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA005);
            AbstractC22357AkI.A1T(fbUserSession, migColorScheme, 2);
            C24750yX.A0G(userA0Y, 3);
            C18O.A1N(list2, 4, eba);
            C24705Bk6 c24705Bk6 = new C24705Bk6();
            c24705Bk6.A00 = fbUserSession;
            c24705Bk6.A01 = migColorScheme;
            c24705Bk6.A04 = userA0Y;
            c24705Bk6.A05 = list2;
            c24705Bk6.A03 = eba;
            c24705Bk6.A06 = zA1Y;
            c24705Bk6.A02 = bSc;
            c25143BrA = c24705Bk6;
        } else {
            String strA0q = z5 ? AbstractC22352AkD.A0q(c2jgA00) : this.A0H;
            C81333q7 c81333q7 = (C81333q7) AbstractC29061Hl.A06(fbUserSession, 83209);
            C271918d c271918dA00 = C271918d.A00(68418);
            if (z6) {
                iA01 = 2132029228;
            } else {
                c271918dA00.get();
                FbUserSession fbUserSession2 = c81333q7.A01;
                if (C18N.A1X(C1CO.A03(), 72340576556095019L)) {
                    ArrayList arrayListA1E = AbstractC16250gj.A1E(2132029201, 2132029197, 2132029194, 2132029196, 2132029202);
                    c271918dA00.get();
                    if (C35791gc.A02(fbUserSession2)) {
                        AnonymousClass001.A1J(arrayListA1E, 2132029200);
                    }
                    iA01 = AnonymousClass001.A01(AbstractC12100Xa.A0S(arrayListA1E, AbstractC08010Dg.A00));
                } else {
                    iA01 = 2132029204;
                }
            }
            String strA0P = c41681s6.A0P(iA01);
            C271918d c271918dA002 = C271918d.A00(68418);
            BT2 bt22 = null;
            if (!this.A0K) {
                c271918dA002.get();
                FbUserSession fbUserSession3 = this.A07;
                if (C35791gc.A01(fbUserSession3)) {
                    c271918dA002.get();
                    if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession3, 0), 72340576551638540L)) {
                        c271918dA002.get();
                        if (!C18N.A1X(C1CO.A03(), 72340576554128923L)) {
                            c271918dA002.get();
                            if (C18N.A1X(C1CO.A03(), 72343956687628565L)) {
                                MusicData musicData = this.A0E;
                                if (musicData == null || (str2 = musicData.A0C) == null) {
                                    str2 = "";
                                }
                                C24750yX.A0G(strA0q, 0);
                                synchronized (noteEasterEggManager.A01) {
                                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                                    Set<BT2> set = noteEasterEggManager.A03;
                                    for (BT2 bt23 : set) {
                                        if (!NoteEasterEggManager.A00(bt23, strA0q, str2)) {
                                            linkedHashSetA1B.add(bt23);
                                        }
                                    }
                                    synchronized (noteEasterEggManager.A01) {
                                        set.removeAll(linkedHashSetA1B);
                                    }
                                    Iterator it = noteEasterEggManager.A02.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        BT2 bt24 = (BT2) it.next();
                                        if (!noteEasterEggManager.A03.contains(bt24) && NoteEasterEggManager.A00(bt24, strA0q, str2)) {
                                            bt22 = bt24;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            c03gA0x2.element = bt22;
            C57162hE c57162hE = this.A08;
            MusicData musicData2 = this.A0E;
            float f = this.A00;
            C271918d c271918dA003 = C271918d.A00(68418);
            P1N p1nA01 = null;
            if (!this.A0K) {
                c271918dA003.get();
                FbUserSession fbUserSession4 = this.A07;
                if (C35791gc.A01(fbUserSession4)) {
                    c271918dA003.get();
                    if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession4, 0), 72340576551638540L)) {
                        C81343q8 c81343q8 = (C81343q8) AbstractC29061Hl.A06(fbUserSession4, 82481);
                        MusicData musicData3 = this.A0E;
                        NoteTypeEnum noteTypeEnum = musicData3 != null ? NoteTypeEnum.A04 : this.A0A != null ? NoteTypeEnum.A02 : NoteTypeEnum.A07;
                        if (musicData3 == null || (str = musicData3.A0C) == null) {
                            str = "";
                        }
                        p1nA01 = c81343q8.A01(noteTypeEnum, strA0q, str);
                    }
                }
            }
            NotePresentation notePresentation = (!AbstractC165627oS.A1Y(c2jgA003) || (bt2 = (BT2) c03gA0x2.element) == null) ? null : (NotePresentation) bt2.A01;
            boolean z8 = bSc.A07;
            InputFilter inputFilter = this.A02;
            TextWatcher textWatcher = this.A03;
            C22663ApP c22663ApPA012 = C22663ApP.A01(this, 43);
            C29978E3t c29978E3tA00 = C29978E3t.A00(c2jgA00, this, 41);
            C22464Am4 c22464Am4 = new C22464Am4(this, 3);
            C22534AnD c22534AnD = new C22534AnD(23, c03gA0x2, noteEasterEggManager, c2jgA007, this, c2jgA003);
            if (this.A0E != null || this.A0K) {
                z3 = true;
                C18Q.A0W(fbUserSession, migColorScheme, c57162hE);
                C24750yX.A0G(eba, 11);
                AbstractC165617oR.A1X(inputFilter, 14, textWatcher);
                C25143BrA c25143BrA2 = new C25143BrA();
                c25143BrA2.A03 = fbUserSession;
                c25143BrA2.A06 = migColorScheme;
                c25143BrA2.A05 = c57162hE;
                c25143BrA2.A0B = strA0q;
                c25143BrA2.A0A = strA0P;
                c25143BrA2.A07 = musicData2;
                c25143BrA2.A00 = f;
                c25143BrA2.A04 = p1nA01;
                c25143BrA2.A08 = notePresentation;
                c25143BrA2.A09 = eba;
                c25143BrA2.A0H = z5;
                c25143BrA2.A0G = z8;
                c25143BrA2.A01 = inputFilter;
                c25143BrA2.A02 = textWatcher;
                c25143BrA2.A0E = c22663ApPA012;
                c25143BrA2.A0F = c29978E3tA00;
                c25143BrA2.A0D = c22464Am4;
                c25143BrA2.A0C = c22534AnD;
                c25143BrA2.A0I = z3;
                c25143BrA = c25143BrA2;
            } else {
                z3 = false;
                if (AbstractC165627oS.A1Y(c2jgA003)) {
                }
                C18Q.A0W(fbUserSession, migColorScheme, c57162hE);
                C24750yX.A0G(eba, 11);
                AbstractC165617oR.A1X(inputFilter, 14, textWatcher);
                C25143BrA c25143BrA22 = new C25143BrA();
                c25143BrA22.A03 = fbUserSession;
                c25143BrA22.A06 = migColorScheme;
                c25143BrA22.A05 = c57162hE;
                c25143BrA22.A0B = strA0q;
                c25143BrA22.A0A = strA0P;
                c25143BrA22.A07 = musicData2;
                c25143BrA22.A00 = f;
                c25143BrA22.A04 = p1nA01;
                c25143BrA22.A08 = notePresentation;
                c25143BrA22.A09 = eba;
                c25143BrA22.A0H = z5;
                c25143BrA22.A0G = z8;
                c25143BrA22.A01 = inputFilter;
                c25143BrA22.A02 = textWatcher;
                c25143BrA22.A0E = c22663ApPA012;
                c25143BrA22.A0F = c29978E3tA00;
                c25143BrA22.A0D = c22464Am4;
                c25143BrA22.A0C = c22534AnD;
                c25143BrA22.A0I = z3;
                c25143BrA = c25143BrA22;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2JI.A00(c479229a, C22472AmC.A09(c2jgA007, this, c03gA0x2, 41), new Object[]{this.A0E, c03gA0x2.element});
        if (!C24750yX.areEqual(c03gA0x2.element, c2jgA004.A00())) {
            c2jgA004.A03(c03gA0x2.element);
            Object obj = c03gA0x2.element;
            if (obj != null) {
                C81443qI.A02(null, null, this.A05, null, this.A06, C2KN.A0M, C2KO.A0k, C2KS.A0Y, this.A0B, null, null, null, null, null, null, String.valueOf(((BT2) obj).A00));
            }
            Object obj2 = c03gA0x2.element;
            eba.C2K((BT2) obj2);
            AbstractC22355AkG.A1P(c2jgA003, AnonymousClass001.A1S(obj2));
        }
        C81443qI c81443qI = this.A0B;
        C24750yX.A0G(migColorScheme, 2);
        C18O.A1N(eba, 4, c81443qI);
        C25002Bot c25002Bot = new C25002Bot();
        c25002Bot.A00 = fbUserSession;
        c25002Bot.A01 = migColorScheme;
        c25002Bot.A03 = bSc;
        c25002Bot.A04 = eba;
        c25002Bot.A02 = c81443qI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29W c29w = C29W.A02;
        C24746Bkl c24746Bkl = new C24746Bkl();
        c24746Bkl.A01 = fbUserSession;
        c24746Bkl.A03 = migColorScheme;
        c24746Bkl.A05 = bSc;
        c24746Bkl.A06 = eba;
        c24746Bkl.A04 = c81443qI;
        c24746Bkl.A00 = 0.0f;
        c24746Bkl.A02 = c29w;
        c24746Bkl.A07 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num, iBHB, 2);
        Integer num2 = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(c29xA0Q, num2, 2, true);
        EnumC49692Gu enumC49692Gu = EnumC49692Gu.A04;
        Integer num3 = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(c29xA0R, enumC49692Gu, num3, 0);
        Integer num4 = C0RG.A0C;
        C29X c29xA0R2 = AbstractC165637oT.A0R(c29xA0b, num4, 2, false);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c24747Bkm, c41681s62);
        C26T c26tA03 = null;
        if (this.A0C.A09 && !AbstractC165627oS.A1Y(c2jgA002)) {
            C27047Cny c27047Cny = new C27047Cny(c2jgA002);
            C41681s6 c41681s63 = c2h4A0O.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA0O = AbstractC22359AkK.A0O(A0M, AbstractC165637oT.A0P(null, num, 0), C0RG.A0N);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
            String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132021185);
            String strA083 = AbstractC480029j.A08(c2h4A0V3, 2132021184);
            MigColorScheme migColorScheme2 = this.A09;
            C24750yX.A0G(migColorScheme2, 4);
            C24652BjF c24652BjF = new C24652BjF();
            c24652BjF.A00 = fbUserSession;
            c24652BjF.A04 = strA082;
            c24652BjF.A03 = strA083;
            c24652BjF.A01 = migColorScheme2;
            c24652BjF.A02 = c27047Cny;
            c24652BjF.A05 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(c24652BjF, c41681s64, c2h4A0V3, c2h4A0V2, c29xA0O);
            c26tA03 = C2H5.A03(c41681s63, c2h4A0V2);
        }
        c2h4A0O.A00(c26tA03);
        boolean z9 = !AbstractC165627oS.A1Y(c2jgA005);
        if (this.A0C.A08 && z9) {
            FbUserSession fbUserSession5 = this.A07;
            MigColorScheme migColorScheme3 = this.A09;
            C24750yX.A0G(fbUserSession5, 1);
            C24750yX.A0G(migColorScheme3, 2);
            c24152BbB = new C24152BbB();
            c24152BbB.A00 = fbUserSession5;
            c24152BbB.A01 = migColorScheme3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24152BbB = null;
        }
        c2h4A0O.A00(c24152BbB);
        C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
        C41681s6 c41681s65 = c2h4A0O.A00;
        C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c25143BrA, c41681s65);
        if (z5 && this.A0A == null && !this.A0C.A08 && AbstractC26558Cfh.A00(this.A07, iA00)) {
            int i = this.A01;
            C24440Bfp c24440Bfp = new C24440Bfp();
            c24440Bfp.A02 = fbUserSession;
            c24440Bfp.A03 = migColorScheme;
            c24440Bfp.A01 = iA00;
            c24440Bfp.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0O2.A00(c24440Bfp);
        }
        if (z) {
            c2h4A0O2.A00(c25002Bot);
        }
        AbstractC165627oS.A1I(C2H5.A0C(c41681s65, c2h4A0O2, c29xA002), c41681s62, c2h4A0O, c2h4A0V, c29xA00);
        if (this.A0E == null && this.A0A == null && !this.A0K && !this.A0C.A08) {
            AbstractC272018e.A05(68418);
            boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(this.A07, 0), 72340576553014802L);
            boolean zA1X2 = C18N.A1X(C1CO.A03(), 72340576554784287L);
            if (zA1X || zA1X2) {
                C29X c29xA0G = AbstractC22362AkN.A0G(AbstractC165637oT.A0O(null, num4, 40.0d, 0), AbstractC22353AkE.A00(), 0);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                MigColorScheme migColorScheme4 = this.A09;
                FbUserSession fbUserSession6 = this.A07;
                LifecycleCoroutineScope lifecycleCoroutineScope = this.A04;
                BSc bSc2 = this.A0C;
                EnumC131656Hr enumC131656Hr = bSc2.A01;
                EnumC81693qi enumC81693qi = bSc2.A00;
                C22663ApP c22663ApPA013 = C22663ApP.A01(this, 37);
                C24750yX.A0G(migColorScheme4, 1);
                C24750yX.A0G(fbUserSession6, 2);
                C24750yX.A0G(lifecycleCoroutineScope, 3);
                C24650BjD c24650BjD = new C24650BjD();
                c24650BjD.A04 = migColorScheme4;
                c24650BjD.A03 = fbUserSession6;
                c24650BjD.A00 = lifecycleCoroutineScope;
                c24650BjD.A02 = enumC131656Hr;
                c24650BjD.A01 = enumC81693qi;
                c24650BjD.A05 = c22663ApPA013;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC165627oS.A1I(c24650BjD, c41681s62, c2h4A0V4, c2h4A0V, c29xA0G);
            }
        }
        if (A05(c2h4A0V)) {
            C29X c29xA003 = C61672qw.A00(null, num2, 1.0f, 1);
            C2H4 c2h4A0O3 = AbstractC22360AkL.A0O(c24746Bkl, c41681s62);
            C28u c28u = C28u.FLEX_START;
            C29X c29xA004 = C61672qw.A00(C61672qw.A00(null, num2, 1.0f, 1), C0RG.A0N, 0.0f, 1);
            C41681s6 c41681s66 = c2h4A0O3.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
            c2h4A0V5.A00(new C24960BoD(this.A07, this.A09, new C22464Am4(this, 0), A06(c2jgA00, list2)));
            AbstractC165627oS.A1I(C2H5.A0h(c41681s66, c2h4A0V5, c29xA004, c28u), c41681s62, c2h4A0O3, c2h4A0V, c29xA003);
        } else {
            AbstractC272018e.A05(68418);
            if (C18N.A08(AbstractC93734aB.A0o(this.A07, 0), 72622051528213430L) != 2) {
                if (z4) {
                    C24750yX.A0G(list2, 4);
                    C24776BlF c24776BlF = new C24776BlF();
                    c24776BlF.A00 = fbUserSession;
                    c24776BlF.A04 = migColorScheme;
                    c24776BlF.A06 = eba;
                    c24776BlF.A07 = list2;
                    c24776BlF.A02 = c2jgA005;
                    c24776BlF.A03 = c2jgA006;
                    c24776BlF.A08 = c29679DwYA00;
                    c24776BlF.A01 = c24746Bkl;
                    c24776BlF.A05 = bSc;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c24776BlF);
                } else {
                    c2h4A0V.A00(c24746Bkl);
                }
                list = this.A0C.A03;
                c26tA0S = null;
                if (list != null && !list.isEmpty()) {
                    C29X c29xA0O2 = AbstractC165637oT.A0O(AbstractC22361AkM.A0L(null, 1), num3, 0.0d, 1);
                    C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
                    FbUserSession fbUserSession7 = this.A07;
                    MigColorScheme migColorScheme5 = this.A09;
                    C22663ApP c22663ApPA014 = C22663ApP.A01(this, 38);
                    C22663ApP c22663ApPA015 = C22663ApP.A01(this, 39);
                    C24750yX.A0G(fbUserSession7, 1);
                    C24750yX.A0G(migColorScheme5, 2);
                    C24563Bho c24563Bho = new C24563Bho();
                    c24563Bho.A00 = fbUserSession7;
                    c24563Bho.A01 = migColorScheme5;
                    c24563Bho.A02 = list;
                    c24563Bho.A04 = c22663ApPA014;
                    c24563Bho.A03 = c22663ApPA015;
                    c26tA0S = AbstractC22358AkJ.A0S(c24563Bho, c41681s62, c2h4A0V6, c29xA0O2);
                }
                c2h4A0V.A00(c26tA0S);
                return C2H5.A0A(c41681s6, c2h4A0V, c29xA0R2);
            }
            FbUserSession fbUserSession8 = this.A07;
            MigColorScheme migColorScheme6 = this.A09;
            BSc bSc3 = this.A0C;
            EBA eba2 = this.A0F;
            C81443qI c81443qI2 = this.A0B;
            C29W c29w2 = C29W.A08;
            C24750yX.A0G(fbUserSession8, 1);
            C24750yX.A0G(migColorScheme6, 2);
            C24750yX.A0G(bSc3, 3);
            C18O.A1N(eba2, 4, c81443qI2);
            C24746Bkl c24746Bkl2 = new C24746Bkl();
            c24746Bkl2.A01 = fbUserSession8;
            c24746Bkl2.A03 = migColorScheme6;
            c24746Bkl2.A05 = bSc3;
            c24746Bkl2.A06 = eba2;
            c24746Bkl2.A04 = c81443qI2;
            c24746Bkl2.A00 = 1.0f;
            c24746Bkl2.A02 = c29w2;
            c24746Bkl2.A07 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29X c29xA005 = C61672qw.A00(null, num4, 0.0f, 1);
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA006 = C61682qx.A00(c29xA005, C0RG.A0D, 0, jA06);
            C2H4 c2h4A0O4 = AbstractC22360AkL.A0O(c24746Bkl2, c41681s62);
            C29X c29xA007 = C61682qx.A00(C61672qw.A00(null, num4, 0.0f, 1), C0RG.A0G, 0, jA06);
            C41681s6 c41681s67 = c2h4A0O4.A00;
            AbstractC22358AkJ.A1C(new C24960BoD(fbUserSession8, migColorScheme6, new C22464Am4(this, 1), A06(c2jgA00, list2)), c41681s67, AbstractC165627oS.A0V(c41681s67), c2h4A0O4, c29xA007);
            c2h4A0V.A00(C2H5.A0W(c41681s62, c2h4A0O4, c29xA006));
        }
        if (z4) {
        }
        list = this.A0C.A03;
        c26tA0S = null;
        if (list != null) {
            C29X c29xA0O22 = AbstractC165637oT.A0O(AbstractC22361AkM.A0L(null, 1), num3, 0.0d, 1);
            C2H4 c2h4A0V62 = AbstractC165627oS.A0V(c41681s62);
            FbUserSession fbUserSession72 = this.A07;
            MigColorScheme migColorScheme52 = this.A09;
            C22663ApP c22663ApPA0142 = C22663ApP.A01(this, 38);
            C22663ApP c22663ApPA0152 = C22663ApP.A01(this, 39);
            C24750yX.A0G(fbUserSession72, 1);
            C24750yX.A0G(migColorScheme52, 2);
            C24563Bho c24563Bho2 = new C24563Bho();
            c24563Bho2.A00 = fbUserSession72;
            c24563Bho2.A01 = migColorScheme52;
            c24563Bho2.A02 = list;
            c24563Bho2.A04 = c22663ApPA0142;
            c24563Bho2.A03 = c22663ApPA0152;
            c26tA0S = AbstractC22358AkJ.A0S(c24563Bho2, c41681s62, c2h4A0V62, c29xA0O22);
        }
        c2h4A0V.A00(c26tA0S);
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA0R2);
    }
}
