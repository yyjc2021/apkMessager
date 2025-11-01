package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4RM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4RM extends AbstractC52758Pst {
    public C4U9 A00;
    public Object A01;
    public Map A02;

    @Override // p000X.AbstractC52758Pst
    public void A00(Object obj, Object obj2) {
        C4U9 c4u9 = this.A00;
        Iterator it = c4u9.A01.iterator();
        Map map = c4u9.A02;
        while (it.hasNext()) {
            C4RM c4rm = (C4RM) it.next();
            if (obj.equals(((AbstractC52758Pst) c4rm).A00._roid.A00.key)) {
                it.remove();
                map.put(c4rm.A01, obj2);
                map.putAll(c4rm.A02);
                return;
            }
            map = c4rm.A02;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Trying to resolve a forward reference with id [");
        sbA0k.append(obj);
        throw AnonymousClass001.A0M("] that wasn't previously seen as unresolved.", sbA0k);
    }
}
