package p000X;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;

/* renamed from: X.Bfy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24449Bfy extends C1H4 {
    public C26821Ck6 A00;
    public InterfaceC22548AnS A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequenceA08;
        C24750yX.A0G(c479229a, 0);
        if (this.A03) {
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC480029j.A08(c479229a, this.A02 ? 2132023165 : 2132023164));
            spannableStringBuilderA0A.setSpan(new C23028Avh(this, 7), 35, 43, 33);
            spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(this.A01.CsH(C0RG.A0a)), 35, 43, 33);
            charSequenceA08 = spannableStringBuilderA0A;
        } else {
            charSequenceA08 = AbstractC480029j.A08(c479229a, 2132023166);
        }
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6AgU = c479229a.AgU();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C24750yX.A0G(c41681s6AgU, 1);
        int iCsH = this.A01.CsH(C0RG.A0e);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6AgU, charSequenceA08, 0, iCsH);
        C41731sB c41731sB = c41681s6AgU.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, jA0A);
        AbstractC165647oU.A0t(typeface, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A2Q();
        AbstractC165647oU.A18(c2imA0Y, false);
        c2imA0Y.A32(null);
        AbstractC165647oU.A17(c2imA0Y, C2H6.A00(c41731sB, jA04), true, false);
        arrayListA0t.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        return new C26T(null, c28u, null, null, null, arrayListA0t, false);
    }
}
