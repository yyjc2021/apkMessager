package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;

/* renamed from: X.IsG */
/* loaded from: classes8.dex */
public final class C39626IsG extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "CanvasCreationFragment";
    public final C0K4 A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public C39626IsG() {
        Integer num = C0RG.A0C;
        this.A01 = C43749KkX.A00(num, this, 31);
        C43749KkX c43749KkX = new C43749KkX(this, 37);
        C0K4 c0k4A00 = C43749KkX.A00(num, new C43749KkX(this, 33), 34);
        this.A02 = AbstractC22352AkD.A0C(new C43749KkX(c0k4A00, 35), c43749KkX, C43751KkZ.A00(null, c0k4A00, 31), AbstractC93734aB.A1G(CanvasCreationViewModel.class));
        this.A00 = C43749KkX.A00(num, new C43749KkX(this, 30), 32);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
        C43334Kdb.A03(this, abstractC75223cg, lifecycleScope, 29);
        C43334Kdb.A03(this, abstractC75223cg, LifecycleOwnerKt.getLifecycleScope(this), 30);
    }
}
