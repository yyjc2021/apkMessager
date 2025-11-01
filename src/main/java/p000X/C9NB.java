package p000X;

import android.graphics.Typeface;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9NB */
/* loaded from: classes5.dex */
public final class C9NB extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("MentionsUserComponent");
    public int A00;
    public int A01;
    public C5W0 A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, AbstractC480029j.A01(c479229a)), zA1b ? 1 : 0, AbstractC480029j.A03(c479229a)), C0RG.A0u, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190039)), C0RG.A1G, new C22405Al5(this, 13), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C186158pX c186158pXA05 = C186148pW.A05(c41681s62);
        c186158pXA05.A0H();
        c186158pXA05.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f19000d);
        c186158pXA05.A2P(A04);
        C5W0 c5w0 = this.A02;
        c186158pXA05.A2Q(c5w0.A09);
        C186148pW c186148pW = c186158pXA05.A00;
        C41731sB c41731sB = ((AbstractC88894Cm) c186158pXA05).A02;
        c186148pW.A05 = c41731sB.A05(C01882._name_removed__res_0x7f19001a);
        c186158pXA05.A00.A03 = c41731sB.A05(C01882._name_removed__res_0x7f190014);
        c2h4A0V.A00(c186158pXA05.A2N());
        C28u c28u = C28u.FLEX_START;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = c5w0.A07;
        long jA05 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190031);
        int i = this.A01;
        C29X c29xA012 = C61692qy.A01(null, C0RG.A08, AbstractC10760Rg.A0Z("mentions_text_key_", str), 2);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, str, zA1b ? 1 : 0, i);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA05);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165637oT.A1E(c2h4A0V2, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA012, c2imA0Y);
        String str2 = c5w0.A08;
        if (str2 == null) {
            str2 = "";
        }
        long jA052 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190017);
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, str2, zA1b ? 1 : 0, this.A00);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, zA1b ? 1 : 0, jA052);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, zA1b);
        AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y2, jA04), true, zA1b);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y2);
        return AbstractC165607oQ.A0c(C2H5.A0P(c41681s62, c2h4A0V2, c28u), c41681s6, c2h4A0V, c29xA01);
    }
}
