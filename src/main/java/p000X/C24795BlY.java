package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BlY */
/* loaded from: classes6.dex */
public final class C24795BlY extends C1H4 {
    public int A00;
    public Drawable A01;
    public View.OnClickListener A02;
    public FbUserSession A03;
    public C29X A04;
    public MigColorScheme A05;
    public InterfaceC30051E6o A06;
    public CharSequence A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iAk8;
        C24750yX.A0G(c479229a, 0);
        int iA00 = C0CS.A00(AbstractC480329m.A00(c479229a), 16.0f);
        C94074al c94074alA05 = C94064ak.A05(c479229a.A06);
        c94074alA05.A2Y(this.A03);
        AbstractC49322Fi.A00(c94074alA05, this.A04);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA00;
        c94074alA05.A2V(C01882._name_removed__res_0x7f19000b);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A04);
        c94074alA05.A2b(this.A07);
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A05);
        c94064ak.A0C = this.A01;
        c94074alA05.A2T(20.0f);
        c94074alA05.A2d(false);
        boolean z = this.A09;
        c94074alA05.A2M(z);
        c94064ak.A0E = z ? this.A02 : null;
        if (!z) {
            MigColorScheme migColorScheme = this.A05;
            c94074alA05.A2X(AbstractC50172Iv.A05(iA00, migColorScheme.Ak6()));
            iAk8 = migColorScheme.Ak8();
        } else if (this.A08) {
            iAk8 = AbstractC22362AkN.A02(c94074alA05, this.A05, iA00);
        } else {
            InterfaceC30051E6o interfaceC30051E6o = this.A06;
            iAk8 = interfaceC30051E6o != null ? ((EnumC22631Aot) interfaceC30051E6o).colorInt : this.A05.BOd();
            float f = iA00;
            int i = this.A00;
            AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f1802d9);
            c94074alA05.A2X(AbstractC50172Iv.A03(f, i, AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f1800c4)));
        }
        c94074alA05.A2W(iAk8);
        return c94074alA05.A2N();
    }
}
