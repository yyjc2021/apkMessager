package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.orca.R;

/* renamed from: X.Isf */
/* loaded from: classes8.dex */
public final class C39651Isf extends AbstractC39424Ioo implements InterfaceC44585Kz5 {
    public static final String __redex_internal_original_name = "PersonalizationTransparencyFragment";
    public C37463HrA A00;
    public String A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C39651Isf() {
        Integer num = C0RG.A0C;
        this.A03 = AbstractC39424Ioo.A01(num, this, 4);
        this.A02 = AbstractC39424Ioo.A01(num, this, 3);
        this.A04 = AbstractC39424Ioo.A01(num, this, 5);
    }

    public final C37463HrA A0J() {
        C37463HrA c37463HrA = this.A00;
        if (c37463HrA != null) {
            return c37463HrA;
        }
        C24750yX.A0O("feedbackViewModel");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44585Kz5
    public void Bpk() {
        C37463HrA c37463HrAA0J = A0J();
        C0K4 c0k4 = this.A02;
        c37463HrAA0J.A07(((JTZ) c0k4.getValue()).A03, ((JTZ) c0k4.getValue()).A04);
    }

    @Override // p000X.InterfaceC44585Kz5
    public void BvJ() {
    }

    @Override // p000X.InterfaceC44585Kz5
    public void BvN() {
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CBY() {
        ((C41715JmL) this.A03.getValue()).A02();
    }

    @Override // p000X.InterfaceC44585Kz5
    public void CGy(EnumC39840Ivl enumC39840Ivl) {
        C37463HrA c37463HrAA0J = A0J();
        C0K4 c0k4 = this.A02;
        c37463HrAA0J.A04(enumC39840Ivl, ((JTZ) c0k4.getValue()).A03, ((JTZ) c0k4.getValue()).A04, this.A01);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
        c0a7A0H.A0G(null, C39609Irz.class, R.id._name_removed__res_0x7f0b0e4b);
        AbstractC36438HSt.A1F(c0a7A0H, C39609Irz.class, true);
        C37463HrA c37463HrAA01 = ((C41715JmL) this.A03.getValue()).A01(this, (JTZ) this.A02.getValue(), true);
        C24750yX.A0G(c37463HrAA01, 0);
        this.A00 = c37463HrAA01;
        C43329KdW.A02(this, LifecycleOwnerKt.getLifecycleScope(this), 1);
    }
}
