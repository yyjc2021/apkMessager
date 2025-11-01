package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQA extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("GeoGuidanceCard");
    public I26 A00;
    public I26 A01;
    public C41583Jjz A02;
    public I24 A03;
    public I28 A04;
    public EnumC39793Iv0 A05;
    public CharSequence A06;
    public CharSequence A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA02;
        CallerContext callerContext;
        C1GB c1gbA022;
        C38539IPg c38539IPg;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A02.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C1GB c1gbA023 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        IUO iuo = new IUO();
        C38315IGq c38315IGq = new C38315IGq(iuo, c41681s62, 0, 0);
        c38315IGq.A03 = new String[]{"content"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38315IGq.A02 = bitSetA1D;
        c38315IGq.A00 = iuo;
        c38315IGq.A01 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29Y c29y = C29X.A02;
        long jA08 = AbstractC22358AkJ.A08();
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA08);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        I28 i28 = this.A04;
        if (i28 != null) {
            i28.A00 = 80;
            i28.A03(AnonymousClass277.END, 16.0f);
            CallerContext callerContext2 = A08;
            C24750yX.A0D(callerContext2);
            c1gbA02 = i28.A02(callerContext2);
        } else {
            c1gbA02 = null;
        }
        c2h4A0V3.A00(c1gbA02);
        CharSequence charSequence = this.A07;
        C41681s6 c41681s64 = c2h4A0V3.A00;
        if (charSequence == null) {
            I2A i2a = new I2A(c41681s64);
            ((I25) i2a).A00 = AbstractC40537JIe.A00;
            CharSequence charSequence2 = this.A06;
            C24750yX.A0G(charSequence2, 0);
            ((I25) i2a).A01 = charSequence2;
            callerContext = A08;
            C24750yX.A0D(callerContext);
            c1gbA022 = i2a.A02(callerContext);
        } else {
            I27 i27 = new I27(c41681s64);
            i27.A02 = c41681s64;
            i27.A05 = C0RG.A0Y;
            C41716JmM c41716JmM = AbstractC40537JIe.A00;
            i27.A01 = c41716JmM;
            i27.A00 = c41716JmM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            i27.A04 = charSequence;
            i27.A03 = this.A06;
            Integer num2 = C0RG.A0C;
            C24750yX.A0G(num2, 0);
            i27.A05 = num2;
            callerContext = A08;
            C24750yX.A0D(callerContext);
            c1gbA022 = i27.A02(callerContext);
        }
        AbstractC165627oS.A1H(c1gbA022, c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        if (this.A00 == null && this.A01 == null) {
            c38539IPg = null;
        } else {
            c38539IPg = new C38539IPg(AbstractC165637oT.A0P(AbstractC165637oT.A0O(null, num, 16.0d, 0), C0RG.A00, 0), null, null, C0RG.A01, new HV6(this, 43), AbstractC165627oS.A0B());
        }
        c2h4A0V2.A00(c38539IPg);
        I24 i24 = this.A03;
        if (i24 != null) {
            I2C.A00(i24).A0R();
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            C41731sB c41731sB = i24.A03;
            I2C.A00(i24).A22(anonymousClass277, c41731sB.A01(-16.0f));
            I2C.A00(i24).A22(AnonymousClass277.END, c41731sB.A01(-16.0f));
            C24750yX.A0D(callerContext);
            c1gbA023 = i24.A02(callerContext);
        }
        c38315IGq.A00.A03 = AbstractC165617oR.A0H(c1gbA023, c41681s62, c2h4A0V2).makeShallowCopy();
        BitSet bitSet = c38315IGq.A02;
        bitSet.set(0);
        c38315IGq.A00.A02 = this.A05;
        AbstractC88894Cm.A01(bitSet, c38315IGq.A03);
        c38315IGq.A0D();
        return AbstractC165607oQ.A0Y(c38315IGq.A00, c41681s6, c2h4A0V, c29x);
    }
}
