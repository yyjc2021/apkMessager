package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HP {
    public final long A00;
    public final String A01;
    public final List A02 = new ArrayList();
    public final List A03;

    public C0HP(String str, List list) {
        this.A03 = list;
        Collections.sort(list, new Comparator() { // from class: X.0in
            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                return (((C0HO) obj).A03 > ((C0HO) obj2).A03 ? 1 : (((C0HO) obj).A03 == ((C0HO) obj2).A03 ? 0 : -1));
            }
        });
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((C0HO) it.next()).A02;
        }
        this.A01 = str;
        this.A00 = j;
    }
}
