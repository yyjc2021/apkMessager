package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;

/* renamed from: X.IsE */
/* loaded from: classes8.dex */
public final class C39624IsE extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "CanvasIcebreakersFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C39624IsE() {
        C43749KkX c43749KkX = new C43749KkX(this, 43);
        C43749KkX c43749KkX2 = new C43749KkX(this, 40);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C43749KkX.A00(num, c43749KkX2, 41);
        this.A01 = AbstractC22352AkD.A0C(new C43749KkX(c0k4A00, 42), c43749KkX, C43751KkZ.A00(null, c0k4A00, 32), AbstractC93734aB.A1G(CanvasIcebreakersViewModel.class));
        this.A00 = C43749KkX.A00(num, new C43749KkX(this, 38), 39);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C43334Kdb.A03(this, AbstractC42631u1.A00, lifecycleScope, 31);
    }
}
