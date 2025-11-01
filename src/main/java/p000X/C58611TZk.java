package p000X;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.TZk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58611TZk implements UA6 {
    public C2JQ A00;
    public C59779TxW A01;
    public InterfaceC60083U7a A02;
    public Set A03;
    public C2JQ A04;
    public final C59779TxW A05;
    public final C59779TxW A06;
    public final C59779TxW A07;

    public C58611TZk() {
        C59779TxW c59779TxWA02 = C59779TxW.A02(new TEg[16]);
        this.A06 = c59779TxWA02;
        C2JQ c2jq = C2JP.A00;
        this.A00 = AbstractC56240Ryp.A04();
        this.A01 = c59779TxWA02;
        this.A05 = C59779TxW.A02(new Object[16]);
        this.A07 = C59779TxW.A02(new Function0[16]);
    }

    public final void A00() {
        this.A03 = null;
        this.A02 = null;
        C59779TxW c59779TxW = this.A06;
        c59779TxW.A08();
        this.A00.A06();
        this.A01 = c59779TxW;
        this.A05.A08();
        this.A07.A08();
        this.A04 = null;
    }

    public final void A01() {
        Set set = this.A03;
        if (set == null || set.isEmpty()) {
            return;
        }
        C0T6.A01("Compose:abandons", 782949260);
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                UA7 ua7 = (UA7) it.next();
                it.remove();
                ua7.onAbandoned();
            }
        } finally {
            C0T6.A00(-2031735698);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02() {
        C59779TxW c59779TxW;
        Object obj;
        InterfaceC60083U7a interfaceC60083U7a;
        Set set = this.A03;
        if (set != null) {
            C59779TxW c59779TxW2 = this.A05;
            if (c59779TxW2.A00 != 0) {
                C0T6.A01("Compose:onForgotten", 782949260);
                try {
                    AbstractC56240Ryp abstractC56240Ryp = this.A04;
                    int i = c59779TxW2.A00;
                    while (true) {
                        i--;
                        if (-1 >= i) {
                            break;
                        }
                        Object obj2 = c59779TxW2.A01[i];
                        try {
                            if (obj2 instanceof TEg) {
                                UA7 ua7 = ((TEg) obj2).A01;
                                set.remove(ua7);
                                ua7.onForgotten();
                            }
                            if (obj2 instanceof U95) {
                                if (abstractC56240Ryp == null || !abstractC56240Ryp.A05(obj2)) {
                                    ((U95) obj2).Bzb();
                                } else {
                                    ((U95) obj2).COi();
                                }
                            }
                        } finally {
                            th = th;
                            if (r0 == null) {
                            }
                        }
                    }
                    c59779TxW = this.A06;
                    if (c59779TxW.A00 == 0) {
                        C0T6.A01("Compose:onRemembered", 782949260);
                        Set set2 = this.A03;
                        if (set2 != null) {
                            Object[] objArr = c59779TxW.A01;
                            int i2 = c59779TxW.A00;
                            for (int i3 = 0; i3 < i2; i3++) {
                                TEg tEg = (TEg) objArr[i3];
                                UA7 ua72 = tEg.A01;
                                set2.remove(ua72);
                                try {
                                    ua72.onRemembered();
                                } catch (Throwable th) {
                                    th = th;
                                    InterfaceC60083U7a interfaceC60083U7a2 = this.A02;
                                    if (interfaceC60083U7a2 == null) {
                                        throw th;
                                    }
                                    interfaceC60083U7a = interfaceC60083U7a2;
                                    obj = tEg;
                                }
                            }
                        }
                        return;
                    }
                    return;
                } finally {
                    C0T6.A00(-2031735698);
                }
            }
            c59779TxW = this.A06;
            if (c59779TxW.A00 == 0) {
            }
            interfaceC60083U7a.AAU(obj, th);
            throw th;
        }
    }

    public final void A03(InterfaceC60083U7a interfaceC60083U7a, Set set) {
        A00();
        this.A03 = set;
        this.A02 = interfaceC60083U7a;
    }

    @Override // p000X.UA6
    public void AMY(U95 u95) {
        this.A05.A0E(u95);
    }

    @Override // p000X.UA6
    public void AVR(TEg tEg) {
        C2JQ c2jq = this.A00;
        if (c2jq.A05(tEg)) {
            c2jq.A0D(tEg);
            if (!this.A01.A0G(tEg)) {
                this.A06.A0G(tEg);
            }
            Set set = this.A03;
            if (set == null) {
                return;
            } else {
                set.add(tEg.A01);
            }
        }
        this.A05.A0E(tEg);
    }

    @Override // p000X.UA6
    public void Cn6(U95 u95) {
        C2JQ c2jqA04 = this.A04;
        if (c2jqA04 == null) {
            C2JQ c2jq = C2JP.A00;
            c2jqA04 = AbstractC56240Ryp.A04();
            this.A04 = c2jqA04;
        }
        c2jqA04.A0A(u95);
        this.A05.A0E(u95);
    }
}
