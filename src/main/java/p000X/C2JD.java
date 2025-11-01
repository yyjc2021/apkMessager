package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2JD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JD extends AbstractC64162vT {
    public static final C2JE A01 = new C2JE();
    public final List A00;

    public C2JD(C2JD c2jd, Object obj, Object[] objArr, int i) {
        ArrayList arrayList = new ArrayList(c2jd.A00);
        arrayList.set(i, new C2JF(objArr, obj));
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C24750yX.A0C(listUnmodifiableList);
        this.A00 = listUnmodifiableList;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("KStateContainer(size=", ')', this.A00.size());
    }

    public C2JD(C2JD c2jd, Object obj, Object[] objArr) {
        ArrayList arrayList;
        if (c2jd != null) {
            arrayList = new ArrayList(c2jd.A00.size() + 1);
            arrayList.addAll(c2jd.A00);
        } else {
            arrayList = new ArrayList();
        }
        arrayList.add(new C2JF(objArr, obj));
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C24750yX.A0C(listUnmodifiableList);
        this.A00 = listUnmodifiableList;
    }
}
