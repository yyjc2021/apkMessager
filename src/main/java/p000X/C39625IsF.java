package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;

/* renamed from: X.IsF */
/* loaded from: classes8.dex */
public final class C39625IsF extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "InspirationFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C39625IsF() {
        C43747KkV c43747KkV = new C43747KkV(this, 47);
        C43747KkV c43747KkV2 = new C43747KkV(this, 44);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C43747KkV.A00(num, c43747KkV2, 45);
        this.A01 = AbstractC22352AkD.A0C(new C43747KkV(c0k4A00, 46), c43747KkV, C43751KkZ.A00(null, c0k4A00, 40), AbstractC93734aB.A1G(InspirationViewModel.class));
        this.A00 = C43747KkV.A00(num, new C43747KkV(this, 42), 43);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C43334Kdb.A03(this, AbstractC42631u1.A00, lifecycleScope, 34);
    }
}
