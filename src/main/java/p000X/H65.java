package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class H65 implements HOV {
    public Iterable A00;

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        Iterable iterable = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05((Iterable) ((HOV) it.next()).A4k(obj, obj2), arrayListA0t);
        }
        return arrayListA0t;
    }
}
