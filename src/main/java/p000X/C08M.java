package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.08M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C08M extends ViewModel {
    public static final ViewModelProvider.Factory A06 = new ViewModelProvider.Factory() { // from class: X.08N
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
            return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls) {
            return new C08M(true);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
        }
    };
    public final boolean A05;
    public final HashMap A03 = new HashMap();
    public final HashMap A02 = new HashMap();
    public final HashMap A04 = new HashMap();
    public boolean A00 = false;
    public boolean A01 = false;

    public void A09(String str) {
        A01(str, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C08M c08m = (C08M) obj;
                if (!this.A03.equals(c08m.A03) || !this.A02.equals(c08m.A02) || !this.A04.equals(c08m.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A00 = true;
    }

    public static C08M A00(ViewModelStore viewModelStore) {
        return (C08M) new ViewModelProvider(viewModelStore, A06).get(C08M.class);
    }

    private void A01(String str, boolean z) {
        HashMap map = this.A02;
        C08M c08m = (C08M) map.get(str);
        if (c08m != null) {
            if (z) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.addAll(c08m.A02.keySet());
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    c08m.A01(AnonymousClass001.A0h(it), true);
                }
            }
            c08m.A00 = true;
            map.remove(str);
        }
        HashMap map2 = this.A04;
        ViewModelStore viewModelStore = (ViewModelStore) map2.get(str);
        if (viewModelStore != null) {
            viewModelStore.clear();
            map2.remove(str);
        }
    }

    public Fragment A02(String str) {
        return (Fragment) this.A03.get(str);
    }

    public C08M A03(Fragment fragment) {
        HashMap map = this.A02;
        C08M c08m = (C08M) map.get(fragment.mWho);
        if (c08m != null) {
            return c08m;
        }
        C08M c08m2 = new C08M(this.A05);
        map.put(fragment.mWho, c08m2);
        return c08m2;
    }

    public ViewModelStore A04(Fragment fragment) {
        HashMap map = this.A04;
        ViewModelStore viewModelStore = (ViewModelStore) map.get(fragment.mWho);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        map.put(fragment.mWho, viewModelStore2);
        return viewModelStore2;
    }

    public ArrayList A05() {
        return new ArrayList(this.A03.values());
    }

    @NeverInline
    public void A06(Fragment fragment) {
        if (this.A01) {
            return;
        }
        HashMap map = this.A03;
        if (map.containsKey(fragment.mWho)) {
            return;
        }
        map.put(fragment.mWho, fragment);
    }

    @NeverInline
    public void A07(Fragment fragment) {
        if (this.A01) {
            return;
        }
        this.A03.remove(fragment.mWho);
    }

    public void A08(Fragment fragment, boolean z) {
        A01(fragment.mWho, z);
    }

    public boolean A0B() {
        return this.A00;
    }

    @NeverInline
    public boolean A0C(Fragment fragment) {
        if (this.A03.containsKey(fragment.mWho) && this.A05) {
            return this.A00;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, this.A03.hashCode() * 31) + this.A04.hashCode();
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("FragmentManagerViewModel{");
        sbA0o.append(Integer.toHexString(System.identityHashCode(this)));
        sbA0o.append("} Fragments (");
        Iterator itA11 = AnonymousClass001.A11(this.A03);
        while (itA11.hasNext()) {
            sbA0o.append(itA11.next());
            if (itA11.hasNext()) {
                sbA0o.append(", ");
            }
        }
        sbA0o.append(") Child Non Config (");
        Iterator it = this.A02.keySet().iterator();
        while (it.hasNext()) {
            sbA0o.append(AnonymousClass001.A0h(it));
            if (it.hasNext()) {
                sbA0o.append(", ");
            }
        }
        sbA0o.append(") ViewModelStores (");
        Iterator it2 = this.A04.keySet().iterator();
        while (it2.hasNext()) {
            sbA0o.append(AnonymousClass001.A0h(it2));
            if (it2.hasNext()) {
                sbA0o.append(", ");
            }
        }
        return AnonymousClass001.A0g(sbA0o, ')');
    }

    public C08M(boolean z) {
        this.A05 = z;
    }

    public void A0A(boolean z) {
        this.A01 = z;
    }
}
