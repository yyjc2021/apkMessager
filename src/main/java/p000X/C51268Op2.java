package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Op2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51268Op2 {
    public final Op1 A00;
    public final String A01;

    public C51268Op2(Op1 op1, String str) {
        this.A00 = op1;
        this.A01 = str;
    }

    public List A00() {
        List list = this.A00.A07;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC50866Og1.A1V(arrayListA1R, it);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = arrayListA1R.iterator();
        while (it2.hasNext()) {
            AbstractC11850Vz.A05(((C184658mL) it2.next()).A06, arrayListA0t);
        }
        return AbstractC53011Pxo.A00(arrayListA0t, C55338Rfo.A00);
    }
}
