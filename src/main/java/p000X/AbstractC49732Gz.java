package p000X;

/* renamed from: X.2Gz */
/* loaded from: classes2.dex */
public abstract class AbstractC49732Gz {
    public static final int A00(C2H0 c2h0) {
        C24750yX.A0G(c2h0, 0);
        int iOrdinal = c2h0.ordinal();
        if (iOrdinal == 1) {
            return 0;
        }
        if (iOrdinal == 2) {
            return 1;
        }
        if (iOrdinal == 0) {
            return 2;
        }
        throw AnonymousClass002.A05(c2h0, "Unknown YogaDirection ", AnonymousClass001.A0k());
    }

    public static final C2H0 A01(int i) {
        if (i == 0) {
            return C2H0.LTR;
        }
        if (i == 1) {
            return C2H0.RTL;
        }
        if (i == 2) {
            return C2H0.INHERIT;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unknown LayoutDirection ");
        sbA0k.append((Object) AbstractC10760Rg.A0R("LayoutDirection(value=", ')', i));
        throw C18O.A0R(sbA0k);
    }
}
