package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Gf8 */
/* loaded from: classes7.dex */
public final class C34776Gf8 implements InterfaceC162087iA {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        C1070250x c1070250x = (C1070250x) C273418w.A0D(this.A02);
        Boolean bool = c1070250x.A00;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : ((C1070450z) c1070250x.A02.get()).A01();
        c1070250x.A00 = Boolean.valueOf(zBooleanValue);
        if (zBooleanValue) {
            C24750yX.A0C(c51k.A00());
            C1070250x c1070250x2 = (C1070250x) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(c1070250x2.A05);
            C28061Ce c28061Ce = C1070250x.A07;
            long jA07 = AbstractC93734aB.A07(C273418w.A00(c1070250x2.A03));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C0M4 c0m4 = c1070250x2.A04.A00;
            for (C28051Cd c28051Cd : C18N.A0R(c0m4).AvC(c28061Ce)) {
                long jAxM = C18N.A0R(c0m4).AxM(c28051Cd, -1L);
                if (jAxM != -1 && jAxM < jA07) {
                    String strA02 = c28051Cd.A02(c28061Ce);
                    C24750yX.A0C(strA02);
                    arrayListA0t.add(strA02);
                }
            }
            ((FbVpsController) C273418w.A0D(this.A01)).A0J(arrayListA0t);
            C48c c48cA0A = C273418w.A0A(((C1070250x) C273418w.A0D(this.A02)).A04);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                c48cA0A.Co4(c28061Ce.A06(AnonymousClass001.A0h(it)));
            }
            c48cA0A.commit();
        }
        return true;
    }
}
