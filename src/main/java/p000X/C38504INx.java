package p000X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.INx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38504INx extends C1H4 {
    public int A00;
    public C29X A01;
    public EnumC40033Iyx A02;
    public EnumC40028Iys A03;
    public C41513Jir A04;
    public CharSequence A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0168  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        CharSequence charSequenceValueOf;
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C43754Kkc.A00(c479229a, this, 38), new Object[]{false, Boolean.valueOf(this.A0B)});
        float fA02 = AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A1W);
        float fA022 = AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A1d);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C43984Kob.A00(this, 19));
        C29X c29x = this.A01;
        Integer num = C0RG.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, objA00, 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165607oQ.A0d(c29x, c61692qyA0t), AbstractC165607oQ.A0r(0, AbstractC22352AkD.A04(fA02)), 0, AbstractC22352AkD.A04(fA022));
        Integer num2 = C0RG.A0C;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61672qw.A00(c29xA0L, num2, 1.0f, 1), num, function1A01), C0RG.A0Y, C43984Kob.A00(this, 18));
        C41744Jmp c41744Jmp = (C41744Jmp) C2J4.A00(c479229a, C43762Kkk.A01(this, 43), new Object[]{this.A05});
        C41513Jir c41513Jir = this.A04;
        Function0 function0 = this.A06;
        C28u c28u = AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0g) ? C28u.CENTER : C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num3 = C0RG.A01;
        C29X c29xA0Q = AbstractC22362AkN.A0Q(C61672qw.A00(null, num3, 1.0f, 1), 8.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C28u c28u2 = C28u.CENTER;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        if (c41513Jir != null) {
            CharSequence charSequence = this.A05;
            Object objA0M = c2h4A0V3.A00.A0M(InterfaceC44222Kt4.class);
            if (objA0M == null) {
                throw AnonymousClass001.A0O();
            }
            InterfaceC44222Kt4 interfaceC44222Kt4 = (InterfaceC44222Kt4) objA0M;
            C24750yX.A0G(charSequence, 0);
            C24750yX.A0G(interfaceC44222Kt4, 1);
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequence);
            Integer num4 = C41837JqI.A00(interfaceC44222Kt4).DGH(EnumC40028Iys.A07).A03;
            Iterator it = AbstractC22352AkD.A0y("#[\\p{L}\\p{Mn}\\p{Mc}\\p{Nd}_]{1,30}").A05(charSequence).iterator();
            while (it.hasNext()) {
                C10610Qo c10610Qo = (C10610Qo) it.next();
                int iIntValue = num4.intValue();
                int i = 1;
                if (iIntValue == 0) {
                    i = 0;
                }
                spannableStringBuilderA0A.setSpan(new StyleSpan(i), c10610Qo.A02().A00, c10610Qo.A02().A01 + 1, 17);
            }
            Iterator itA0I = AbstractC36441HSw.A0I(charSequence);
            while (itA0I.hasNext()) {
                C40328J9x c40328J9x = (C40328J9x) itA0I.next();
                int i2 = c40328J9x.A01;
                int i3 = c40328J9x.A00 + 1;
                String str = c40328J9x.A02;
                spannableStringBuilderA0A.replace(i2, i3, (CharSequence) str);
                int iIntValue2 = num4.intValue();
                int i4 = 1;
                if (iIntValue2 == 0) {
                    i4 = 0;
                }
                spannableStringBuilderA0A.setSpan(new StyleSpan(i4), i2, str.length() + i2, 17);
            }
            charSequenceValueOf = SpannableString.valueOf(spannableStringBuilderA0A);
            if (charSequenceValueOf == null) {
                charSequenceValueOf = this.A05;
            }
        }
        c2h4A0V3.A00(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, this.A03, C39688ItG.A00(AbstractC165617oR.A03()), charSequenceValueOf, null, null, null, 0, 0, false));
        AbstractC165627oS.A1I(C2H5.A0T(c41681s63, AbstractC22360AkL.A0P(C2H5.A0V(c41681s63, c2h4A0V3), c41681s63, c2h4A0V2)), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        C29X c29xA0M = AbstractC22361AkM.A0M(C61692qy.A01(null, num, c28u2, 1), AbstractC165607oQ.A0t(C0RG.A1G, C43984Kob.A00(function0, 20), 2), num2, 0.0f, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        Function1 function1 = this.A0A;
        if (function1 != null) {
            C57162hE c57162hE = c41744Jmp.A00;
            String str2 = c41744Jmp.A01;
            C43754Kkc c43754KkcA00 = C43754Kkc.A00(c41744Jmp, function1, 39);
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A27;
            int iA03 = AbstractC42038JuL.A03(c2h4A0V4, this.A02, null);
            String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132026721);
            long jA08 = AbstractC22358AkJ.A08();
            IQN iqn = new IQN(C61692qy.A01(AbstractC22362AkN.A0H(C61682qx.A00(C61682qx.A00(null, num, 0, jA08), num2, 0, jA08), 12.0d, 0), C0RG.A0D, str2, 2), enumC40032Iyw, null, null, Integer.valueOf(iA03), strA08, c43754KkcA00, 12, true);
            AbstractC138016dJ.A00(iqn, c57162hE);
            c2h4A0V4.A00(iqn);
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA0M);
        return AbstractC36435HSq.A16(C2H5.A0m(c41681s6, c2h4A0V, c29xA0Y, c28u, enumC49622Gn), C61692qy.A01(null, num3, "android.widget.Button", 0), new KKZ(num3, num3, num3), this.A07, null);
    }
}
