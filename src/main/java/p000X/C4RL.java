package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4RL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4RL extends AbstractC52758Pst {
    public C92194Ss A00;
    public List A01;

    @Override // p000X.AbstractC52758Pst
    public void A00(Object obj, Object obj2) {
        C92194Ss c92194Ss = this.A00;
        Iterator it = c92194Ss.A02.iterator();
        Collection collection = c92194Ss.A01;
        while (it.hasNext()) {
            C4RL c4rl = (C4RL) it.next();
            if (obj.equals(((AbstractC52758Pst) c4rl).A00._roid.A00.key)) {
                it.remove();
                collection.add(obj2);
                collection.addAll(c4rl.A01);
                return;
            }
            collection = c4rl.A01;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Trying to resolve a forward reference with id [");
        sbA0k.append(obj);
        throw AnonymousClass001.A0M("] that wasn't previously seen as unresolved.", sbA0k);
    }
}
