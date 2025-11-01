package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.9LB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LB extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public C9Wz A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        C29T c29t;
        C24750yX.A0G(c479229a, 0);
        C9Wz c9Wz = this.A03;
        InterfaceC21902AcM interfaceC21902AcM = c9Wz.A00;
        C5W3 c5w3 = C5W3.A0G;
        if (interfaceC21902AcM == c5w3) {
            f = 0.6f;
            c29t = C29T.A03;
        } else {
            f = 1.0f;
            c29t = C29T.A02;
        }
        C2I4 c2i4A04 = AbstractC49822Hj.A04(c29t);
        C41681s6 c41681s6 = c479229a.A06;
        Typeface typefaceA00 = c2i4A04.A00(C41681s6.A00(c41681s6));
        int i = (interfaceC21902AcM == C5W3.A0F || interfaceC21902AcM == c5w3) ? this.A02 : this.A01;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC120875mq.A00(AbstractC165637oT.A0T(AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, 0, C8t6.A02(C0RG.A01)), AbstractC165607oQ.A0s(C0RG.A07, 0, C8t6.A02(C0RG.A0C)), 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19009a)), C0RG.A00, AbstractC165607oQ.A0f(this.A00)), f);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        CharSequence charSequence = c9Wz.A01;
        int i2 = this.A01;
        long jA0A = AbstractC165637oT.A0A(15.0f);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, charSequence, 0, i2);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, jA0A);
        AbstractC165647oU.A0t(typefaceA00, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        c2imA0Y.A32(null);
        c2imA0Y.A2Y(C2H6.A00(c41731sB, jA04));
        c2imA0Y.A2S();
        AbstractC165637oT.A1I(c2imA0Y, false);
        arrayListA0t2.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        arrayListA0t.add(new AnonymousClass271(null, null, null, null, null, arrayListA0t2, false));
        CharSequence charSequence2 = c9Wz.A02;
        if (charSequence2 != null && charSequence2.length() != 0) {
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Typeface typeface = Typeface.DEFAULT;
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s6, charSequence2, 0, i);
            AbstractC165627oS.A1M(c2imA0Y2, c41731sB, 0, jA0A);
            AbstractC165647oU.A0t(typeface, c2imA0Y2, c41731sB, jA04);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A18(c2imA0Y2, false);
            c2imA0Y2.A32(null);
            AbstractC165647oU.A17(c2imA0Y2, C2H6.A00(c41731sB, jA04), true, false);
            arrayListA0t3.add(AbstractC165607oQ.A0i(null, c2imA0Y2));
            arrayListA0t.add(new AnonymousClass271(null, null, null, null, null, arrayListA0t3, false));
        }
        CharSequence charSequence3 = c9Wz.A03;
        if (charSequence3 != null && charSequence3.length() != 0) {
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            Typeface typeface2 = Typeface.DEFAULT;
            C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s6, charSequence3, 0, i2);
            AbstractC165627oS.A1M(c2imA0Y3, c41731sB, 0, jA0A);
            AbstractC165647oU.A0t(typeface2, c2imA0Y3, c41731sB, jA04);
            c2imA0Y3.A30(null);
            AbstractC165647oU.A18(c2imA0Y3, false);
            c2imA0Y3.A32(null);
            AbstractC165647oU.A17(c2imA0Y3, C2H6.A00(c41731sB, jA04), true, false);
            arrayListA0t4.add(AbstractC165607oQ.A0i(null, c2imA0Y3));
            arrayListA0t.add(new AnonymousClass271(null, null, null, null, null, arrayListA0t4, false));
        }
        C26T c26t = new C26T(null, null, null, null, null, arrayListA0t, false);
        c29xA00.A01(c26t.A0J(), c41681s6);
        return c26t;
    }
}
