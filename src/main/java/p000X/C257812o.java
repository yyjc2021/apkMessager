package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.12o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C257812o implements InterfaceC257712n {
    public final Set A00 = AnonymousClass001.A0x();

    @Override // p000X.InterfaceC257712n
    public boolean D7O(Map map) {
        Iterator it = this.A00.iterator();
        boolean zD7O = true;
        while (it.hasNext()) {
            zD7O &= ((InterfaceC257712n) it.next()).D7O(map);
        }
        return zD7O;
    }
}
