package p000X;

import java.util.TreeSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114855ai {
    public final int A00;
    public final TreeSet A01;
    public final Function1 A02;

    public C114855ai(Function1 function1, int i) {
        this.A00 = i;
        this.A02 = function1;
        this.A01 = new TreeSet(new C187428rm(new C187428rm(function1, 10), 11));
    }

    public final void A00(C114895am c114895am) {
        C24750yX.A0G(c114895am, 0);
        TreeSet treeSet = this.A01;
        int size = treeSet.size();
        int i = this.A00;
        if (size >= i) {
            Function1 function1 = this.A02;
            long jA07 = AnonymousClass001.A07(function1.invoke(c114895am));
            Object objLast = treeSet.last();
            C24750yX.A0C(objLast);
            if (jA07 <= AnonymousClass001.A07(function1.invoke(objLast))) {
                return;
            }
        }
        treeSet.add(c114895am);
        while (treeSet.size() > i) {
            treeSet.pollLast();
        }
    }
}
