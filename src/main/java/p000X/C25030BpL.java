package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BpL */
/* loaded from: classes6.dex */
public final class C25030BpL extends C1H4 {
    public final int A00;
    public final Drawable A01;
    public final Drawable A02;
    public final Drawable A03;
    public final C29X A04;
    public final boolean A05;

    public C25030BpL(Drawable drawable, Drawable drawable2, Drawable drawable3, C29X c29x, int i, boolean z) {
        AbstractC22361AkM.A0y(1, drawable, drawable2, drawable3);
        this.A01 = drawable;
        this.A00 = i;
        this.A05 = z;
        this.A02 = drawable2;
        this.A03 = drawable3;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.Button", 0));
        boolean z = this.A05;
        Drawable drawable = z ? this.A03 : this.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61692qy.A01(AbstractC22361AkM.A0N(AbstractC165637oT.A0R(AbstractC22362AkN.A0e(C61692qy.A01(c29xA0d, num, drawable, 2), c479229a, C01882._name_removed__res_0x7f190018, 0), C0RG.A06, 2, z), c479229a, num, C01882._name_removed__res_0x7f190018, 0), C0RG.A08, "base-picker-option-component", 2).A00(this.A04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
        int i = this.A00;
        c49312FhA0V.A1J(i);
        c49312FhA0V.A19(i);
        c49312FhA0V.A2S(this.A01);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0V);
        return AbstractC22352AkD.A0V(C2H5.A0c(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
