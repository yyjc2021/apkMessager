package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.List;
import p000X.AbstractC069308o;
import p000X.AbstractC63202tV;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C24750yX;
import p000X.InterfaceC09720Mh;
import p000X.InterfaceC09800Mt;

/* loaded from: classes10.dex */
public final class SavedStateViewModelFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
    public Application application;
    public Bundle defaultArgs;
    public final ViewModelProvider.Factory factory;
    public Lifecycle lifecycle;
    public SavedStateRegistry savedStateRegistry;

    public SavedStateViewModelFactory(Application application, InterfaceC09720Mh interfaceC09720Mh, Bundle bundle) {
        ViewModelProvider.AndroidViewModelFactory androidViewModelFactory;
        C24750yX.A0G(interfaceC09720Mh, 2);
        this.savedStateRegistry = interfaceC09720Mh.getSavedStateRegistry();
        this.lifecycle = interfaceC09720Mh.getLifecycle();
        this.defaultArgs = bundle;
        this.application = application;
        if (application != null) {
            androidViewModelFactory = ViewModelProvider.AndroidViewModelFactory._instance;
            if (androidViewModelFactory == null) {
                androidViewModelFactory = new ViewModelProvider.AndroidViewModelFactory(application);
                ViewModelProvider.AndroidViewModelFactory._instance = androidViewModelFactory;
            }
            C24750yX.A0F(androidViewModelFactory);
        } else {
            androidViewModelFactory = new ViewModelProvider.AndroidViewModelFactory();
        }
        this.factory = androidViewModelFactory;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return create(canonicalName, cls);
        }
        throw AnonymousClass001.A0L(C18M.A00(291));
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    public void onRequery(ViewModel viewModel) {
        C24750yX.A0G(viewModel, 0);
        if (this.lifecycle != null) {
            SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
            C24750yX.A0F(savedStateRegistry);
            Lifecycle lifecycle = this.lifecycle;
            C24750yX.A0F(lifecycle);
            LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry, lifecycle);
        }
    }

    public SavedStateViewModelFactory() {
        this.factory = new ViewModelProvider.AndroidViewModelFactory();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        C24750yX.A0I(interfaceC09800Mt, abstractC63202tV);
        return create(AbstractC069308o.A00(interfaceC09800Mt), abstractC63202tV);
    }

    public final ViewModel create(String str, Class cls) {
        List list;
        Object[] objArr;
        Application application;
        Lifecycle lifecycle = this.lifecycle;
        if (lifecycle != null) {
            boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
            if (zIsAssignableFrom && this.application != null) {
                list = SavedStateViewModelFactory_androidKt.ANDROID_VIEWMODEL_SIGNATURE;
            } else {
                list = SavedStateViewModelFactory_androidKt.VIEWMODEL_SIGNATURE;
            }
            Constructor constructorFindMatchingConstructor = SavedStateViewModelFactory_androidKt.findMatchingConstructor(cls, list);
            if (constructorFindMatchingConstructor == null) {
                if (this.application != null) {
                    return this.factory.create(cls);
                }
                ViewModelProvider.NewInstanceFactory newInstanceFactory = ViewModelProvider.NewInstanceFactory._instance;
                if (newInstanceFactory == null) {
                    newInstanceFactory = new ViewModelProvider.NewInstanceFactory();
                    ViewModelProvider.NewInstanceFactory._instance = newInstanceFactory;
                }
                C24750yX.A0F(newInstanceFactory);
                return newInstanceFactory.create(cls);
            }
            SavedStateRegistry savedStateRegistry = this.savedStateRegistry;
            C24750yX.A0F(savedStateRegistry);
            SavedStateHandleController savedStateHandleControllerCreate = LegacySavedStateHandleController.create(savedStateRegistry, lifecycle, str, this.defaultArgs);
            if (zIsAssignableFrom && (application = this.application) != null) {
                objArr = new Object[]{application, savedStateHandleControllerCreate.handle};
            } else {
                objArr = new Object[]{savedStateHandleControllerCreate.handle};
            }
            ViewModel viewModelNewInstance = SavedStateViewModelFactory_androidKt.newInstance(cls, constructorFindMatchingConstructor, objArr);
            viewModelNewInstance.addCloseable("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerCreate);
            return viewModelNewInstance;
        }
        throw AnonymousClass001.A0q("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        List list;
        Object[] objArr;
        C24750yX.A0I(cls, abstractC63202tV);
        String str = (String) abstractC63202tV.A00(ViewModelProvider.VIEW_MODEL_KEY);
        if (str != null) {
            if (abstractC63202tV.A00(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY) != null && abstractC63202tV.A00(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY) != null) {
                Object objA00 = abstractC63202tV.A00(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY);
                boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
                if (zIsAssignableFrom && objA00 != null) {
                    list = SavedStateViewModelFactory_androidKt.ANDROID_VIEWMODEL_SIGNATURE;
                } else {
                    list = SavedStateViewModelFactory_androidKt.VIEWMODEL_SIGNATURE;
                }
                Constructor constructorFindMatchingConstructor = SavedStateViewModelFactory_androidKt.findMatchingConstructor(cls, list);
                if (constructorFindMatchingConstructor == null) {
                    return this.factory.create(cls, abstractC63202tV);
                }
                if (zIsAssignableFrom && objA00 != null) {
                    objArr = new Object[]{objA00, SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV)};
                } else {
                    objArr = new Object[]{SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV)};
                }
                return SavedStateViewModelFactory_androidKt.newInstance(cls, constructorFindMatchingConstructor, objArr);
            }
            if (this.lifecycle != null) {
                return create(str, cls);
            }
            throw AnonymousClass001.A0P("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw AnonymousClass001.A0P("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }
}
