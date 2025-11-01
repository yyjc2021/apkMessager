package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class RZN implements InterfaceC55772Rp7 {
    public List A00;

    @Override // p000X.InterfaceC55772Rp7
    public boolean test(Object obj) {
        List list = this.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC55772Rp7) it.next()).test(obj)) {
                    return false;
                }
            }
        }
        return true;
    }
}
