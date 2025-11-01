package p000X;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1zC */
/* loaded from: classes2.dex */
public class C45441zC {
    public Object A00;
    public final Set A01 = new CopyOnWriteArraySet();

    public C45441zC(Object obj) {
        this.A00 = obj;
    }

    public final void A00(Object obj) {
        Object obj2 = this.A00;
        if (obj2 == obj || C24750yX.areEqual(obj2, obj)) {
            return;
        }
        this.A00 = obj;
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C4JQ) it.next()).CdD(this);
        }
    }
}
