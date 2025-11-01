package p000X;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQh */
/* loaded from: classes8.dex */
public final class C38566IQh extends C1H4 {
    public final C36894Hf4 A00;
    public final int A01;
    public final TextView.OnEditorActionListener A02;
    public final C29X A03;
    public final EnumC22924Atw A04;
    public final EnumC40033Iyx A05;
    public final EnumC40033Iyx A06;
    public final EnumC40033Iyx A07;
    public final EnumC40033Iyx A08;
    public final EnumC40024Iyo A09;
    public final EnumC40029Iyt A0A;
    public final C42755KKc A0B;
    public final C42755KKc A0C;
    public final AbstractC40142J2g A0D;
    public final JR7 A0E;
    public final CharSequence A0F;
    public final CharSequence A0G;
    public final Function0 A0H;
    public final Function0 A0I;
    public final Function0 A0J;
    public final boolean A0K;

    public C38566IQh(TextView.OnEditorActionListener onEditorActionListener, C29X c29x, C36894Hf4 c36894Hf4, EnumC22924Atw enumC22924Atw, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40033Iyx enumC40033Iyx3, EnumC40033Iyx enumC40033Iyx4, EnumC40024Iyo enumC40024Iyo, EnumC40029Iyt enumC40029Iyt, C42755KKc c42755KKc, C42755KKc c42755KKc2, AbstractC40142J2g abstractC40142J2g, JR7 jr7, CharSequence charSequence, CharSequence charSequence2, Function0 function0, Function0 function02, Function0 function03, int i, boolean z) {
        C18Q.A0W(charSequence, c36894Hf4, charSequence2);
        AbstractC36437HSs.A1V(enumC40029Iyt, 19, c42755KKc);
        C24750yX.A0G(c42755KKc2, 21);
        this.A0G = charSequence;
        this.A00 = c36894Hf4;
        this.A0F = charSequence2;
        this.A01 = i;
        this.A0K = z;
        this.A0J = function0;
        this.A0H = function02;
        this.A0I = function03;
        this.A04 = enumC22924Atw;
        this.A02 = onEditorActionListener;
        this.A0E = jr7;
        this.A0D = abstractC40142J2g;
        this.A03 = c29x;
        this.A06 = enumC40033Iyx;
        this.A05 = enumC40033Iyx2;
        this.A09 = enumC40024Iyo;
        this.A0A = enumC40029Iyt;
        this.A0C = c42755KKc;
        this.A0B = c42755KKc2;
        this.A07 = enumC40033Iyx3;
        this.A08 = enumC40033Iyx4;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C42758KKf c42758KKf;
        C42759KKg c42759KKg;
        Integer num;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        boolean zBWM = interfaceC44222Kt4A02.BWM();
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4A02);
        boolean z = this.A0K;
        C43745KkT c43745KkTA00 = !z ? null : C43745KkT.A00(this, 29);
        JR7 jr7 = this.A0E;
        if (jr7 != null) {
            Drawable drawable = jr7.A00;
            Integer num2 = C0RG.A01;
            C43719Kk1 c43719Kk1 = C43719Kk1.A00;
            AbstractC165637oT.A1P(drawable, num2, c43719Kk1);
            c42758KKf = new C42758KKf();
            c42758KKf.A00 = drawable;
            c42758KKf.A01 = num2;
            c42758KKf.A02 = c43719Kk1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c42758KKf = null;
        }
        AbstractC40142J2g abstractC40142J2g = this.A0D;
        if (abstractC40142J2g == null || !interfaceC44803L6iA00.AUs(abstractC40142J2g.A00)) {
            c42759KKg = null;
        } else {
            C39689ItH c39689ItH = (C39689ItH) abstractC40142J2g;
            EnumC40032Iyw enumC40032Iyw = c39689ItH.A00;
            int iAGo = interfaceC44803L6iA00.AGo(c39689ItH.A02, zBWM);
            int iAGo2 = interfaceC44803L6iA00.AGo(c39689ItH.A01, zBWM);
            int iAIg = (int) interfaceC44803L6iA00.AIg(c39689ItH.A03);
            Function0 function0 = c39689ItH.A07;
            String str = c39689ItH.A06;
            C29X c29xA00 = C39689ItH.A00(interfaceC44803L6iA00, c39689ItH);
            Integer num3 = c39689ItH.A05;
            boolean z2 = c39689ItH.A08;
            Integer numValueOf = Integer.valueOf(iAGo2);
            AbstractC93764aE.A0k(1, enumC40032Iyw, function0, str);
            C24750yX.A0G(num3, 7);
            c42759KKg = new C42759KKg();
            c42759KKg.A03 = enumC40032Iyw;
            c42759KKg.A00 = iAIg;
            c42759KKg.A07 = function0;
            c42759KKg.A06 = str;
            c42759KKg.A04 = numValueOf;
            c42759KKg.A01 = iAGo;
            c42759KKg.A05 = num3;
            c42759KKg.A02 = c29xA00;
            c42759KKg.A08 = z2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        int iMax = Math.max(this.A01, 1);
        CharSequence charSequence = this.A0F;
        CharSequence charSequence2 = this.A0G;
        EnumC39844Ivp enumC39844Ivp = EnumC39844Ivp.A04;
        EnumC40033Iyx enumC40033Iyx = this.A06;
        EnumC40033Iyx enumC40033Iyx2 = this.A05;
        if (enumC40033Iyx2 == null) {
            enumC40033Iyx2 = EnumC40033Iyx.A3V;
        }
        EnumC40030Iyu enumC40030Iyu = jr7 != null ? EnumC40030Iyu.A1e : C42760KKh.A0E;
        EnumC40024Iyo enumC40024Iyo = this.A09;
        EnumC40029Iyt enumC40029Iyt = this.A0A;
        EnumC40030Iyu enumC40030Iyu2 = abstractC40142J2g != null ? EnumC40030Iyu.A1e : C42760KKh.A0E;
        if (abstractC40142J2g == null || (num = ((C39689ItH) abstractC40142J2g).A04) == null) {
            num = C42760KKh.A0H;
        }
        C42755KKc c42755KKc = this.A0C;
        C42755KKc c42755KKc2 = this.A0B;
        EnumC40033Iyx enumC40033Iyx3 = this.A07;
        if (enumC40033Iyx3 == null) {
            enumC40033Iyx3 = EnumC40033Iyx.A3V;
        }
        EnumC40033Iyx enumC40033Iyx4 = this.A08;
        if (enumC40033Iyx4 == null) {
            enumC40033Iyx4 = EnumC40033Iyx.A3V;
        }
        C18O.A1O(enumC40033Iyx, 3, enumC40030Iyu);
        AbstractC165637oT.A1O(enumC40030Iyu2, num);
        AbstractC93764aE.A15(enumC40024Iyo, enumC40029Iyt, c42755KKc);
        C24750yX.A0G(c42755KKc2, 13);
        C42760KKh c42760KKh = new C42760KKh();
        c42760KKh.A00 = iMax;
        c42760KKh.A04 = enumC40033Iyx;
        c42760KKh.A03 = enumC40033Iyx2;
        c42760KKh.A02 = c42758KKf;
        c42760KKh.A0A = enumC40030Iyu;
        c42760KKh.A01 = c42759KKg;
        c42760KKh.A09 = enumC40030Iyu2;
        c42760KKh.A0D = num;
        c42760KKh.A07 = enumC40024Iyo;
        c42760KKh.A08 = enumC40029Iyt;
        c42760KKh.A0C = c42755KKc;
        c42760KKh.A0B = c42755KKc2;
        c42760KKh.A05 = enumC40033Iyx3;
        c42760KKh.A06 = enumC40033Iyx4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C36894Hf4 c36894Hf4 = this.A00;
        Function0 function02 = this.A0J;
        Function0 function03 = this.A0H;
        Function0 function04 = this.A0I;
        EnumC22924Atw enumC22924Atw = this.A04;
        TextView.OnEditorActionListener onEditorActionListener = this.A02;
        C29X c29x = this.A03;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        C18O.A1M(c36894Hf4, 2, charSequence);
        IRL irl = new IRL();
        irl.A07 = charSequence2;
        irl.A02 = c36894Hf4;
        irl.A04 = c42760KKh;
        irl.A06 = charSequence;
        irl.A05 = enumC39844Ivp;
        irl.A03 = enumC22924Atw;
        irl.A00 = onEditorActionListener;
        irl.A0C = z;
        irl.A0B = function02;
        irl.A09 = function03;
        irl.A0A = function04;
        irl.A08 = c43745KkTA00;
        irl.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (abstractC40142J2g == null || interfaceC44803L6iA00.AUs(abstractC40142J2g.A00)) {
            return irl;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(irl, c41681s6);
        C39689ItH c39689ItH2 = (C39689ItH) abstractC40142J2g;
        c2h4A0O.A00(new IQN(C39689ItH.A00(interfaceC44803L6iA00, c39689ItH2), c39689ItH2.A00, null, Integer.valueOf(interfaceC44803L6iA00.AGo(c39689ItH2.A01, zBWM)), Integer.valueOf(interfaceC44803L6iA00.AGo(c39689ItH2.A02, zBWM)), c39689ItH2.A06, c39689ItH2.A07, (int) interfaceC44803L6iA00.AIg(c39689ItH2.A03), true));
        return C2H5.A0V(c41681s6, c2h4A0O);
    }
}
