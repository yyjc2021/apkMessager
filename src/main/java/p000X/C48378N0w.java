package p000X;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: X.N0w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48378N0w {
    public WeakReference A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Set A06;
    public final SortedMap A07;
    public final Context A08;

    public C48378N0w() {
        Set setA0A = AbstractC272018e.A0A(98);
        C24750yX.A0C(setA0A);
        this.A06 = setA0A;
        Context contextA0D = C18N.A0D();
        this.A08 = contextA0D;
        this.A05 = C27791Ba.A00(contextA0D, 131208);
        this.A01 = C18N.A0D();
        this.A03 = C273318u.A00(16396);
        this.A04 = C273518x.A00(131159);
        this.A02 = C18N.A0L();
        this.A07 = new TreeMap();
        C1BN.A09();
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            for (C61662qv c61662qv : ((C1KE) it.next()).A00()) {
                int iA05 = C18N.A05(C273418w.A0B(this.A02), AbstractC48601NBr.A00(c61662qv));
                if (iA05 > 0) {
                    this.A07.put(c61662qv.A02, Integer.valueOf(iA05));
                }
            }
        }
    }

    public final void A00() {
        AbstractC93754aD.A0I(this.A03).post(new RunnableC49994O7o(this));
    }
}
