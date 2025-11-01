package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Osq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51414Osq extends ViewModel implements InterfaceC55523Rjo {
    public final Map A00 = C18N.A10();

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        Map map = this.A00;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((ViewModelStore) itA0u.next()).clear();
        }
        map.clear();
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("NavControllerViewModel{");
        sbA0o.append(AbstractC17850l8.A00(System.identityHashCode(this)));
        sbA0o.append("} ViewModelStores (");
        Iterator itA0v = C18O.A0v(this.A00);
        while (itA0v.hasNext()) {
            sbA0o.append(AnonymousClass001.A0h(itA0v));
            if (itA0v.hasNext()) {
                AnonymousClass001.A1G(sbA0o);
            }
        }
        String strA0o = C18P.A0o(sbA0o);
        C24750yX.A0C(strA0o);
        return strA0o;
    }
}
