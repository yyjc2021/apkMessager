package p000X;

import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.52j */
/* loaded from: classes4.dex */
public final class C1073252j implements Iterable {
    public final List A00;
    public final Set A01;

    public C1073252j() {
        ArrayList arrayList = new ArrayList(3);
        this.A00 = arrayList;
        Set setA0B = AbstractC272018e.A0B(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 109);
        this.A01 = setA0B;
        Object objA01 = C272118f.A01(49246);
        Object objA012 = C272118f.A01(49247);
        Object objA013 = C272118f.A01(49248);
        arrayList.add(objA01);
        arrayList.add(objA012);
        arrayList.add(objA013);
        Iterator it = setA0B.iterator();
        while (it.hasNext()) {
            this.A00.add(it.next());
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.A00.iterator();
    }
}
