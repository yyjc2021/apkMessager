package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;

/* renamed from: X.IsP */
/* loaded from: classes8.dex */
public final class C39635IsP extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "DeterministicThreadAskMetaAiFragment";
    public final C0K4 A00;

    public C39635IsP() {
        C43744KkS c43744KkSA00 = C43744KkS.A00(this, 15);
        C0K4 c0k4A01 = AbstractC39424Ioo.A01(C0RG.A0C, C43744KkS.A00(this, 12), 13);
        this.A00 = AbstractC22352AkD.A0C(C43744KkS.A00(c0k4A01, 14), c43744KkSA00, C43754Kkc.A00(null, c0k4A01, 14), AbstractC93734aB.A1G(DeterministicThreadAIAskMetaAiViewModel.class));
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39610Is0.class);
        AbstractC42681u7.A02(null, null, new C43329KdW(this, null, 3), LifecycleOwnerKt.getLifecycleScope(this), 3);
        ViewModel viewModel = (ViewModel) this.A00.getValue();
        AbstractC42681u7.A02(null, null, new C43329KdW(viewModel, null, 10), ViewModelKt.getViewModelScope(viewModel), 3);
    }
}
