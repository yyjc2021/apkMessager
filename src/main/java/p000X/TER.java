package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class TER {
    public final CopyOnWriteArrayList A00 = new CopyOnWriteArrayList();

    @NeverInline
    public TER() {
    }

    public void A00(InterfaceC161807hi interfaceC161807hi) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A00;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Sg5 sg5 = (Sg5) it.next();
            if (sg5.A01 == interfaceC161807hi) {
                sg5.A02 = true;
                copyOnWriteArrayList.remove(sg5);
            }
        }
    }
}
