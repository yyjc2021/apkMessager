package p000X;

import java.util.List;

/* renamed from: X.7sC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7sC implements InterfaceC22074AfA {
    @Override // p000X.InterfaceC22074AfA
    public boolean D8o(InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        InterfaceC21908AcS interfaceC21908AcS2;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        if (c131016Ek.A01.A01.A00(C131046En.A00) == null) {
            if (!list.isEmpty()) {
                if (i < list.size() - 1 && (interfaceC21908AcS2 = (InterfaceC21908AcS) list.get(i + 1)) != null) {
                    InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                    InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS2).A00;
                    long j = C6ES.A00;
                    C24750yX.A0G(interfaceC164647mX, 0);
                    C24750yX.A0G(interfaceC164647mX2, 1);
                    if (Math.abs(((AbstractC187088rA) interfaceC164647mX).A02 - ((AbstractC187088rA) interfaceC164647mX2).A02) >= C6ES.A00) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
