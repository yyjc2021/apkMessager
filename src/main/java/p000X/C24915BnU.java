package p000X;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BnU */
/* loaded from: classes6.dex */
public final class C24915BnU extends C1H4 {
    public final MigColorScheme A00;
    public final Function0 A01;
    public final boolean A02;

    public C24915BnU(MigColorScheme migColorScheme, Function0 function0, boolean z) {
        C24750yX.A0G(migColorScheme, 2);
        this.A02 = z;
        this.A00 = migColorScheme;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0N = AbstractC22362AkN.A0N(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, C28u.CENTER, 1)), 10.0d, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A00;
        int iBCT = migColorScheme.BCT();
        boolean z = this.A02;
        Function0 function0 = this.A01;
        String strA08 = AbstractC480029j.A08(c2h4A0V, z ? 2132033030 : 2132033029);
        C0DK c0dk = new C0DK(C18N.A0F(AbstractC480329m.A00(c2h4A0V)), new SpannableStringBuilder());
        c0dk.A03(strA08);
        SpannableString spannableStringA0G = AbstractC22360AkL.A0G(c0dk, new C22580Anz(migColorScheme, function0, 20), AbstractC480029j.A08(c2h4A0V, 2132033032));
        long jA05 = AbstractC480029j.A05(c2h4A0V, AbstractC49822Hj.A03(C29T.A05).textSizeResId);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, spannableStringA0G, zA1b ? 1 : 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA05);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, zA1b);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0N);
    }
}
