package p000X;

/* renamed from: X.5Zy */
/* loaded from: classes4.dex */
public final class C114555Zy implements InterfaceC09170Jg {
    public static final EnumC116685e4 A00(C04O c04o) {
        int iOrdinal = c04o.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? EnumC116685e4.UNKNOWN : EnumC116685e4.RED : EnumC116685e4.YELLOW : EnumC116685e4.GREEN;
    }

    @Override // p000X.InterfaceC09840My
    public void BoP(C04O c04o) {
        C115635cD c115635cDA02;
        C24750yX.A0G(c04o, 0);
        EnumC116685e4 enumC116685e4A00 = A00(c04o);
        if (AbstractC116675e3.A0N) {
            AbstractC116675e3.A0J.set(enumC116685e4A00);
        }
        if (c04o != C04O.RED || (c115635cDA02 = C115635cD.A02()) == null) {
            return;
        }
        c115635cDA02.A0F();
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        C115635cD c115635cDA02;
        C24750yX.A0G(c04o, 0);
        AbstractC116675e3.A0L.set(A00(c04o));
        if (c04o != C04O.RED || (c115635cDA02 = C115635cD.A02()) == null) {
            return;
        }
        c115635cDA02.A0F();
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        C115635cD c115635cDA02;
        C24750yX.A0G(c04o, 0);
        AbstractC116675e3.A0M.set(A00(c04o));
        if (c04o != C04O.RED || (c115635cDA02 = C115635cD.A02()) == null) {
            return;
        }
        c115635cDA02.A0F();
    }
}
