package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC071909t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C03R;
import p000X.C0K4;
import p000X.C0RI;
import p000X.C24750yX;
import p000X.C62722sg;

/* loaded from: classes2.dex */
public final class SavedStateHandlesProvider implements C0RI {
    public boolean restored;
    public Bundle restoredState;
    public final SavedStateRegistry savedStateRegistry;
    public final C0K4 viewModel$delegate;

    public SavedStateHandlesProvider(SavedStateRegistry savedStateRegistry, ViewModelStoreOwner viewModelStoreOwner) {
        C24750yX.A0G(savedStateRegistry, 1);
        C24750yX.A0G(viewModelStoreOwner, 2);
        this.savedStateRegistry = savedStateRegistry;
        this.viewModel$delegate = AnonymousClass016.A01(new C62722sg(viewModelStoreOwner, 0));
    }

    public final void performRestore() {
        if (this.restored) {
            return;
        }
        Bundle bundleA00 = this.savedStateRegistry.A00("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleA002 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
        C24750yX.A0G(bundleA002, 0);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            bundleA002.putAll(bundle);
        }
        if (bundleA00 != null) {
            bundleA002.putAll(bundleA00);
        }
        this.restoredState = bundleA002;
        this.restored = true;
        this.viewModel$delegate.getValue();
    }

    @Override // p000X.C0RI
    public Bundle saveState() {
        Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
        C24750yX.A0G(bundleA00, 0);
        Bundle bundle = this.restoredState;
        if (bundle != null) {
            bundleA00.putAll(bundle);
        }
        Iterator it = ((SavedStateHandlesVM) this.viewModel$delegate.getValue()).handles.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Bundle bundleSaveState = ((SavedStateHandle) entryA13.getValue()).impl.A00.saveState();
            C24750yX.A0G(bundleSaveState, 0);
            if (!bundleSaveState.isEmpty()) {
                C24750yX.A0G(strA0j, 1);
                bundleA00.putBundle(strA0j, bundleSaveState);
            }
        }
        this.restored = false;
        return bundleA00;
    }
}
