package p000X;

import android.text.SpannableString;
import android.view.View;
import com.meta.metaai.imagine.model.PopoverParams;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQ6 extends C1H4 {
    public final C37454Hqy A00;
    public final Function0 A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07 = true;

    @NeverInline
    public IQ6(C37454Hqy c37454Hqy, Function0 function0, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A03 = z;
        this.A05 = z2;
        this.A02 = z3;
        this.A04 = z4;
        this.A00 = c37454Hqy;
        this.A06 = z5;
        this.A01 = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        SpannableString spannableStringA0d;
        IKE ike;
        C24750yX.A0G(c479229a, 0);
        C37454Hqy c37454Hqy = this.A00;
        C39513IqG c39513IqG = (C39513IqG) AbstractC51082Nu.A00(c479229a, c37454Hqy.A0H);
        C41770JnF c41770JnF = (C41770JnF) AbstractC51082Nu.A00(c479229a, c37454Hqy.A0I);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43743KkR.A00(c479229a, 8));
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        Object objA0M = c41681s6.A0M(InterfaceC44164Ks8.class);
        KKK kkk = objA0M instanceof KKK ? (KKK) objA0M : null;
        PopoverParams popoverParams = c37454Hqy.A07;
        boolean z = popoverParams != null ? popoverParams.A01 : false;
        View view = kkk != null ? kkk.A01().mView : null;
        if (popoverParams == null || (spannableStringA0d = popoverParams.A00) == null) {
            spannableStringA0d = AbstractC36435HSq.A0d("");
        }
        C43743KkR c43743KkRA00 = C43743KkR.A00(c2jgA00, 6);
        Object objA00 = C2J4.A00(c479229a, Ki7.A00, C18N.A1Z());
        C2JI.A00(c479229a, C43753Kkb.A00(c2jgA00, objA00, 24), new Object[]{objA00});
        C2JI.A00(c479229a, new C43401Ken(spannableStringA0d, view, c479229a, c2jgA00, c43743KkRA00, z), AbstractC93744aC.A1a(z));
        C2JG c2jgA002 = C2JB.A00(c479229a, C43601Ki6.A00);
        C0Es c0Es = C0Es.A00;
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43743KkR.A00(c479229a, 7), new Object[]{c0Es});
        C2JI.A00(c479229a, C43753Kkb.A00(c479229a, c2jgA002, 13), new Object[]{c0Es});
        if (AbstractC165627oS.A1Y(c2jgA002)) {
            jA0C = 9221401712017801216L;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0P(null, num, 0), C0RG.A03, 0, jA0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z2 = this.A03;
        boolean z3 = !c37454Hqy.A0M;
        boolean z4 = this.A05;
        boolean z5 = this.A02;
        float f = c39513IqG.A00;
        boolean z6 = this.A07;
        boolean z7 = this.A04;
        boolean z8 = this.A06;
        boolean z9 = c37454Hqy.A0J;
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
        C22608AoS c22608AoS = new C22608AoS(41, c39513IqG, this, c479229a);
        C43992Kon c43992KonA01 = C43992Kon.A01(this, 45);
        C24750yX.A0G(c36894Hf4A00, 10);
        IR6 ir6 = new IR6();
        ir6.A03 = c39513IqG;
        ir6.A08 = z2;
        ir6.A0B = z3;
        ir6.A0C = z4;
        ir6.A07 = z5;
        ir6.A00 = f;
        ir6.A0D = z6;
        ir6.A05 = c22608AoS;
        ir6.A04 = c43992KonA01;
        ir6.A02 = c36894Hf4A00;
        ir6.A09 = z7;
        ir6.A01 = c29xA0O;
        ir6.A0A = z8;
        ir6.A06 = z9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(ir6);
        if (!z4) {
            Function0 function0 = this.A01;
            if (function0 != null) {
                IKE ike2 = new IKE();
                ike2.A00 = function0;
                ike = ike2;
            }
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
        }
        String strA08 = z7 ? AbstractC480029j.A08(c2h4A0V, 2132026483) : null;
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0s(C0RG.A0u, 0, AbstractC22357AkI.A08()), 1);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA0T, AbstractC165607oQ.A0r(0, jA06), 0, jA06);
        Function0 function02 = this.A01;
        C43987Koe c43987KoeA00 = C43987Koe.A00(c36894Hf4A00, this, 10);
        C24750yX.A0G(c41770JnF, 2);
        IQS iqs = new IQS();
        iqs.A04 = c39513IqG;
        iqs.A03 = c41770JnF;
        iqs.A01 = c36894Hf4A00;
        iqs.A0B = false;
        iqs.A05 = null;
        iqs.A06 = strA08;
        iqs.A00 = c29xA0Y;
        iqs.A08 = c43987KoeA00;
        iqs.A09 = false;
        iqs.A0A = z8;
        iqs.A07 = function02;
        iqs.A02 = null;
        ike = iqs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(ike);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
