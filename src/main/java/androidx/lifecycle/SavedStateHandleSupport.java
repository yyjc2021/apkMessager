package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelProvider;
import java.util.Arrays;
import p000X.AbstractC071909t;
import p000X.AbstractC22351AkC;
import p000X.AbstractC63202tV;
import p000X.AnonymousClass001;
import p000X.AnonymousClass494;
import p000X.C03R;
import p000X.C08O;
import p000X.C0RI;
import p000X.C24750yX;
import p000X.C33771ck;
import p000X.C62782sm;
import p000X.InterfaceC09720Mh;
import p000X.InterfaceC09800Mt;

/* loaded from: classes2.dex */
public abstract class SavedStateHandleSupport {
    public static final AnonymousClass494 SAVED_STATE_REGISTRY_OWNER_KEY = new C62782sm(0);
    public static final AnonymousClass494 VIEW_MODEL_STORE_OWNER_KEY = new C62782sm(1);
    public static final AnonymousClass494 DEFAULT_ARGS_KEY = new C62782sm(2);

    public static final SavedStateHandle createSavedStateHandle(AbstractC63202tV abstractC63202tV) {
        SavedStateHandlesProvider savedStateHandlesProvider;
        InterfaceC09720Mh interfaceC09720Mh = (InterfaceC09720Mh) abstractC63202tV.A00(SAVED_STATE_REGISTRY_OWNER_KEY);
        if (interfaceC09720Mh == null) {
            throw AnonymousClass001.A0L("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) abstractC63202tV.A00(VIEW_MODEL_STORE_OWNER_KEY);
        if (viewModelStoreOwner == null) {
            throw AnonymousClass001.A0L("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC63202tV.A00(DEFAULT_ARGS_KEY);
        String str = (String) abstractC63202tV.A00(ViewModelProvider.VIEW_MODEL_KEY);
        if (str == null) {
            throw AnonymousClass001.A0L("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        C0RI c0riA01 = interfaceC09720Mh.getSavedStateRegistry().A01.A01();
        if (!(c0riA01 instanceof SavedStateHandlesProvider) || (savedStateHandlesProvider = (SavedStateHandlesProvider) c0riA01) == null) {
            throw AnonymousClass001.A0P("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        SavedStateHandlesVM savedStateHandlesVM = getSavedStateHandlesVM(viewModelStoreOwner);
        SavedStateHandle savedStateHandle = (SavedStateHandle) savedStateHandlesVM.handles.get(str);
        if (savedStateHandle != null) {
            return savedStateHandle;
        }
        SavedStateHandle.Companion companion = SavedStateHandle.Companion;
        savedStateHandlesProvider.performRestore();
        Bundle bundle2 = savedStateHandlesProvider.restoredState;
        Bundle bundle3 = null;
        if (bundle2 != null && bundle2.containsKey(str)) {
            Bundle bundle4 = bundle2.getBundle(str);
            if (bundle4 == null) {
                bundle4 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
                C24750yX.A0G(bundle4, 0);
            }
            bundle2.remove(str);
            if (bundle2.isEmpty()) {
                savedStateHandlesProvider.restoredState = null;
            }
            bundle3 = bundle4;
        }
        SavedStateHandle savedStateHandleCreateHandle = companion.createHandle(bundle3, bundle);
        savedStateHandlesVM.handles.put(str, savedStateHandleCreateHandle);
        return savedStateHandleCreateHandle;
    }

    public static final void enableSavedStateHandles(InterfaceC09720Mh interfaceC09720Mh) {
        C24750yX.A0G(interfaceC09720Mh, 0);
        Lifecycle.State currentState = interfaceC09720Mh.getLifecycle().getCurrentState();
        if (currentState != Lifecycle.State.INITIALIZED && currentState != Lifecycle.State.CREATED) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        if (interfaceC09720Mh.getSavedStateRegistry().A01.A01() == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(interfaceC09720Mh.getSavedStateRegistry(), (ViewModelStoreOwner) interfaceC09720Mh);
            interfaceC09720Mh.getSavedStateRegistry().A01(savedStateHandlesProvider, "androidx.lifecycle.internal.SavedStateHandlesProvider");
            interfaceC09720Mh.getLifecycle().addObserver(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    public static final SavedStateHandlesVM getSavedStateHandlesVM(ViewModelStoreOwner viewModelStoreOwner) {
        C24750yX.A0G(viewModelStoreOwner, 0);
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(Class cls) {
                throw AnonymousClass001.A0q(AbstractC22351AkC.A00(47));
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
                C24750yX.A0G(cls, 1);
                return create(cls);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
                return new SavedStateHandlesVM();
            }
        };
        AbstractC63202tV defaultViewModelCreationExtras = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) viewModelStoreOwner).getDefaultViewModelCreationExtras() : C33771ck.A00;
        C24750yX.A0G(defaultViewModelCreationExtras, 2);
        return (SavedStateHandlesVM) new ViewModelProvider(viewModelStoreOwner.getViewModelStore(), factory, defaultViewModelCreationExtras).impl.A00("androidx.lifecycle.internal.SavedStateHandlesVM", new C08O(SavedStateHandlesVM.class));
    }
}
