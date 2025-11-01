package p000X;

import android.graphics.Typeface;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Jt */
/* loaded from: classes5.dex */
public final class C195469Jt extends C1H4 {
    public BTN A00;
    public Function0 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA0b = AbstractC12100Xa.A0b("\n\n", "", "", (Iterable) this.A00.A00, null, -1);
        long jA0A = AbstractC165637oT.A0A(10.0f);
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0F()), C0RG.A0H, 0, AbstractC165627oS.A0B()), C0RG.A03, new C190138xS(this, 0));
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, strA0b, 0, -1);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, jA0A);
        AbstractC165647oU.A0t(typeface, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        c2imA0Y.A32(null);
        AbstractC165647oU.A17(c2imA0Y, C2H6.A00(c41731sB, jA04), true, false);
        c2imA0Y.A15(-16777216);
        arrayListA0t.add(AbstractC165627oS.A0Z(c29xA0T, c2imA0Y));
        return new C26T(null, c28u, null, null, null, arrayListA0t, false);
    }
}
