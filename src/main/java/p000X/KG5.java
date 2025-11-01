package p000X;

import android.content.Context;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KG5 implements InterfaceC90334Jk {
    public static final KG5 A00 = new KG5();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C37234Hkz c37234Hkz = new C37234Hkz(context);
        c37234Hkz.A02 = new C36995Hgk(new PointF(0.5f, 0.5f), 0.5f);
        c37234Hkz.A01 = (int) (30.0f * 1.7777778f);
        C066307b c066307b = new C066307b(0, 30);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c066307b.iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            C066307b c066307b2 = new C066307b(0, c37234Hkz.A01);
            ArrayList arrayListA1S = AnonymousClass177.A1S(c066307b2);
            Iterator it2 = c066307b2.iterator();
            while (it2.hasNext()) {
                AbstractC22356AkH.A1V(Integer.valueOf(iA03), Integer.valueOf(AbstractC22352AkD.A03(it2)), arrayListA1S);
            }
            AbstractC11850Vz.A05(arrayListA1S, arrayListA0t);
        }
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
        Iterator it3 = arrayListA0t.iterator();
        while (it3.hasNext()) {
            C03R c03rA12 = AbstractC22353AkE.A12(it3);
            PointF pointFA0X = AbstractC36435HSq.A0X((AbstractC22357AkI.A04(c03rA12) + 1) / 32.0f, (AbstractC22356AkH.A04(c03rA12) + 1) / (c37234Hkz.A01 + 2));
            int iA06 = AbstractC08010Dg.A01.A06(0, 100);
            J3L j3l = new J3L();
            j3l.A01 = pointFA0X;
            j3l.A00 = iA06;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1S2.add(j3l);
        }
        c37234Hkz.A03 = arrayListA1S2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37234Hkz;
    }
}
