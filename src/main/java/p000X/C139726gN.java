package p000X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6gN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139726gN {
    public static final C139726gN A01 = new C139726gN();
    public final Set A00 = new HashSet();

    public void A00(C131986Jb c131986Jb) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C139726gN) it.next()).A00(c131986Jb);
        }
    }

    public void A01(C131986Jb c131986Jb, long j) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C139726gN) it.next()).A01(c131986Jb, j);
        }
    }
}
