package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32641aP {
    public final C34151dS A00;
    public final String A01;

    public C32641aP(C34151dS c34151dS, Set set) {
        this.A01 = A00(set);
        this.A00 = c34151dS;
    }

    public static String A00(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C32901ax c32901ax = (C32901ax) ((C4AT) it.next());
            sb.append(c32901ax.A00);
            sb.append('/');
            sb.append(c32901ax.A01);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
