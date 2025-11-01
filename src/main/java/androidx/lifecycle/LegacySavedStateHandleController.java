package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.SavedStateRegistry;
import p000X.AnonymousClass001;
import p000X.C0Yj;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54192Qy0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController INSTANCE = new LegacySavedStateHandleController();

    /* loaded from: classes2.dex */
    public final class OnRecreation implements C0Yj {
    }

    public static final void attachHandleIfNeeded(ViewModel viewModel, SavedStateRegistry savedStateRegistry, Lifecycle lifecycle) {
        C18P.A1I(savedStateRegistry, lifecycle);
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.isAttached) {
            return;
        }
        savedStateHandleController.isAttached = true;
        lifecycle.addObserver(savedStateHandleController);
        savedStateRegistry.A01(savedStateHandleController.handle.impl.A00, savedStateHandleController.key);
        Lifecycle.State currentState = lifecycle.getCurrentState();
        if (currentState == Lifecycle.State.INITIALIZED || currentState.isAtLeast(Lifecycle.State.STARTED)) {
            savedStateRegistry.A02(OnRecreation.class);
        } else {
            lifecycle.addObserver(new C54192Qy0(lifecycle, savedStateRegistry, 0));
        }
    }

    public static final SavedStateHandleController create(SavedStateRegistry savedStateRegistry, Lifecycle lifecycle, String str, Bundle bundle) {
        boolean zA0Q = C24750yX.A0Q(0, savedStateRegistry, lifecycle);
        C24750yX.A0F(str);
        SavedStateHandle savedStateHandleCreateHandle = SavedStateHandle.Companion.createHandle(savedStateRegistry.A00(str), bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController();
        savedStateHandleController.key = str;
        savedStateHandleController.handle = savedStateHandleCreateHandle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (savedStateHandleController.isAttached) {
            throw AnonymousClass001.A0P("Already attached to lifecycleOwner");
        }
        savedStateHandleController.isAttached = zA0Q;
        lifecycle.addObserver(savedStateHandleController);
        savedStateRegistry.A01(savedStateHandleController.handle.impl.A00, savedStateHandleController.key);
        Lifecycle.State currentState = lifecycle.getCurrentState();
        if (currentState == Lifecycle.State.INITIALIZED || currentState.isAtLeast(Lifecycle.State.STARTED)) {
            savedStateRegistry.A02(OnRecreation.class);
            return savedStateHandleController;
        }
        lifecycle.addObserver(new C54192Qy0(lifecycle, savedStateRegistry, 0));
        return savedStateHandleController;
    }
}
