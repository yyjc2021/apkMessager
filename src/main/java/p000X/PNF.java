package p000X;

import java.util.AbstractList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class PNF extends AbstractC53983QkM {
    public static final Class A00 = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public /* synthetic */ PNF(Pl6 pl6) {
    }

    @Override // p000X.AbstractC53983QkM
    public final void A02(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) C54095Qou.A06(obj, j);
        if (list instanceof InterfaceC56202Ry3) {
            objUnmodifiableList = ((InterfaceC56202Ry3) list).DO8();
        } else {
            if (ECK.A1b(A00, list)) {
                return;
            }
            if ((list instanceof InterfaceC55568Rkb) && (list instanceof InterfaceC56207RyB)) {
                InterfaceC56207RyB interfaceC56207RyB = (InterfaceC56207RyB) list;
                if (interfaceC56207RyB.DNw()) {
                    interfaceC56207RyB.DNk();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        C54095Qou.A0J(obj, j, objUnmodifiableList);
    }

    @Override // p000X.AbstractC53983QkM
    public final void A03(Object obj, long j, Object obj2) {
        AbstractList c51902PMj;
        List list = (List) C54095Qou.A06(obj2, j);
        int size = list.size();
        List listDO2 = (List) C54095Qou.A06(obj, j);
        if (listDO2.isEmpty()) {
            listDO2 = listDO2 instanceof InterfaceC56202Ry3 ? new C51902PMj(size) : ((listDO2 instanceof InterfaceC55568Rkb) && (listDO2 instanceof InterfaceC56207RyB)) ? ((InterfaceC56207RyB) listDO2).DO2(size) : AnonymousClass001.A0u(size);
            C54095Qou.A0J(obj, j, listDO2);
        } else {
            if (ECK.A1b(A00, listDO2)) {
                c51902PMj = AbstractC50864Ofz.A1C(listDO2, size);
                c51902PMj.addAll(listDO2);
            } else if (listDO2 instanceof C55216Rcg) {
                InterfaceC56202Ry3 interfaceC56202Ry3 = C51902PMj.A01;
                c51902PMj = new C51902PMj(listDO2.size() + size);
                c51902PMj.addAll(c51902PMj.size(), listDO2);
            } else if ((listDO2 instanceof InterfaceC55568Rkb) && (listDO2 instanceof InterfaceC56207RyB)) {
                InterfaceC56207RyB interfaceC56207RyB = (InterfaceC56207RyB) listDO2;
                if (!interfaceC56207RyB.DNw()) {
                    listDO2 = interfaceC56207RyB.DO2(listDO2.size() + size);
                    C54095Qou.A0J(obj, j, listDO2);
                }
            }
            C54095Qou.A0J(obj, j, c51902PMj);
            listDO2 = c51902PMj;
        }
        int size2 = listDO2.size();
        int size3 = list.size();
        if (size2 > 0) {
            if (size3 > 0) {
                listDO2.addAll(list);
            }
            list = listDO2;
        }
        C54095Qou.A0J(obj, j, list);
    }

    public PNF() {
        throw null;
    }
}
