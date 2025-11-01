package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.61J, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C61J implements InterfaceC163997lP {
    public final List A00;

    public C61J(List list) {
        this.A00 = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    @Override // p000X.InterfaceC163997lP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6ER Aql(InterfaceC164647mX interfaceC164647mX, InterfaceC164647mX interfaceC164647mX2, InterfaceC164647mX interfaceC164647mX3) {
        boolean z;
        Iterator it;
        Iterator it2;
        C24750yX.A0G(interfaceC164647mX2, 1);
        boolean z2 = true;
        if (interfaceC164647mX == null) {
            z = false;
            break;
        }
        List list = this.A00;
        boolean z3 = list instanceof Collection;
        if (!z3 || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (((InterfaceC164007lQ) it3.next()).Bkl(interfaceC164647mX, interfaceC164647mX2)) {
                    break;
                }
            }
            if (z3 || !list.isEmpty()) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    if (!((InterfaceC164007lQ) it2.next()).ADU(interfaceC164647mX, interfaceC164647mX2)) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
        } else if (z3) {
            it2 = list.iterator();
            while (it2.hasNext()) {
            }
            z = true;
        }
        if (interfaceC164647mX3 == null) {
            z2 = false;
            break;
        }
        List list2 = this.A00;
        boolean z4 = list2 instanceof Collection;
        if (!z4 || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                if (((InterfaceC164007lQ) it4.next()).Bkl(interfaceC164647mX2, interfaceC164647mX3)) {
                    break;
                }
            }
            if (z4 || !list2.isEmpty()) {
                it = list2.iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC164007lQ) it.next()).ADU(interfaceC164647mX2, interfaceC164647mX3)) {
                        z2 = false;
                        break;
                    }
                }
            }
        } else if (z4) {
            it = list2.iterator();
            while (it.hasNext()) {
            }
        }
        return z ? z2 ? C6ER.A04 : C6ER.A03 : z2 ? C6ER.A02 : C6ER.A05;
    }

    @Override // p000X.InterfaceC163997lP
    public /* synthetic */ C6ER Aqm(List list, int i) {
        return C6EK.A00(this, list, i);
    }
}
