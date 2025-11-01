package p000X;

import android.content.Context;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleRegistry;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.metaai.voicecard.core.impl.p130ui.litho.VoiceCardBotTranscriptionComponentV3;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRK extends C1H4 {
    public C2ON A00;
    public AnonymousClass473 A01;
    public CZP A02;
    public C23154Ay6 A03;
    public C41803Jns A04;
    public IOZ A05;
    public C40970JZz A06;
    public Function0 A07;
    public C0WF A08;
    public boolean A09;

    /* JADX WARN: Multi-variable type inference failed */
    private final C26T A05(C1GB c1gb, InterfaceC881248q interfaceC881248q, C22606AoP c22606AoP, long j) {
        C40316J9l c40316J9l;
        String str;
        ILF ilf;
        CK0 ck0;
        String str2;
        C29Y c29y = C29X.A02;
        C40970JZz c40970JZz = this.A06;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, 0, Double.doubleToRawLongBits(c40970JZz.A0D ? 50.0d : 0.0d)), 0, Double.doubleToRawLongBits(c40970JZz.A06 ? 32.0d : 0.0d));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6AgU);
        ILF ilf2 = null;
        ilf2 = null;
        ilf2 = null;
        ilf2 = null;
        if (!(c22606AoP.A0A instanceof C28552Dcg)) {
            if (c22606AoP.A0Z || (ck0 = c22606AoP.A0B) == CK0.A03 || ck0 == CK0.A05) {
                C40970JZz c40970JZz2 = this.A06;
                if (c40970JZz2.A0I && (str = c22606AoP.A0K) != null && str.length() > 0 && c22606AoP.A00 < 10) {
                    C43763Kkl c43763KklA00 = C43763Kkl.A00(c22606AoP, this, 45);
                    IOU iou = new IOU();
                    iou.A00 = str;
                    iou.A01 = c43763KklA00;
                    ilf = iou;
                } else if (c40970JZz2.A03) {
                    CQB cqb = c22606AoP.A08;
                    CK0 ck02 = c22606AoP.A0B;
                    C18P.A1I(cqb, ck02);
                    ILF ilf3 = new ILF();
                    ilf3.A00 = cqb;
                    ilf3.A01 = ck02;
                    ilf = ilf3;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ilf2 = ilf;
            } else {
                C40970JZz c40970JZz3 = this.A06;
                if (c40970JZz3.A04 && (str2 = c22606AoP.A0G) != null) {
                    if (c40970JZz3.A0D) {
                        C26217CYz c26217CYz = c22606AoP.A09;
                        VoiceCardBotTranscriptionComponentV3 voiceCardBotTranscriptionComponentV3 = new VoiceCardBotTranscriptionComponentV3();
                        voiceCardBotTranscriptionComponentV3.A02 = str2;
                        voiceCardBotTranscriptionComponentV3.A01 = c26217CYz;
                        voiceCardBotTranscriptionComponentV3.A00 = 20L;
                        ilf = voiceCardBotTranscriptionComponentV3;
                    } else {
                        C26217CYz c26217CYz2 = c22606AoP.A09;
                        boolean z = c40970JZz3.A0B;
                        INX inx = new INX();
                        inx.A04 = str2;
                        inx.A05 = true;
                        inx.A02 = 250L;
                        inx.A01 = 5;
                        inx.A03 = c26217CYz2;
                        inx.A06 = z;
                        inx.A00 = 20.0f;
                        ilf = inx;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ilf2 = ilf;
                }
            }
        }
        c2h4A0O.A00(ilf2);
        if (c40970JZz.A0G && (c40316J9l = c22606AoP.A04) != null) {
            boolean z2 = c22606AoP.A0P;
            if (!z2) {
                C43982KoZ c43982KoZA00 = C43982KoZ.A00(this, 22);
                C43982KoZ c43982KoZA002 = C43982KoZ.A00(this, 23);
                C38509IOc c38509IOc = new C38509IOc();
                c38509IOc.A01 = c43982KoZA00;
                c38509IOc.A00 = c43982KoZA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0O.A00(c38509IOc);
            }
            C43982KoZ c43982KoZA003 = C43982KoZ.A00(this, 24);
            C43764Kkm c43764KkmA00 = C43764Kkm.A00(c40316J9l, c22606AoP, this, 45);
            IMZ imz = new IMZ();
            imz.A03 = z2;
            imz.A00 = c40316J9l;
            imz.A02 = c43982KoZA003;
            imz.A01 = c43764KkmA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0O.A00(imz);
        }
        C23154Ay6 c23154Ay6 = this.A03;
        C26T c26tA0S = null;
        if (c22606AoP.A0A != null) {
            C29X c29xA0i = AbstractC36438HSt.A0i(null, 0, j);
            C41681s6 c41681s6 = c2h4A0O.A00;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0D());
            C24750yX.A0G(c23154Ay6, 1);
            C38418IKp c38418IKp = new C38418IKp();
            c38418IKp.A01 = c23154Ay6;
            c38418IKp.A00 = c29xA0Y;
            c26tA0S = AbstractC22358AkJ.A0S(c38418IKp, c41681s6, c2h4A0V, c29xA0i);
        }
        return AbstractC165607oQ.A0Y(c26tA0S, c41681s6AgU, c2h4A0O, c29xA0K);
    }

    public static final C56568SHz A06(String str, String str2) {
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, str2);
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A02(0.0f);
        AbstractC36436HSr.A1E(new LinearInterpolator(), c51932RwA00, 100);
        AnonymousClass488 anonymousClass4882 = C2IU.A03;
        c51932RwA00.A03(anonymousClass4882);
        c51932RwA00.A02(0.85f);
        AbstractC36436HSr.A1E(new LinearInterpolator(), c51932RwA00, 200);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, str);
        c51932RwA002.A03(anonymousClass4882);
        c51932RwA002.A01(0.85f);
        AbstractC36436HSr.A1E(new LinearInterpolator(), c51932RwA002, MapboxConstants.ANIMATION_DURATION_SHORT);
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A01(0.0f);
        AbstractC36436HSr.A1E(new LinearInterpolator(), c51932RwA002, 250);
        return new C56568SHz(c51932RwA00, c51932RwA002);
    }

    private final boolean A07(C22606AoP c22606AoP) {
        C40970JZz c40970JZz = this.A06;
        if (((!c40970JZz.A0H && !c40970JZz.A0D) || !this.A03.A0E.A02) && c40970JZz.A08) {
            CQB cqb = c22606AoP.A08;
            if (!(cqb instanceof C25864CHk) && !(cqb instanceof C25865CHl)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        float f;
        boolean z;
        C1GB c1gb;
        C1GB c1gbA0c;
        C1GB c1gbA05;
        IRG irg;
        String str;
        INX inx;
        C38529IOw c38529IOw;
        C24750yX.A0G(c479229a, 0);
        C23154Ay6 c23154Ay6 = this.A03;
        C0WF c0wf = c23154Ay6.A0X;
        C22606AoP c22606AoP = (C22606AoP) AbstractC51082Nu.A00(c479229a, c0wf);
        float fA00 = C18N.A00(AbstractC51082Nu.A00(c479229a, this.A08));
        int iOrdinal = c22606AoP.A0B.ordinal();
        boolean zA07 = iOrdinal != 0 ? (iOrdinal == 3 || iOrdinal == 1) ? A07(c22606AoP) : false : this.A06.A09;
        boolean zA072 = A07(c22606AoP);
        boolean z2 = c22606AoP.A0R;
        if (z2 || this.A09) {
            f = 100.0f;
        } else {
            f = 48.0f;
            if (fA00 > 0.0f) {
                f = 48.0f + (fA00 * 52.0f);
            }
        }
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43763Kkl.A00(c479229a, c22606AoP, 44), new Object[]{c22606AoP.A0A});
        if (this.A09 || z2) {
            z = true;
        } else {
            z = false;
            if (c22606AoP.A0F == C0RG.A01) {
            }
        }
        int iA00 = AbstractC22359AkK.A00(c479229a, new C43366KeE(this, z, zA07), AbstractC36436HSr.A1b(Boolean.valueOf(z), zA07));
        JLD jld = (JLD) C2J4.A00(c479229a, Kk6.A00, new Object[0]);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, Kk5.A00);
        AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) C2J4.A00(c479229a, AbstractC36435HSq.A1N(c1075453gA00, 5), new Object[0]);
        String str2 = this.A06.A01;
        if (str2 != null) {
            C41681s6 c41681s6 = c479229a.A06;
            int iA04 = AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c41681s6), 100.0f);
            C28u c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, AbstractC165627oS.A0E());
            Integer num = C0RG.A00;
            c1gbA0c = AbstractC165607oQ.A0c(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, C53U.A00(iA04), C5LL.A02(str2, null), null, AbstractC22363AkO.A0O(null, num, 100.0d, 0), "VoiceCardBottomSheetComponent", 0, false, true), c41681s6, AbstractC165627oS.A0V(c41681s6), C61692qy.A01(c29xA00, num, c28u, 1));
        } else {
            boolean z3 = !zA07;
            CQB cqb = c22606AoP.A08;
            C0WF c0wf2 = c23154Ay6.A0W;
            C29Y c29y2 = C29X.A02;
            long jA05 = AbstractC22352AkD.A05(iA00);
            Integer num2 = C0RG.A0C;
            C29X c29xA0Q = AbstractC22361AkM.A0Q(num2, 0, jA05);
            Integer num3 = C0RG.A01;
            C29X c29xA0Q2 = AbstractC165647oU.A0Q(c29xA0Q, num3, num2, 0.0f, 1);
            if (z3) {
                long jA052 = AbstractC22352AkD.A05(this.A06.A09 ? 12 : 24);
                c29xA0Q2 = AbstractC22362AkN.A0Y(c29xA0Q2, AbstractC22353AkE.A0m(0, jA052), 0, jA052);
            }
            C40970JZz c40970JZz = this.A06;
            if (c40970JZz.A0E) {
                c29xA0Q2 = AbstractC165607oQ.A0d(AbstractC22361AkM.A0O(C61672qw.A00(c29xA0Q2, num3, 0.0f, 1), num2, 1), new C50192Ix(C0RG.A0j, new C43994Kop(8, c1075453gA00, this)));
            }
            if (c40970JZz.A0C) {
                C0WF c0wf3 = this.A03.A0W;
                if (c40970JZz.A09) {
                    boolean z4 = ((C22606AoP) c0wf.getValue()).A0B == CK0.A03;
                    C24750yX.A0G(cqb, 1);
                    IRh iRh = new IRh();
                    iRh.A01 = cqb;
                    iRh.A02 = c0wf3;
                    iRh.A03 = z4;
                    iRh.A00 = c29xA0Q2;
                    c1gb = iRh;
                }
            } else {
                C24750yX.A0G(cqb, 1);
                C24750yX.A0G(c0wf2, 2);
                IRW irw = new IRW();
                irw.A01 = cqb;
                irw.A02 = c0wf2;
                irw.A00 = c29xA0Q2;
                c1gb = irw;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0c = c1gb;
        }
        C56568SHz c56568SHzA06 = zA07 ? A06("FADE_LIST_LAYOUT", "FADE_SINGLE_PAGE_LAYOUT") : A06("FADE_SINGLE_PAGE_LAYOUT", "FADE_LIST_LAYOUT");
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("FADE_USER_TRANSCRIPTIONS");
        AbstractC22358AkJ.A1J(c51932RwA0P);
        AbstractC36436HSr.A1E(new LinearInterpolator(), c51932RwA0P, MapboxConstants.ANIMATION_DURATION_SHORT);
        C2S1.A00(c479229a, new C56568SHz(c56568SHzA06, new C123295rH(c51932RwA0P)));
        Integer num4 = C0RG.A01;
        IKY iky = null;
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num4, 100.0f, 0)), C0RG.A02, C43982KoZ.A00(this, 21), 2);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        IOZ ioz = this.A05;
        if (ioz != null) {
            c2h4A0V.A00(ioz);
        }
        C29X c29xA002 = C61672qw.A00(null, num4, f, 0);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        Context contextA00 = AbstractC480329m.A00(c2h4A0V2);
        CK0 ck0 = c22606AoP.A0B;
        CK0 ck02 = CK0.A04;
        IRZ irz = null;
        if (C18O.A1W(ck0, ck02) && this.A06.A0A) {
            C23154Ay6 c23154Ay62 = this.A03;
            C0WF c0wf4 = c23154Ay62.A0X;
            C0WF c0wf5 = c23154Ay62.A0W;
            C39460IpP c39460IpP = new C39460IpP(contextA00, null);
            c39460IpP.A0J = new Random();
            c39460IpP.A02 = 1.0f;
            ((AbstractC37241HlX) c39460IpP).A00 = 1.0f;
            c39460IpP.A03 = 1.0f;
            c39460IpP.A08 = AbstractC36435HSq.A0U();
            c39460IpP.A01 = 1.0f;
            c39460IpP.A04 = 1.0f;
            c39460IpP.A0E = AbstractC36435HSq.A0a();
            c39460IpP.A0D = AbstractC36435HSq.A0a();
            c39460IpP.A0F = AbstractC36435HSq.A0a();
            c39460IpP.A09 = AbstractC36435HSq.A0a();
            c39460IpP.A0C = AbstractC36435HSq.A0a();
            c39460IpP.A0B = AbstractC36435HSq.A0a();
            c39460IpP.A0A = AbstractC36435HSq.A0a();
            ChoreographerFrameCallbackC42171Jyq choreographerFrameCallbackC42171Jyq = new ChoreographerFrameCallbackC42171Jyq();
            choreographerFrameCallbackC42171Jyq.A00 = AbstractC93734aB.A1C(c39460IpP);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c39460IpP.A0I = choreographerFrameCallbackC42171Jyq;
            LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(c39460IpP);
            c39460IpP.A0H = lifecycleRegistry;
            c39460IpP.A0G = lifecycleRegistry;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29X c29xA0R = AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(num4, 100.0f, 0));
            C24750yX.A0G(c0wf4, 1);
            C24750yX.A0G(c0wf5, 2);
            irz = new IRZ();
            irz.A02 = c0wf4;
            irz.A03 = c0wf5;
            irz.A01 = c39460IpP;
            irz.A00 = c29xA0R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2h4A0V2.A00(irz);
        C29X c29xA003 = C61682qx.A00(AbstractC22361AkM.A0O(null, num4, 1), C0RG.A0D, 0, this.A06.A06 ? Double.doubleToRawLongBits(50.0d) : AbstractC165617oR.A04());
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        if (zA07) {
            D5S d5s = zA072 ? c22606AoP.A0D : null;
            C41681s6 c41681s65 = c2h4A0V3.A00;
            C29X c29xA0X = AbstractC165627oS.A0X(c41681s65, null, EnumC51922Rv.LOCAL, "FADE_LIST_LAYOUT");
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA0M = AbstractC165637oT.A0M(c29xA0X, AbstractC22354AkF.A0o(0, jA06), 0, jA06);
            C40970JZz c40970JZz2 = this.A06;
            boolean z5 = c40970JZz2.A07;
            C29X c29xA0K = z5 ? AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, AbstractC165627oS.A0D()), 0, AbstractC165617oR.A04()) : c40970JZz2.A09 ? AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, AbstractC165627oS.A0D()), 0, AbstractC165617oR.A04()) : IR7.A0F;
            EnumC39949IxW enumC39949IxW = z5 ? EnumC39949IxW.A03 : EnumC39949IxW.A02;
            C29101DnA c29101DnAA1N = AbstractC36435HSq.A1N(this, 7);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
            AnonymousClass473 anonymousClass473 = this.A01;
            C41803Jns c41803Jns = this.A04;
            C2ON c2on = this.A00;
            C24750yX.A0G(anonymousClass473, 0);
            C24750yX.A0G(c41803Jns, 1);
            E49 e49 = new E49(27, c2on, c29101DnAA1N, c41803Jns, anonymousClass473);
            C29X c29x = IR7.A0F;
            AbstractC165627oS.A1I(new IR7(abstractC89334Eq, c2on, c1gbA0c, c29xA0K, null, anonymousClass473, c41803Jns, d5s, enumC39949IxW, C43723Kk7.A00, AbstractC36435HSq.A1N(this, 6), c29101DnAA1N, e49, new E52(this, 11), true), c41681s65, c2h4A0V4, c2h4A0V3, c29xA0M);
        } else {
            C40970JZz c40970JZz3 = this.A06;
            if (c40970JZz3.A04 && c40970JZz3.A0D) {
                C43346Kdu c43346Kdu = new C43346Kdu(abstractC89334Eq, 18);
                long jA04 = AbstractC165617oR.A04();
                c1gbA05 = new C22828AsM(A05(c1gbA0c, c2h4A0V3, c22606AoP, jA0C), null, new C43245KbW(c43346Kdu), null, null, null, jA04, jA04, false, true, false, true, true, true);
            } else {
                c1gbA05 = A05(c1gbA0c, c2h4A0V3, c22606AoP, jA0C);
            }
            C41681s6 c41681s66 = c2h4A0V3.A00;
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
            AbstractC165627oS.A1I(c1gbA05, c41681s66, AbstractC165627oS.A0V(c41681s66), c2h4A0V3, AbstractC165627oS.A0X(c41681s66, null, enumC51922Rv, "FADE_SINGLE_PAGE_LAYOUT"));
            C40970JZz c40970JZz4 = this.A06;
            boolean z6 = c40970JZz4.A06;
            EnumC40033Iyx enumC40033Iyx = z6 ? EnumC40033Iyx.A1i : c40970JZz4.A0D ? this.A09 ? EnumC40033Iyx.A1J : EnumC40033Iyx.A05 : EnumC40033Iyx.A3f;
            C29X c29xA0L = AbstractC22361AkM.A0L(null, 1);
            C28u c28u2 = C28u.CENTER;
            Integer num5 = C0RG.A00;
            C29X c29xA0Q3 = AbstractC165637oT.A0Q(C61682qx.A00(C61692qy.A01(c29xA0L, num5, c28u2, 1), C0RG.A0j, 1, z6 ? AbstractC165627oS.A0D() : c40970JZz4.A05 ? AbstractC165627oS.A0G() : AbstractC165617oR.A04()), num5, AbstractC42038JuL.A03(c2h4A0V3, enumC40033Iyx, null), 2);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
            AnonymousClass271 anonymousClass271A0J = null;
            if (C18O.A1W(c22606AoP.A0B, ck02)) {
                C40970JZz c40970JZz5 = this.A06;
                if (c40970JZz5.A0H && (str = c22606AoP.A0J) != null) {
                    C41681s6 c41681s67 = c2h4A0V5.A00;
                    C29X c29xA0N = AbstractC165637oT.A0N(null, new C123305rI(c41681s67, enumC51922Rv, "FADE_USER_TRANSCRIPTIONS"), num5, c28u2, 1);
                    boolean z7 = c40970JZz5.A0D;
                    C29X c29xA004 = C61682qx.A00(c29xA0N, C0RG.A07, 0, (!z7 || c40970JZz5.A06) ? AbstractC165617oR.A04() : AbstractC165627oS.A0B());
                    C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s67);
                    if (z7) {
                        C24750yX.A0G(jld, 2);
                        IM7 im7 = new IM7();
                        im7.A02 = str;
                        im7.A00 = jld;
                        im7.A01 = enumC40033Iyx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        inx = im7;
                    } else {
                        INX inx2 = new INX();
                        inx2.A04 = str;
                        inx2.A05 = false;
                        inx2.A02 = 250L;
                        inx2.A01 = 1;
                        inx2.A03 = null;
                        inx2.A06 = false;
                        inx2.A00 = 17.0f;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        inx = inx2;
                    }
                    anonymousClass271A0J = AbstractC165617oR.A0J(inx, c41681s67, c2h4A0V6, c29xA004);
                }
            }
            c2h4A0V5.A00(anonymousClass271A0J);
            CharSequence charSequence = c22606AoP.A0E;
            ILG ilg = null;
            if (charSequence != null && charSequence.length() > 0) {
                int i = this.A06.A05 ? 16 : 0;
                ilg = new ILG();
                ilg.A01 = charSequence;
                ilg.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            c2h4A0V5.A00(ilg);
            CZP czp = this.A02;
            if (c22606AoP.A0B == ck02 && this.A06.A05) {
                boolean z8 = c22606AoP.A0Q;
                boolean z9 = c22606AoP.A0U;
                boolean z10 = c22606AoP.A0V;
                boolean z11 = c22606AoP.A0W;
                boolean z12 = c22606AoP.A0O;
                long j = IRG.A06;
                C24750yX.A0G(czp, 6);
                irg = new IRG();
                irg.A02 = z8;
                irg.A03 = z9;
                irg.A04 = z10;
                irg.A05 = z11;
                irg.A01 = z12;
                irg.A00 = czp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                irg = null;
            }
            AbstractC165627oS.A1I(irg, c41681s66, c2h4A0V5, c2h4A0V3, c29xA0Q3);
        }
        AbstractC165627oS.A1I(C2H5.A0C(c41681s64, c2h4A0V3, c29xA003), c41681s63, c2h4A0V2, c2h4A0V, c29xA002);
        if (!c22606AoP.A0N) {
            AnonymousClass473 anonymousClass4732 = this.A01;
            C29101DnA c29101DnAA1N2 = AbstractC36435HSq.A1N(this, 4);
            C24750yX.A0G(anonymousClass4732, 0);
            iky = new IKY();
            iky.A00 = anonymousClass4732;
            iky.A01 = c29101DnAA1N2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2h4A0V.A00(iky);
        if (this.A06.A06) {
            boolean z13 = c22606AoP.A0Q;
            boolean z14 = c22606AoP.A0U;
            CZP czp2 = this.A02;
            C24750yX.A0G(czp2, 3);
            c38529IOw = new C38529IOw();
            c38529IOw.A01 = z13;
            c38529IOw.A02 = z14;
            c38529IOw.A00 = czp2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c38529IOw = null;
        }
        return AbstractC165607oQ.A0Y(c38529IOw, c41681s62, c2h4A0V, c29xA01);
    }
}
