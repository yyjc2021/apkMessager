package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.Eva */
/* loaded from: classes7.dex */
public final class C31908Eva extends C1H4 {
    public View.OnClickListener A00;
    public UBW A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        Resources resources = (Resources) ECG.A0p();
        EFW efwA0p = AbstractC165627oS.A0p();
        View.OnClickListener onClickListener = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(C41681s6.A00(c41681s6), onClickListener, this.A02, efwA0p);
        C0DK c0dk = new C0DK(resources);
        c0dk.A02(2132032952);
        SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", AbstractC480029j.A08(c479229a, 2132032610));
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        String strA0P = c41681s6.A0P(2132032953);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, "", strA0P, this.A03);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        C24750yX.A0G(spannableStringA0D, 0);
        C24750yX.A0G(migColorScheme, 0);
        dbbA00.A03.add((Object) D9Y.A02(migColorScheme, spannableStringA0D, i2, i, i2));
        return dbbA00.A0A();
    }
}
