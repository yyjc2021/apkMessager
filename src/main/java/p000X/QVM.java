package p000X;

/* loaded from: classes10.dex */
public abstract class QVM {
    public static final C0K4 A00 = AnonymousClass016.A01(C55313RfC.A00);
    public static final C0K4 A01 = AnonymousClass016.A01(C55314RfD.A00);
    public static final RZ7 A02;

    static {
        RZ7 rz7 = new RZ7();
        rz7.A03 = null;
        rz7.A02 = null;
        rz7.A00 = null;
        rz7.A01 = null;
        A02 = rz7;
    }

    public static final void A00(Object obj, String str) {
        if (obj != null) {
            return;
        }
        String strA12 = AbstractC10760Rg.A12("Can not create a ", str, " from the given input: the field ", str, " is missing");
        C24750yX.A0G(strA12, 1);
        throw new C52322Pkd(strA12);
    }
}
