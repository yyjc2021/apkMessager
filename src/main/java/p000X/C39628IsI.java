package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;

/* renamed from: X.IsI */
/* loaded from: classes8.dex */
public final class C39628IsI extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "NuxLandingPageFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C39628IsI() {
        C43765Kkn c43765KknA03 = C43765Kkn.A03(this, 32);
        Integer num = C0RG.A0C;
        this.A00 = AnonymousClass016.A00(num, C43765Kkn.A03(c43765KknA03, 33));
        C43765Kkn c43765KknA032 = C43765Kkn.A03(this, 37);
        C0K4 c0k4A00 = AnonymousClass016.A00(num, C43765Kkn.A03(C43765Kkn.A03(this, 34), 35));
        this.A01 = AbstractC22352AkD.A0C(C43765Kkn.A03(c0k4A00, 36), c43765KknA032, C43763Kkl.A00(null, c0k4A00, 16), AbstractC93734aB.A1G(C37465HrF.class));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1445490060);
        C0K4 c0k4 = this.A01;
        if (!((C37465HrF) c0k4.getValue()).A0D && !C24750yX.areEqual(((C37465HrF) c0k4.getValue()).A0C, C39677It5.A00)) {
            ((C37465HrF) c0k4.getValue()).A0C();
        }
        super.onDestroy();
        C0DX.A08(-145448747, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C0K4 c0k4 = this.A01;
        C37465HrF c37465HrF = (C37465HrF) c0k4.getValue();
        c37465HrF.A04.A07(C37465HrF.A00(c37465HrF), C37465HrF.A01(c37465HrF), c37465HrF.A0A);
        ((C37465HrF) c0k4.getValue()).A0D();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43329KdW(this, null, 20), lifecycleScope, 2);
    }
}
