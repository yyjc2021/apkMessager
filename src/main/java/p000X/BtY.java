package p000X;

import android.graphics.Typeface;
import android.text.Layout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class BtY extends C4DG {
    public final float A00;
    public final int A01;
    public final long A02;
    public final Typeface A03;
    public final String A04;
    public final boolean A05;
    public final int A06;
    public final C29V A07;
    public final MigColorScheme A08;

    public BtY(Typeface typeface, C29V c29v, MigColorScheme migColorScheme, String str, float f, int i, long j) {
        AbstractC22360AkL.A1Q(typeface, migColorScheme);
        this.A04 = str;
        this.A06 = i;
        this.A01 = 2;
        this.A02 = j;
        this.A00 = f;
        this.A03 = typeface;
        this.A08 = migColorScheme;
        this.A07 = c29v;
        this.A05 = true;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        int iCsG = this.A08.CsG(this.A07);
        int iA05 = AbstractC22360AkL.A05(c49352Fl, this.A06);
        Layout layout = (Layout) ((C03R) C2J4.A00(c49352Fl, new C22500Ame(iCsG, 10, c49352Fl, this), new Object[]{this.A04, Float.valueOf(this.A00), this.A03, Integer.valueOf(iCsG)})).first;
        return AbstractC22361AkM.A0E(c49352Fl, null, new C49392Fp(C49382Fo.A00, DV5.A00, 3, false), new C28332DVa(Math.min(iA05, layout != null ? layout.getWidth() : 0) | 9221401712017801216L, AbstractC22356AkH.A04(r0) | 9221401712017801216L), new C22829AsN(iA05, 8, layout, this, c49352Fl));
    }
}
