package p000X;

/* renamed from: X.Mi4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47434Mi4 {
    public static void A00(int i) {
        boolean z;
        if (i == 100 || i == 102 || i == 104) {
            z = true;
        } else if (i == 105) {
            i = 105;
            z = true;
        } else {
            z = false;
        }
        Object[] objArrA1Z = AnonymousClass001.A1Z(i);
        if (!z) {
            throw C18O.A0T("priority %d must be a Priority.PRIORITY_* constant", objArrA1Z);
        }
    }
}
