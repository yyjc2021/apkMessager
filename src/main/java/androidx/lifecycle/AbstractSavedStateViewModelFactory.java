package androidx.lifecycle;

import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.SavedStateRegistry;
import kotlin.Deprecated;
import p000X.AbstractC63202tV;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C24750yX;
import p000X.InterfaceC09800Mt;

@Deprecated(message = "Use `viewModelFactory` or implement `ViewModelProvider.Factory`, combined with `CreationExtras.createSavedStateHandle()`.")
/* loaded from: classes10.dex */
public abstract class AbstractSavedStateViewModelFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
    public Lifecycle lifecycle;
    public SavedStateRegistry savedStateRegistry;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw AnonymousClass001.A0L(C18M.A00(291));
        }
        if (this.lifecycle == null) {
            throw AnonymousClass001.A0q("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
        C24750yX.A0F(savedStateRegistry);
        Lifecycle lifecycle = this.lifecycle;
        C24750yX.A0F(lifecycle);
        SavedStateHandleController savedStateHandleControllerCreate = LegacySavedStateHandleController.create(savedStateRegistry, lifecycle, canonicalName, null);
        ViewModel viewModelCreate = create(canonicalName, cls, savedStateHandleControllerCreate.handle);
        viewModelCreate.addCloseable("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerCreate);
        return viewModelCreate;
    }

    public abstract ViewModel create(String str, Class cls, SavedStateHandle savedStateHandle);

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    public void onRequery(ViewModel viewModel) {
        C24750yX.A0G(viewModel, 0);
        SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
        if (savedStateRegistry != null) {
            Lifecycle lifecycle = this.lifecycle;
            C24750yX.A0F(lifecycle);
            LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry, lifecycle);
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        C24750yX.A0I(cls, abstractC63202tV);
        String str = (String) abstractC63202tV.A00(ViewModelProvider.NewInstanceFactory.VIEW_MODEL_KEY);
        if (str != null) {
            SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
            if (savedStateRegistry != null) {
                Lifecycle lifecycle = this.lifecycle;
                C24750yX.A0F(lifecycle);
                SavedStateHandleController savedStateHandleControllerCreate = LegacySavedStateHandleController.create(savedStateRegistry, lifecycle, str, null);
                ViewModel viewModelCreate = create(str, cls, savedStateHandleControllerCreate.handle);
                viewModelCreate.addCloseable("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerCreate);
                return viewModelCreate;
            }
            return create(str, cls, SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV));
        }
        throw AnonymousClass001.A0P("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }
}
