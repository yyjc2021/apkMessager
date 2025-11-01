package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30521Of {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public final C4EK A01;

    public C30521Of(C4EK c4ek) {
        this.A01 = c4ek;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        r4 = new p000X.C30541Oi(new java.util.ArrayList(), r3.A00);
        r10.add(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C30521Of c30521Of, String str, List list) {
        Object c30541Oi;
        C1OU c1ouAxs = c30521Of.A01.Axs(str);
        if (c1ouAxs != null) {
            C1OT[] c1otArr = c1ouAxs.A00;
            int length = c1otArr.length;
            for (int i = 0; i < length; i++) {
                C1OT c1ot = c1otArr[i];
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    c30541Oi = it.next();
                    if (((C30541Oi) c30541Oi).A00 == c1ot.A00) {
                        if (c30541Oi == null) {
                            break;
                        }
                    }
                }
                Iterator it2 = c1ot.A01.iterator();
                while (it2.hasNext()) {
                    int i2 = ((C1OS) it2.next()).A00;
                    List list2 = ((C30541Oi) c30541Oi).A01;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            if (((C30551Oj) it3.next()).A00 == i2) {
                                break;
                            }
                        }
                    }
                    list2.add(new C30551Oj(i2, str));
                }
            }
        }
    }
}
