package p000X;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.5dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116375dZ implements InterfaceC165517o7 {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    @Override // p000X.InterfaceC165517o7
    public void C3Q(String str, String str2, int i, int i2) {
    }

    @Override // p000X.InterfaceC164547mM
    public void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        String strA00;
        C24750yX.A0G(c116825eJ, 1);
        String str = c116825eJ.A06;
        if (str == null || (strA00 = AbstractC116855eM.A00(str)) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.A00;
        Set hashSet = (Set) concurrentHashMap.get(strA00);
        if (hashSet == null) {
            hashSet = new HashSet();
            concurrentHashMap.put(strA00, hashSet);
        }
        hashSet.add(Integer.valueOf(str.hashCode()));
    }

    @Override // p000X.InterfaceC164547mM
    public void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        String strA00;
        C24750yX.A0G(c116825eJ, 1);
        String str = c116825eJ.A06;
        if (str == null || (strA00 = AbstractC116855eM.A00(str)) == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.A00;
        Set set = (Set) concurrentHashMap.get(strA00);
        if (set != null) {
            set.remove(Integer.valueOf(str.hashCode()));
            if (set.isEmpty()) {
                concurrentHashMap.remove(strA00);
            }
        }
    }

    @Override // p000X.InterfaceC164547mM
    public void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
    }

    @Override // p000X.InterfaceC165517o7
    public void CVv(InterfaceC165007nB interfaceC165007nB, String str, long j, long j2) {
    }
}
