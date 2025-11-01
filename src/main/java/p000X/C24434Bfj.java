package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bfj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24434Bfj extends C1H4 {
    public View.OnClickListener A00;
    public UBW A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        Resources resourcesA0E = AbstractC93754aD.A0E();
        EFW efwA0p = AbstractC165627oS.A0p();
        View.OnClickListener onClickListener = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(C41681s6.A00(c41681s6), onClickListener, this.A02, efwA0p);
        C0DK c0dk = new C0DK(resourcesA0E);
        c0dk.A02(2132032942);
        SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", AbstractC480029j.A08(c479229a, 2132030978));
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A02);
        String strA08 = AbstractC480029j.A08(c479229a, 2132032943);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, spannableStringA0D, strA08, this.A03);
        return dbbA00.A0A();
    }
}
