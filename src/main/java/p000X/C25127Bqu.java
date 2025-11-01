package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25127Bqu extends C1H4 {
    public final int A00;
    public final C23924BRb A01;
    public final MigColorScheme A02;
    public final C41769JnE A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function0 A0A;
    public final boolean A0B;
    public final C29X A0C;

    public C25127Bqu(C29X c29x, C23924BRb c23924BRb, MigColorScheme migColorScheme, C41769JnE c41769JnE, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, int i, boolean z) {
        C18P.A1I(c29x, migColorScheme);
        AbstractC165637oT.A1O(function02, function03);
        this.A0C = c29x;
        this.A02 = migColorScheme;
        this.A01 = c23924BRb;
        this.A03 = c41769JnE;
        this.A00 = i;
        this.A0B = z;
        this.A08 = function0;
        this.A05 = function02;
        this.A04 = function03;
        this.A07 = function04;
        this.A06 = function05;
        this.A0A = function06;
        this.A09 = function07;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c24883Bmy;
        String str;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("caption_transition_key");
        c51932RwA0P.A01(0.0f);
        C2S1.A00(c479229a, c51932RwA0P);
        C29X c29x = this.A0C;
        long jA03 = AbstractC165617oR.A03();
        Integer num = C0RG.A06;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num, 0, jA03);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0s);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Object objA00 = C2J4.A00(c479229a, C29692Dwl.A00(this, c2h4A0V, 39), new Object[0]);
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num2, 100.0f, 0);
        Integer num3 = C0RG.A0N;
        C29X c29xA01 = C61692qy.A01(c29xA00, num3, true, 2);
        Integer num4 = C0RG.A01;
        C29X c29xA0O = AbstractC22361AkM.A0O(c29xA01, num4, 1);
        int iA05 = AbstractC165637oT.A05(c479229a, 12.0d);
        C29X c29xA012 = C61692qy.A01(c29xA0O, C0RG.A05, new C37262Hm3(iA05, iA05, iA05, iA05), 2);
        long jA04 = AbstractC480029j.A04(c479229a);
        Integer num5 = C0RG.A0H;
        C29X c29xA002 = C61682qx.A00(c29xA012, num5, 0, jA04);
        C23924BRb c23924BRb = this.A01;
        if (c23924BRb != null) {
            C29X c29xA0W = AbstractC22360AkL.A0W(c29xA002, C29967E3i.A00(this, 49), 2);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V2.A00(new C38593IRk(AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(AbstractC165647oU.A0Q(null, num2, num4, 100.0f, 0), C0RG.A0C, C29962E3d.A00(this, 0)), num3, C29962E3d.A00(this, 1)), this.A03, this.A07, this.A06, this.A05, this.A04, E3W.A00));
            C29X c29xA0R = AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(num2, 100.0f, 0));
            MigColorScheme migColorScheme = this.A02;
            String str2 = c23924BRb.A0H;
            String str3 = c23924BRb.A0A.A02;
            if (str3 == null) {
                str3 = "";
            }
            int i = c23924BRb.A01;
            boolean z = c23924BRb.A0a;
            boolean z2 = c23924BRb.A0b;
            boolean zA1S = AnonymousClass001.A1S(c23924BRb.A0D);
            String str4 = c23924BRb.A0K;
            C24750yX.A0G(migColorScheme, 1);
            C24750yX.A0G(str2, 2);
            C24752Bkr c24752Bkr = new C24752Bkr();
            c24752Bkr.A02 = migColorScheme;
            c24752Bkr.A03 = str2;
            c24752Bkr.A04 = str3;
            c24752Bkr.A00 = i;
            c24752Bkr.A07 = z;
            c24752Bkr.A08 = z2;
            c24752Bkr.A01 = c29xA0R;
            c24752Bkr.A06 = zA1S;
            c24752Bkr.A05 = str4;
            c24883Bmy = AbstractC22358AkJ.A0S(c24752Bkr, c41681s6, c2h4A0V2, c29xA0W);
        } else {
            c24883Bmy = new C24883Bmy(C2H5.A0Q(c41681s6, C61692qy.A01(AbstractC165647oU.A0Q(null, num2, num4, 100.0f, 0), num2, objA00, 2)), c29xA002);
        }
        c2h4A0V.A00(c24883Bmy);
        JLH jlh = (JLH) C2J4.A00(c479229a, C29193Doe.A00, new Object[0]);
        int iA02 = AbstractC165617oR.A02(c2h4A0V, Float.floatToRawIntBits(C25183Bro.A08) | 9221683186994511872L);
        long jA0F = AbstractC165627oS.A0F();
        long jA07 = AbstractC165617oR.A07((iA02 + AbstractC165617oR.A02(c2h4A0V, jA0F)) * this.A00);
        Integer num6 = C0RG.A0C;
        C29X c29xA0O2 = AbstractC165637oT.A0O(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num6, 0, jA07), num2, 100.0f, 0), num5, 24.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (this.A03.A04) {
            C29X c29xA0X = AbstractC165627oS.A0X(c2h4A0V3.A00, C61682qx.A00(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num2, 100.0f, 0), num6, true, 2), num, 0, jA0F), EnumC51922Rv.LOCAL, "caption_transition_key");
            long jFloatToRawIntBits = 9221683186994511872L | Float.floatToRawIntBits(28.0f);
            long jA042 = AbstractC165617oR.A04();
            if (c23924BRb == null || (str = c23924BRb.A0P) == null) {
                str = "";
            }
            int iB7S = this.A02.B7S();
            C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, 0);
            boolean z3 = this.A0B;
            C29W c29w = C29W.A08;
            C25183Bro c25183Bro = new C25183Bro();
            c25183Bro.A05 = str;
            c25183Bro.A00 = iB7S;
            c25183Bro.A02 = c29xA003;
            c25183Bro.A04 = jlh;
            c25183Bro.A03 = c29w;
            c25183Bro.A01 = 45L;
            c25183Bro.A07 = z3;
            c25183Bro.A06 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(new C22828AsM(c25183Bro, c29xA0X, null, jlh, null, null, jFloatToRawIntBits, jA042, false, false, true, false, true, true));
        }
        return AbstractC165607oQ.A0Y(C2H5.A0C(c41681s62, c2h4A0V3, c29xA0O2), c41681s6, c2h4A0V, c29xA0d);
    }
}
