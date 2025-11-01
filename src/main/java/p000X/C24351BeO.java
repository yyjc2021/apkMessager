package p000X;

import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.BeO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24351BeO extends C1H4 {
    public Handler A00;
    public ThreadKey A01;
    public InterfaceC22548AnS A02;
    public List A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C131156Fa c131156Fa = (C131156Fa) C272118f.A01(66149);
        Uri uriA0F = AbstractC93734aB.A0F(((C54652c6) C3FZ.A00).A00.A02);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29294DqJ.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29293DqI.A00);
        List list = this.A03;
        C2JI.A00(c479229a, new C22368AkU(30, c131156Fa, c2jgA00, this, c1075453gA00), new Object[]{list});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0P = AbstractC165647oU.A0P(null, num, 0, Double.doubleToRawLongBits(64.0d));
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1H(new C5LK(null, uriA0F, null, null, -3355444, "generated_theme", "sparkle_animation", 1.0f, -1, true), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0P);
        ThreadKey threadKey = this.A01;
        C24750yX.A0G(threadKey, 0);
        if (C18N.A1X(C131156Fa.A00(c131156Fa), !threadKey.A15() ? 36323045229023022L : 36323045229088559L)) {
            C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC165627oS.A0Y(AbstractC22362AkN.A0J(AbstractC22362AkN.A0Q(null, 40.0d, 0), 12.0d, 0), num2, new C22732Aqe(40, c2jgA00, this, c1075453gA00)), new C50192Ix(num, new C22732Aqe(41, c1075453gA00, this, c131156Fa)));
            String strA08 = AbstractC480029j.A08(c2h4A0V, AbstractC93754aD.A06(list, AbstractC165627oS.A08(c2jgA00)));
            int iCsH = this.A02.CsH(C0RG.A0g);
            long jA0A = AbstractC165637oT.A0A(14.0f);
            Typeface typefaceA01 = C43911wQ.A01(c41681s62.A0C, num2);
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, 0, iCsH);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
            AbstractC165647oU.A0r(typefaceA01, c2h4A0V, c2imA0Y, jA04);
            AbstractC22363AkO.A1M(c2imA0Y, false);
            AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
            AbstractC165637oT.A14(null, c2h4A0V, c29xA0d, c2imA0Y);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA002);
    }
}
