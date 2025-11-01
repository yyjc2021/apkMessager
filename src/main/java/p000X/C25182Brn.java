package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Brn */
/* loaded from: classes6.dex */
public final class C25182Brn extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("BasePickerOptionComponentSpec");
    public final int A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final boolean A03;
    public final int A04;
    public final int A05;
    public final Drawable A06;
    public final Uri A07;

    public C25182Brn(Drawable drawable, Uri uri, C29X c29x, MigColorScheme migColorScheme, int i, int i2, int i3, boolean z) {
        C24750yX.A0G(migColorScheme, 4);
        this.A06 = drawable;
        this.A05 = i;
        this.A03 = z;
        this.A02 = migColorScheme;
        this.A00 = i2;
        this.A04 = i3;
        this.A07 = uri;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA02;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        int iA00 = C0CS.A00(AbstractC480329m.A00(c479229a), this.A04);
        boolean z = this.A03;
        MigColorScheme migColorScheme = this.A02;
        if (z) {
            objA02 = AbstractC50172Iv.A05(iA00, migColorScheme.BCk());
        } else {
            objA02 = AbstractC50172Iv.A02(migColorScheme, iA00);
        }
        C29X c29x = this.A01;
        long jA05 = AbstractC22352AkD.A05(this.A00);
        Integer num = C0RG.A00;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num, 0, jA05);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC22361AkM.A0K(C61682qx.A00(AbstractC165607oQ.A0d(c29x, c61682qxA0s), C0RG.A0C, 0, jA05), 0), AbstractC165617oR.A0S(num, objA02));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uri = this.A07;
        Drawable drawable = this.A06;
        int i = this.A05;
        C41681s6 c41681s62 = c2h4A0V.A00;
        if (uri != null) {
            C53E c53eA06 = AbstractC22354AkF.A06(uri, c41681s62);
            float f = i;
            c53eA06.A0p(f);
            c53eA06.A0a(f);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A07(drawable);
            ((HTF) c53gA0E).A05 = C53V.A06;
            AbstractC22352AkD.A1F(c53gA0E);
            ((HTF) c53gA0E).A07 = C8AF.A00(i);
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c1gbA2N = AbstractC22355AkG.A0G(c53eA06, A08);
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
            float f2 = i;
            c49312FhA05.A0p(f2);
            c49312FhA05.A0a(f2);
            c49312FhA05.A2S(drawable);
            c1gbA2N = c49312FhA05.A2N();
        }
        C24750yX.A0F(c1gbA2N);
        c2h4A0V.A00(c1gbA2N);
        return C2H5.A0c(c41681s6, c2h4A0V, c29xA0d);
    }
}
