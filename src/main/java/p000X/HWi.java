package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HWi {
    public final Map A00;
    public final Map A01;
    public final Map A02;

    public HWi(List list) {
        this.A01 = C18N.A10();
        this.A02 = AnonymousClass001.A0w();
        this.A00 = AnonymousClass001.A0w();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            C24750yX.A0G(null, 0);
            throw C0RU.createAndThrow();
        }
    }

    public HWi() {
        this(C17700kr.A00);
    }
}
