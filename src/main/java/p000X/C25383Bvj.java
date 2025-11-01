package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvj */
/* loaded from: classes6.dex */
public final class C25383Bvj extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C25383Bvj() {
        super("M3MigFlatButton");
        this.A02 = true;
    }

    public static BYB A05(C41681s6 c41681s6) {
        C25383Bvj c25383Bvj = new C25383Bvj();
        BYB byb = new BYB(c25383Bvj, c41681s6, 0, 0);
        byb.A03 = new String[]{"fbUserSession", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        byb.A02 = bitSetA1D;
        byb.A01 = c25383Bvj;
        byb.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byb;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A01;
        boolean z = this.A02;
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = ((AbstractC88894Cm) c94074alA05).A02.A05(C01882._name_removed__res_0x7f190008);
        c94074alA05.A2V(C01882._name_removed__res_0x7f190015);
        c94074alA05.A2P();
        c94074alA05.A2d(false);
        c94074alA05.A2b(charSequence);
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A06);
        c94064ak.A0C = null;
        c94074alA05.A2M(z);
        if (z) {
            c94074alA05.A2U(C01903.mig_button_flat_background);
            i = -16743169;
        } else {
            c94074alA05.A2U(C01903.mig_button_flat_disabled_background);
            i = 1124073472;
        }
        c94074alA05.A2W(i);
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null, Boolean.valueOf(this.A02), this.A01};
    }
}
