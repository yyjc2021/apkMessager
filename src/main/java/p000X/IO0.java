package p000X;

import android.text.SpannableString;
import android.view.View;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PopoverParams;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IO0 extends C1H4 {
    public int A00;
    public AnonymousClass473 A01;
    public C41854JqZ A02;
    public C37455Hqz A03;
    public ImageAspectRatio A04;
    public Integer A05;
    public String A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        SpannableString spannableStringA0d;
        C24750yX.A0G(c479229a, 0);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C37455Hqz c37455Hqz = this.A03;
        AbstractC40253J6q abstractC40253J6q = (AbstractC40253J6q) AbstractC51082Nu.A00(c479229a, c37455Hqz.A0a);
        C41770JnF c41770JnF = (C41770JnF) AbstractC51082Nu.A00(c479229a, c37455Hqz.A0c);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43750KkY.A00(c479229a, 48));
        C41681s6 c41681s6 = c479229a.A06;
        Object objA0M = c41681s6.A0M(InterfaceC44164Ks8.class);
        KKK kkk = objA0M instanceof KKK ? (KKK) objA0M : null;
        PopoverParams popoverParams = c37455Hqz.A0F;
        boolean z = popoverParams != null ? popoverParams.A01 : false;
        View view = kkk != null ? kkk.A01().mView : null;
        if (popoverParams == null || (spannableStringA0d = popoverParams.A00) == null) {
            spannableStringA0d = AbstractC36435HSq.A0d("");
        }
        C22615AoZ c22615AoZ = new C22615AoZ(c2jgA00.A00(), 122);
        Object objA00 = C2J4.A00(c479229a, Ki7.A00, C18N.A1Z());
        C2JI.A00(c479229a, C43753Kkb.A00(c2jgA00, objA00, 24), new Object[]{objA00});
        C2JI.A00(c479229a, new C43401Ken(spannableStringA0d, view, c479229a, c2jgA00, c22615AoZ, z), AbstractC93744aC.A1a(z));
        C2JG c2jgA002 = C2JB.A00(c479229a, C43599Ki4.A00);
        C0Es c0Es = C0Es.A00;
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43750KkY.A00(c479229a, 47), new Object[]{c0Es});
        C2JI.A00(c479229a, C43753Kkb.A00(c479229a, c2jgA002, 6), new Object[]{c0Es});
        if (AbstractC165627oS.A1Y(c2jgA002)) {
            jA0C = 9221401712017801216L;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0O(null, num, 1), C0RG.A03, 0, jA0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AnonymousClass473 anonymousClass473 = this.A01;
        boolean z2 = this.A08;
        Function0 function0 = this.A07;
        boolean z3 = this.A0B;
        ImageAspectRatio imageAspectRatio = this.A04;
        C43342Kdm c43342Kdm = new C43342Kdm(c37455Hqz, 7);
        C41854JqZ c41854JqZ = this.A02;
        C43341Kdl c43341Kdl = new C43341Kdl(c36894Hf4A00, 1);
        Integer num2 = this.A05;
        int i = this.A00;
        boolean z4 = this.A0C;
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, C0RG.A00, num, 100.0f, 0);
        long jA0B = AbstractC165627oS.A0B();
        Integer num3 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA0Q, num3, 0, jA0B);
        AbstractC165637oT.A11(1, anonymousClass473, abstractC40253J6q, function0);
        C24750yX.A0G(num2, 6);
        AbstractC22357AkI.A1Q(imageAspectRatio, 7, c41854JqZ);
        IQX iqx = new IQX();
        iqx.A02 = anonymousClass473;
        iqx.A04 = abstractC40253J6q;
        iqx.A0A = z2;
        iqx.A07 = function0;
        iqx.A0B = z3;
        iqx.A06 = num2;
        iqx.A05 = imageAspectRatio;
        iqx.A00 = i;
        iqx.A09 = c43342Kdm;
        iqx.A01 = c29xA002;
        iqx.A08 = c43341Kdl;
        iqx.A03 = c41854JqZ;
        iqx.A0C = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(iqx);
        if (!z4) {
            C43342Kdm c43342Kdm2 = new C43342Kdm(c37455Hqz, 8);
            String str = this.A06;
            boolean z5 = this.A0A;
            C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0s(C0RG.A0u, 0, AbstractC22357AkI.A08()), 1);
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA003 = C61682qx.A00(AbstractC22360AkL.A0T(c29xA0T, 0, jA06), num3, 0, jA06);
            boolean z6 = this.A09;
            C24750yX.A0J(c41770JnF, c36894Hf4A00);
            IQS iqs = new IQS();
            iqs.A04 = abstractC40253J6q;
            iqs.A03 = c41770JnF;
            iqs.A01 = c36894Hf4A00;
            iqs.A0B = z5;
            iqs.A05 = num2;
            iqs.A06 = str;
            iqs.A00 = c29xA003;
            iqs.A08 = c43342Kdm2;
            iqs.A09 = true;
            iqs.A0A = z6;
            iqs.A07 = null;
            iqs.A02 = c41854JqZ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(iqs);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
