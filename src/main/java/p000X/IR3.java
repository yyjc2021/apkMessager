package p000X;

import android.text.SpannedString;
import java.util.List;

/* loaded from: classes8.dex */
public final class IR3 extends C1H4 {
    public static final Integer A0A = C0RG.A15;
    public AnonymousClass473 A00;
    public JHO A01;
    public InterfaceC44640Kzz A02;
    public C41780JnQ A03;
    public EnumC40028Iys A04;
    public Integer A05;
    public String A06;
    public List A07;
    public boolean A08;
    public boolean A09;

    public static final IQY A05(C29X c29x, IR3 ir3, CharSequence charSequence) {
        if (!ir3.A08) {
            return new IQY(null, c29x, EnumC65342xb.TEXT_START, null, ir3.A09 ? EnumC40033Iyx.A2U : EnumC40033Iyx.A2Q, ir3.A04, C39687ItF.A00, charSequence, null, 0, ir3.A03.A04, 0, 0, false);
        }
        EnumC40028Iys enumC40028Iys = ir3.A04;
        return new IQY(null, c29x, EnumC65342xb.TEXT_START, new KGR(), ir3.A09 ? EnumC40033Iyx.A2U : EnumC40033Iyx.A2Q, enumC40028Iys, C39687ItF.A00, charSequence, null, 0, ir3.A03.A04, 0, 0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.CharSequence] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA05;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A09;
        EnumC40033Iyx enumC40033Iyx = z ? EnumC40033Iyx.A2U : EnumC40033Iyx.A2Q;
        C41780JnQ c41780JnQ = this.A03;
        String str = c41780JnQ.A04;
        int iA03 = AbstractC42038JuL.A03(c479229a, enumC40033Iyx, str);
        int iA032 = AbstractC42038JuL.A03(c479229a, z ? EnumC40033Iyx.A0R : EnumC40033Iyx.A0Q, str);
        int iA033 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0S, str);
        int iA034 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A2O, str);
        int iA035 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A1k, str);
        Object objA00 = C2J4.A00(c479229a, new C43394Keg(c479229a, this, iA03, iA032, iA033, iA034, iA035), new Object[]{Integer.valueOf(iA03), Integer.valueOf(iA032), Integer.valueOf(iA033), Integer.valueOf(iA034), Integer.valueOf(iA035)});
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, C43765Kkn.A03(this, 10), AbstractC22352AkD.A1a()));
        int iA036 = AbstractC42038JuL.A03(c479229a, z ? EnumC40033Iyx.A2U : EnumC40033Iyx.A2Q, str);
        Object objA002 = C2J4.A00(c479229a, new C22500Ame(iA036, 25, c479229a, this), AnonymousClass001.A1Z(iA036));
        C24750yX.A0C(objA002);
        String str2 = this.A06;
        List list = this.A07;
        Object objA003 = C2J4.A00(c479229a, new C22427AlR(9, objA00, this, c479229a, objA002, zA1U), new Object[]{str2, list, objA00});
        C2JG c2jgA00 = C2JB.A00(c479229a, C43765Kkn.A03(objA003, 9));
        AbstractC51102Nw.A00(c479229a, new C22684Apk(c479229a, this, objA00, c2jgA00, objA003, (InterfaceC09350Kg) null, 44), new Object[]{objA003, list, objA00});
        SpannedString spannedString = (SpannedString) c2jgA00.A00();
        Integer num = this.A05;
        SpannedString spannedString2 = spannedString;
        if (num != null) {
            int length = spannedString.length();
            int iIntValue = num.intValue();
            spannedString2 = spannedString;
            if (length > iIntValue) {
                spannedString2 = AbstractC40485JGe.A00(spannedString, iIntValue, true).A00;
            }
        }
        SpannedString spannedString3 = new SpannedString(spannedString2);
        if (c41780JnQ.A0B) {
            c1gbA05 = new C38547IPo(spannedString3, this.A00, C43984Kob.A00(this, 33), AbstractC42038JuL.A03(c479229a, z ? EnumC40033Iyx.A2U : EnumC40033Iyx.A2Q, str), 24, 0L);
        } else {
            c1gbA05 = A05(null, this, spannedString3);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC22360AkL.A0V(null, new C36486HVd(18, c479229a, spannedString3, this));
        C41681s6 c41681s6 = c479229a.A06;
        return C2H5.A0F(c41681s6, AbstractC22360AkL.A0O(c1gbA05, c41681s6), c29xA0V);
    }
}
