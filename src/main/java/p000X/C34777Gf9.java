package p000X;

import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Gf9 */
/* loaded from: classes7.dex */
public final class C34777Gf9 implements InterfaceC162087iA {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        C51J c51j = (C51J) C273418w.A0D(this.A02);
        Boolean bool = c51j.A00;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : ((C1070450z) c51j.A01.get()).A01();
        c51j.A00 = Boolean.valueOf(zBooleanValue);
        if (zBooleanValue) {
            C24750yX.A0C(c51k.A00());
            C51J c51j2 = (C51J) C273418w.A0D(this.A02);
            C28061Ce c28061Ce = C51J.A05;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = C273418w.A0B(c51j2.A02).AvC(c28061Ce).iterator();
            while (it.hasNext()) {
                String strA02 = ((C4JC) it.next()).A02(c28061Ce);
                C24750yX.A0C(strA02);
                arrayListA0t.add(strA02);
            }
            ((FbVpsController) C273418w.A0D(this.A01)).A0J(arrayListA0t);
            C48c c48cA0A = C273418w.A0A(((C51J) C273418w.A0D(this.A02)).A02);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                C24750yX.A0F(strA0h);
                c48cA0A.Co4(c28061Ce.A06(strA0h));
            }
            c48cA0A.commit();
        }
        return true;
    }
}
