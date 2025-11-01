package p000X;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Stc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57702Stc {
    public static InterfaceC78003jp A00(U8Y u8y, C30421Nt c30421Nt, C59287Tlb c59287Tlb, C58412TDu c58412TDu, TM3 tm3, C30441Nv c30441Nv) {
        C59282TlR c59282TlR = new C59282TlR();
        C30441Nv c30441Nv2 = new C30441Nv();
        Iterator it = c30441Nv.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((InterfaceC60130U9u) it.next()).Atv().iterator();
            while (it2.hasNext()) {
                c30441Nv2.A00(it2.next());
            }
        }
        C59281TlQ c59281TlQ = new C59281TlQ();
        c59281TlQ.A04 = new AtomicReference();
        c59281TlQ.A03 = new TCD();
        c59281TlQ.A02 = new C30441Nv(c30441Nv2);
        c59281TlQ.A01 = u8y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C30441Nv c30441Nv3 = new C30441Nv();
        c30441Nv3.A00(new TlV(tm3, 2));
        c30441Nv3.A00(new C59285TlU());
        c30441Nv3.A00(new TlV(new UAN[]{new C59324TmH(), c59282TlR, c59281TlQ}, 1));
        TlV tlVA00 = AbstractC57701Stb.A00((U8V[]) c30441Nv3.A00.toArray(new U8V[0]));
        C59292Tlg c59292Tlg = new C59292Tlg();
        c59292Tlg.A02 = new AtomicReference(c58412TDu);
        c59292Tlg.A01 = c30421Nt;
        c59292Tlg.A00 = c59287Tlb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC78003jp interfaceC78003jpARb = tlVA00.ARb(c59292Tlg);
        c30421Nt.A00 = interfaceC78003jpARb;
        c30421Nt.A00();
        c59281TlQ.A00 = interfaceC78003jpARb;
        Iterator it3 = c30441Nv.iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((InterfaceC60130U9u) it3.next()).BBX().iterator();
            while (it4.hasNext()) {
                c59282TlR.A00((InterfaceC60127U9r) it4.next(), null);
            }
        }
        return interfaceC78003jpARb;
    }
}
