package p000X;

import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.BkE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24713BkE extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public C1GB A03;
    public Integer A04;
    public Integer A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer numValueOf;
        C24750yX.A0G(c479229a, 0);
        int iA07 = ((HTD) C272118f.A01(67301)).A07();
        Integer num = this.A04;
        int iA02 = AbstractC165617oR.A02(c479229a, AbstractC480029j.A05(c479229a, num != null ? num.intValue() : C01882._name_removed__res_0x7f19002d));
        Integer num2 = this.A05;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            int iA05 = (iA07 - iA02) - AbstractC165637oT.A05(c479229a, 10.0d);
            if (iIntValue > iA05) {
                iIntValue = iA05;
            }
            numValueOf = Integer.valueOf(iIntValue);
        } else {
            numValueOf = null;
        }
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("ACTION_DRAWER_TRANSITION_KEY");
        c51932RwA0P.A02 = new C2S0(new C43511vg(), MapboxConstants.ANIMATION_DURATION_SHORT);
        AbstractC22358AkJ.A1J(c51932RwA0P);
        C2S1.A00(c479229a, c51932RwA0P);
        return new C81573qV(null, new C36627Hac(7, numValueOf, this));
    }
}
