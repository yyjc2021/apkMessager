package p000X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RAT implements InterfaceC22205Ahf, InterfaceC55822RqI {
    public final QWN A00 = new QWN();
    public final QWc A01 = new QWc();
    public final HashMap A02 = AnonymousClass001.A0w();

    @Override // p000X.InterfaceC22205Ahf
    public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        CjN(interfaceC55820RqG, null);
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjN(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        if (interfaceC55820RqG.BLR().isCacheableEvent) {
            this.A02.put(interfaceC55820RqG.BLR(), interfaceC55820RqG);
        }
        QWN qwn = this.A00;
        if (qwn.A01.get()) {
            List list = qwn.A00.A00;
            int iA0F = AbstractC50863Ofy.A0F(list);
            for (int i = 0; i < iA0F; i++) {
                PnK pnK = (PnK) list.get(i);
                if ((interfaceC55821RqH == null || interfaceC55821RqH == pnK.A00) && pnK.A01.contains(interfaceC55820RqG.BLR())) {
                    pnK.A00.CPH(interfaceC55820RqG);
                }
            }
        }
    }

    @Override // p000X.InterfaceC22205Ahf
    public void CmM(InterfaceC55821RqH interfaceC55821RqH, C8F8 c8f8) {
        InterfaceC55872RrR interfaceC55872RrR;
        boolean zA0V = C24750yX.A0V(interfaceC55821RqH, c8f8);
        QWN qwn = this.A00;
        PnK pnKA00 = QWN.A00(qwn, interfaceC55821RqH);
        if (pnKA00 == null) {
            pnKA00 = new PnK();
            pnKA00.A00 = interfaceC55821RqH;
            pnKA00.A01 = AnonymousClass001.A0x();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qwn.A00.A01(pnKA00);
        }
        pnKA00.A01.add(c8f8);
        QWc qWc = this.A01;
        if (c8f8.shouldNotifyEventListenerRegistration) {
            int iOrdinal = c8f8.ordinal();
            qWc.A02[iOrdinal] = zA0V;
            if (qWc.A00.get() && (interfaceC55872RrR = qWc.A01[iOrdinal]) != null) {
                interfaceC55872RrR.enable();
            }
        }
        InterfaceC55820RqG interfaceC55820RqG = (InterfaceC55820RqG) this.A02.get(c8f8);
        if (interfaceC55820RqG != null) {
            interfaceC55821RqH.CPH(interfaceC55820RqG);
        }
    }

    @Override // p000X.InterfaceC22205Ahf
    public void DGt(InterfaceC55821RqH interfaceC55821RqH) {
        int i;
        int iOrdinal;
        InterfaceC55872RrR interfaceC55872RrR;
        C24750yX.A0G(interfaceC55821RqH, 0);
        QWN qwn = this.A00;
        PnK pnKA00 = QWN.A00(qwn, interfaceC55821RqH);
        if (pnKA00 != null) {
            pnKA00.A01.clear();
            qwn.A00.A02(pnKA00);
        }
        for (C8F8 c8f8 : C8F8.A01) {
            List list = qwn.A00.A00;
            int iA0F = AbstractC50863Ofy.A0F(list);
            while (true) {
                if (i < iA0F) {
                    i = ((PnK) list.get(i)).A01.contains(c8f8) ? 0 : i + 1;
                } else {
                    QWc qWc = this.A01;
                    C24750yX.A0G(c8f8, 0);
                    if (c8f8.shouldNotifyEventListenerRegistration && (interfaceC55872RrR = qWc.A01[(iOrdinal = c8f8.ordinal())]) != null) {
                        boolean[] zArr = qWc.A02;
                        if (zArr[iOrdinal]) {
                            zArr[iOrdinal] = false;
                            interfaceC55872RrR.disable();
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC22205Ahf
    public void DGv(InterfaceC55821RqH interfaceC55821RqH, C8F8 c8f8) {
        int iOrdinal;
        InterfaceC55872RrR interfaceC55872RrR;
        C24750yX.A0I(interfaceC55821RqH, c8f8);
        QWN qwn = this.A00;
        PnK pnKA00 = QWN.A00(qwn, interfaceC55821RqH);
        if (pnKA00 != null) {
            HashSet hashSet = pnKA00.A01;
            hashSet.remove(c8f8);
            if (hashSet.isEmpty()) {
                qwn.A00.A02(pnKA00);
            }
        }
        List list = qwn.A00.A00;
        int iA0F = AbstractC50863Ofy.A0F(list);
        for (int i = 0; i < iA0F; i++) {
            if (((PnK) list.get(i)).A01.contains(c8f8)) {
                return;
            }
        }
        QWc qWc = this.A01;
        if (!c8f8.shouldNotifyEventListenerRegistration || (interfaceC55872RrR = qWc.A01[(iOrdinal = c8f8.ordinal())]) == null) {
            return;
        }
        boolean[] zArr = qWc.A02;
        if (zArr[iOrdinal]) {
            zArr[iOrdinal] = false;
            interfaceC55872RrR.disable();
        }
    }
}
