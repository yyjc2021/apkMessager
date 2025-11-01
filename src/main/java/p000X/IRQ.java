package p000X;

import android.text.SpannableStringBuilder;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class IRQ extends C1H4 {
    public static final Map A0G = C05A.A0D(C18N.A17("\u2070", ConstantsKt.CAMERA_ID_FRONT), C18N.A17("\u00b9", ConstantsKt.CAMERA_ID_BACK), C18N.A17("\u00b2", "2"), C18N.A17("\u00b3", "3"), C18N.A17("\u2074", "4"), C18N.A17("\u2075", "5"), C18N.A17("\u2076", "6"), C18N.A17("\u2077", "7"), C18N.A17("\u2078", "8"), C18N.A17("\u2079", "9"));
    public int A00;
    public EnumC40033Iyx A01;
    public EnumC40033Iyx A02;
    public EnumC40028Iys A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function2 A0D;
    public C08Q A0E;
    public boolean A0F;

    private final C26T A05(C1075453g c1075453g, InterfaceC881248q interfaceC881248q, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C0K4 c0k4, Function1 function1) {
        C1GB c1gbA06;
        CharSequence charSequenceA07;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A03, 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        String str = this.A05;
        if (str == null || AbstractC18130li.A0Q(str)) {
            int i = this.A00 - 1;
            for (int i2 = 0; i2 < i; i2++) {
                c2h4A0V.A00(A06(100.0f, i2));
            }
            c1gbA06 = A06(50.0f, i);
        } else {
            if (c2jg.A00() != null) {
                c2jg.A00();
                charSequenceA07 = A07(c2h4A0V, c2jg4, this, str);
            } else {
                charSequenceA07 = A07(c2h4A0V, c2jg4, this, str);
            }
            EnumC40028Iys enumC40028Iys = this.A03;
            EnumC40033Iyx enumC40033Iyx = this.A02;
            c2jg2.A00();
            CharSequence charSequence = (CharSequence) c0k4.getValue();
            C43669KjD c43669KjD = C43669KjD.A00;
            KGF kgf = new KGF(c2jg3, c2jg2, this, c0k4, function1);
            Integer num = C0RG.A00;
            c1gbA06 = new IQY(null, AbstractC22362AkN.A0g(AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(null, new C3RC(num, AbstractC49422Fs.A00(kgf, new Object[]{str}, c43669KjD))), num, C43987Koe.A00(c1075453g, this, 41)), C0RG.A0N, false), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, charSequenceA07, charSequence, null, null, 0, 0, true);
        }
        return AbstractC165607oQ.A0Y(c1gbA06, c41681s6AgU, c2h4A0V, c29xA00);
    }

    public static final IQJ A06(float f, int i) {
        return new IQJ(new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0A, 0, AbstractC22352AkD.A05(i > 0 ? 10 : 0))), AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), null, AbstractC22352AkD.A0f(AbstractC165627oS.A0C()), null, Float.valueOf(f), null, C0RG.A00, i);
    }

    public static final CharSequence A07(InterfaceC881248q interfaceC881248q, C2JG c2jg, IRQ irq, String str) {
        if (AbstractC18130li.A0Q(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilderA01 = AbstractC41939Js6.A01(interfaceC881248q, irq.A03, str, 1, false, false, false, false, false, false, false, false, false, true, true);
        c2jg.A05(C43984Kob.A00(spannableStringBuilderA01, 21));
        return spannableStringBuilderA01;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        KKY kky;
        C26T c26tA05;
        Function0 hvk;
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43677KjL.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C43674KjI.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43676KjK.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43675KjJ.A00);
        C1075453g c1075453gA003 = C5EN.A00(c479229a, C43673KjH.A00);
        Object objA00 = C2J4.A00(c479229a, C43671KjF.A00, new Object[0]);
        String str = this.A04;
        Object objA002 = C2J4.A00(c479229a, C43672KjG.A00, new Object[]{str});
        C2JG c2jgA003 = C2JB.A00(c479229a, C43678KjM.A00);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "card_height_transition_key");
        c51932RwA00.A03(C2IU.A01);
        c51932RwA00.A02 = AbstractC51872Rq.A02;
        C2S1.A00(c479229a, c51932RwA00);
        C2JG c2jgA004 = C2JB.A00(c479229a, new C22534AnD(47, objA00, objA002, c479229a, this, c2jgA003));
        C0K4 c0k4 = (C0K4) C2J4.A00(c479229a, C43754Kkc.A00(c479229a, this, 43), new Object[0]);
        Boolean boolValueOf = Boolean.valueOf(this.A0F);
        C2JI.A00(c479229a, C43754Kkc.A00(c1075453gA00, this, 40), new Object[]{boolValueOf, str});
        C2JI.A00(c479229a, C43762Kkk.A01(this, 45), new Object[]{boolValueOf});
        int i = 46;
        C2JI.A00(c479229a, new C22534AnD(46, c2jgA002, c2jgA00, c2jgA003, this, c1075453gA00), new Object[]{str});
        C2JI.A00(c479229a, C43754Kkc.A00(c1075453gA003, this, 41), new Object[]{null});
        EnumC40033Iyx enumC40033Iyx = this.A01;
        if (enumC40033Iyx != EnumC40033Iyx.A3f) {
            kky = new KKY(C0RG.A00, AbstractC42038JuL.A0B(c479229a, enumC40033Iyx, null), 0.8f, 1.0f, true);
            c26tA05 = A05(c1075453gA002, c479229a, c2jgA004, c2jgA00, c2jgA002, c2jgA003, c0k4, C43984Kob.A00(c1075453gA00, 23));
            hvk = new HXQ(8, objA00, objA002, c2jgA004, c2jgA002, this, c479229a, c2jgA003, c2jgA00);
        } else {
            if (!AbstractC165627oS.A1Y(c2jgA002)) {
                return A05(c1075453gA002, c479229a, c2jgA004, c2jgA00, c2jgA002, c2jgA003, c0k4, C43984Kob.A00(c1075453gA00, 22));
            }
            kky = new KKY(C0RG.A0C, null, 0.8f, 0.98f, false);
            c26tA05 = A05(c1075453gA002, c479229a, c2jgA004, c2jgA00, c2jgA002, c2jgA003, c0k4, C43984Kob.A00(c1075453gA00, 24));
            hvk = new HVK(7, objA00, objA002, c2jgA004, c2jgA00, this, c479229a, c2jgA003);
            i = 44;
        }
        return AbstractC36435HSq.A16(c26tA05, C29X.A02, kky, hvk, C43762Kkk.A01(this, i));
    }
}
