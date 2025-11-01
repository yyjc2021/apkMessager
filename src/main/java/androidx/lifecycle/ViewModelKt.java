package androidx.lifecycle;

import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC63382tr;
import p000X.C0AR;
import p000X.C140976ib;
import p000X.C24750yX;
import p000X.C25040zi;
import p000X.C33791cm;
import p000X.C42451tj;
import p000X.C42651u4;
import p000X.C4D0;
import p000X.InterfaceC09530Lf;

/* loaded from: classes4.dex */
public abstract class ViewModelKt {
    public static final C33791cm VIEW_MODEL_SCOPE_LOCK = new C33791cm();

    public static final C4D0 getViewModelScope(ViewModel viewModel) {
        C140976ib c140976ib;
        InterfaceC09530Lf interfaceC09530Lf;
        C24750yX.A0G(viewModel, 0);
        synchronized (VIEW_MODEL_SCOPE_LOCK) {
            c140976ib = (C140976ib) viewModel.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c140976ib == null) {
                try {
                    AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                    interfaceC09530Lf = ((C42651u4) AbstractC42631u1.A00).A01;
                } catch (C25040zi | IllegalStateException unused) {
                    interfaceC09530Lf = C0AR.A00;
                }
                c140976ib = new C140976ib(interfaceC09530Lf.plus(new C42451tj(null)));
                viewModel.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c140976ib);
            }
        }
        return c140976ib;
    }
}
