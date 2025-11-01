package androidx.lifecycle;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC63202tV;
import p000X.AbstractC93764aE;
import p000X.C0K4;
import p000X.C33781cl;
import p000X.InterfaceC09800Mt;

/* loaded from: classes6.dex */
public final class ViewModelLazy implements C0K4 {
    public ViewModel cached;
    public final Function0 extrasProducer;
    public final Function0 factoryProducer;
    public final Function0 storeProducer;
    public final InterfaceC09800Mt viewModelClass;

    public ViewModelLazy(InterfaceC09800Mt interfaceC09800Mt, Function0 function0, Function0 function02, Function0 function03) {
        this.viewModelClass = interfaceC09800Mt;
        this.storeProducer = function0;
        this.factoryProducer = function02;
        this.extrasProducer = function03;
    }

    @Override // p000X.C0K4
    public /* bridge */ /* synthetic */ Object getValue() {
        ViewModel viewModel = this.cached;
        if (viewModel != null) {
            return viewModel;
        }
        ViewModelStore viewModelStore = (ViewModelStore) this.storeProducer.invoke();
        ViewModelProvider.Factory factory = (ViewModelProvider.Factory) this.factoryProducer.invoke();
        AbstractC63202tV abstractC63202tV = (AbstractC63202tV) this.extrasProducer.invoke();
        AbstractC93764aE.A13(viewModelStore, factory, abstractC63202tV);
        ViewModel viewModelA00 = ViewModelProvider.A00(new C33781cl(viewModelStore, factory, abstractC63202tV), this.viewModelClass);
        this.cached = viewModelA00;
        return viewModelA00;
    }

    @Override // p000X.C0K4
    public boolean isInitialized() {
        return this.cached != null;
    }
}
