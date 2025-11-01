package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;

/* renamed from: X.1cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33781cl {
    public final ViewModelProvider.Factory A00;
    public final ViewModelStore A01;
    public final AbstractC63202tV A02;
    public final C33791cm A03 = new C33791cm();

    public C33781cl(ViewModelStore viewModelStore, ViewModelProvider.Factory factory, AbstractC63202tV abstractC63202tV) {
        this.A01 = viewModelStore;
        this.A00 = factory;
        this.A02 = abstractC63202tV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.ViewModelProvider$Factory] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.1cq, X.2tV] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.2tV] */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.lifecycle.ViewModel] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Mt] */
    public final ViewModel A00(String str, InterfaceC09800Mt interfaceC09800Mt) {
        ViewModel viewModelCreate;
        ViewModel viewModel;
        C24750yX.A0G(str, 1);
        synchronized (this.A03) {
            ViewModelStore viewModelStore = this.A01;
            ViewModel viewModel2 = (ViewModel) viewModelStore.map.get(str);
            if (interfaceC09800Mt.BYW(viewModel2)) {
                Object obj = this.A00;
                if (obj instanceof ViewModelProvider.OnRequeryFactory) {
                    C24750yX.A0F(viewModel2);
                    ((ViewModelProvider.OnRequeryFactory) obj).onRequery(viewModel2);
                }
                C24750yX.A0K(viewModel2, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                viewModel = viewModel2;
            } else {
                ?? c33831cq = new C33831cq(this.A02);
                c33831cq.A01(ViewModelProvider.VIEW_MODEL_KEY, str);
                ?? r1 = this.A00;
                try {
                    try {
                        c33831cq = r1.create(interfaceC09800Mt, c33831cq);
                        viewModelCreate = c33831cq;
                    } catch (AbstractMethodError unused) {
                        viewModelCreate = r1.create(AbstractC069308o.A00(interfaceC09800Mt), c33831cq);
                    }
                } catch (AbstractMethodError unused2) {
                    viewModelCreate = r1.create(AbstractC069308o.A00(interfaceC09800Mt));
                }
                C24750yX.A0G(viewModelCreate, 1);
                ViewModel viewModel3 = (ViewModel) viewModelStore.map.put(str, viewModelCreate);
                viewModel = viewModelCreate;
                if (viewModel3 != null) {
                    viewModel3.clear$lifecycle_viewmodel_release();
                    viewModel = viewModelCreate;
                }
            }
        }
        return viewModel;
    }
}
