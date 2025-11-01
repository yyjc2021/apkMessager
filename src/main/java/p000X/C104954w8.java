package p000X;

import android.content.Context;
import android.view.ViewManager;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.4w8 */
/* loaded from: classes4.dex */
public final class C104954w8 {
    public WeakReference A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Set A06;
    public final SortedMap A07;
    public final Context A08;

    public C104954w8() {
        Context contextA0D = C18N.A0D();
        this.A08 = contextA0D;
        this.A05 = C27791Ba.A00(contextA0D, 131208);
        this.A01 = C18N.A0D();
        this.A03 = C273318u.A00(16396);
        this.A04 = C273518x.A00(66007);
        this.A02 = C18N.A0L();
        Set setA0A = AbstractC272018e.A0A(374);
        C24750yX.A0C(setA0A);
        this.A06 = setA0A;
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 0);
        this.A07 = new TreeMap(c08540FuA0E);
    }

    public static final void A00(C104954w8 c104954w8) {
        WeakReference weakReference = c104954w8.A00;
        if (weakReference == null || weakReference.get() == null) {
            M0d m0d = new M0d(c104954w8.A01, null, 0);
            C08540Fu c08540FuA0E = C05A.A0E();
            C24750yX.A0G(c08540FuA0E, 0);
            m0d.A00 = new TreeMap(c08540FuA0E);
            m0d.setOrientation(1);
            M0d.A00(m0d);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 24, -3);
            layoutParams.gravity = 8388661;
            ((ViewManager) C273418w.A0D(c104954w8.A05)).addView(m0d, layoutParams);
            c104954w8.A00 = AbstractC93734aB.A1C(m0d);
        }
    }

    public final void A01(C23943BRu c23943BRu) {
        C24750yX.A0G(c23943BRu, 0);
        SortedMap sortedMap = this.A07;
        String str = c23943BRu.A02;
        Object obj = sortedMap.get(str);
        if (obj == null) {
            obj = "";
        }
        sortedMap.put(str, obj);
        AbstractC93754aD.A0I(this.A03).post(new OB3(this, c23943BRu));
    }
}
