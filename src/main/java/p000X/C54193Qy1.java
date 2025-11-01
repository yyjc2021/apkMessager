package p000X;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qy1 */
/* loaded from: classes10.dex */
public final class C54193Qy1 implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, InterfaceC09720Mh {
    public Lifecycle.State A00;
    public AbstractC53780Qb1 A01;
    public final Bundle A02;
    public final Bundle A03;
    public final InterfaceC55523Rjo A04;
    public final C52877Pux A05;
    public final C52360Ply A06;
    public final String A07;
    public final C0K4 A08;

    public C54193Qy1(Bundle bundle, Bundle bundle2, Lifecycle.State state, AbstractC53780Qb1 abstractC53780Qb1, InterfaceC55523Rjo interfaceC55523Rjo, C52360Ply c52360Ply, String str) {
        this.A06 = c52360Ply;
        this.A01 = abstractC53780Qb1;
        this.A02 = bundle;
        this.A00 = state;
        this.A04 = interfaceC55523Rjo;
        this.A07 = str;
        this.A03 = bundle2;
        C52877Pux c52877Pux = new C52877Pux();
        c52877Pux.A06 = this;
        c52877Pux.A09 = c52360Ply;
        c52877Pux.A07 = abstractC53780Qb1;
        c52877Pux.A00 = bundle;
        c52877Pux.A02 = state;
        c52877Pux.A08 = interfaceC55523Rjo;
        c52877Pux.A0B = str;
        c52877Pux.A01 = bundle2;
        c52877Pux.A0A = AnonymousClass075.A00(this);
        c52877Pux.A0C = AnonymousClass016.A01(new C51055OjH(0));
        c52877Pux.A04 = new LifecycleRegistry(this);
        c52877Pux.A03 = Lifecycle.State.INITIALIZED;
        c52877Pux.A05 = (SavedStateViewModelFactory) c52877Pux.A0C.getValue();
        c52877Pux.A0D = AnonymousClass016.A01(new C51055OjH(1));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c52877Pux;
        this.A08 = C55043RYg.A00(this, 0);
    }

    public final void A00(Lifecycle.State state) {
        C52877Pux c52877Pux = this.A05;
        c52877Pux.A03 = state;
        c52877Pux.A01();
    }

    public boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj == null || !(obj instanceof C54193Qy1)) {
            return false;
        }
        C54193Qy1 c54193Qy1 = (C54193Qy1) obj;
        if (!C24750yX.areEqual(this.A07, c54193Qy1.A07) || !C24750yX.areEqual(this.A01, c54193Qy1.A01) || !C24750yX.areEqual(getLifecycle(), c54193Qy1.getLifecycle()) || !C24750yX.areEqual(this.A05.A0A.A00, c54193Qy1.A05.A0A.A00)) {
            return false;
        }
        Bundle bundle = this.A02;
        Bundle bundle2 = c54193Qy1.A02;
        if (!C24750yX.areEqual(bundle, bundle2)) {
            if (bundle == null || (setKeySet = bundle.keySet()) == null) {
                return false;
            }
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (!C24750yX.areEqual(bundle.get(strA0h), bundle2 != null ? bundle2.get(strA0h) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public AbstractC63202tV getDefaultViewModelCreationExtras() {
        C52877Pux c52877Pux = this.A05;
        C33831cq c33831cq = new C33831cq(C33771ck.A00);
        AnonymousClass494 anonymousClass494 = SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY;
        C54193Qy1 c54193Qy1 = c52877Pux.A06;
        c33831cq.A01(anonymousClass494, c54193Qy1);
        c33831cq.A01(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, c54193Qy1);
        Bundle bundleA00 = c52877Pux.A00();
        if (bundleA00 != null) {
            c33831cq.A01(SavedStateHandleSupport.DEFAULT_ARGS_KEY, bundleA00);
        }
        C52360Ply c52360Ply = this.A06;
        if (c52360Ply != null) {
            Context context = c52360Ply.A00;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if ((applicationContext instanceof Application) && applicationContext != null) {
                c33831cq.A01(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, applicationContext);
            }
        }
        return c33831cq;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return this.A05.A05;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A05.A04;
    }

    @Override // p000X.InterfaceC09720Mh
    public SavedStateRegistry getSavedStateRegistry() {
        return this.A05.A0A.A00;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        C52877Pux c52877Pux = this.A05;
        if (!c52877Pux.A0E) {
            throw AnonymousClass001.A0P("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (c52877Pux.A04.state == Lifecycle.State.DESTROYED) {
            throw AnonymousClass001.A0P("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        InterfaceC55523Rjo interfaceC55523Rjo = c52877Pux.A08;
        if (interfaceC55523Rjo == null) {
            throw AnonymousClass001.A0P("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        String str = c52877Pux.A0B;
        C24750yX.A0G(str, 0);
        Map map = ((C51414Osq) interfaceC55523Rjo).A00;
        ViewModelStore viewModelStore = (ViewModelStore) map.get(str);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        map.put(str, viewModelStore2);
        return viewModelStore2;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iA07 = C18N.A07(this.A01, AbstractC93734aB.A03(this.A07));
        Bundle bundle = this.A02;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<String> it = setKeySet.iterator();
            while (it.hasNext()) {
                iA07 = (iA07 * 31) + AnonymousClass001.A03(bundle.get(AnonymousClass001.A0h(it)));
            }
        }
        return C18N.A07(this.A05.A0A.A00, AnonymousClass002.A03(getLifecycle(), iA07 * 31));
    }

    public String toString() {
        return this.A05.toString();
    }
}
