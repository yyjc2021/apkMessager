package p000X;

/* renamed from: X.61D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C61D implements InterfaceC164007lQ {
    public static final C61D A00 = new C61D();

    @Override // p000X.InterfaceC164007lQ
    public boolean ADU(InterfaceC164647mX interfaceC164647mX, InterfaceC164647mX interfaceC164647mX2) {
        C24750yX.A0G(interfaceC164647mX2, 1);
        return !(interfaceC164647mX2 instanceof C6EL);
    }

    @Override // p000X.InterfaceC164007lQ
    public boolean Bkl(InterfaceC164647mX interfaceC164647mX, InterfaceC164647mX interfaceC164647mX2) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(interfaceC164647mX2, 1);
        if (interfaceC164647mX instanceof C6EL) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX2;
            if (C24750yX.areEqual(abstractC187088rA.A08, abstractC187088rA2.A08) || C24750yX.areEqual(abstractC187088rA.A0A, abstractC187088rA2.A0A)) {
                return true;
            }
        }
        return false;
    }
}
