package p000X;

/* renamed from: X.At3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22871At3 {
    public static final boolean A00(HTZ htz) {
        HTZ htzB0l;
        C24750yX.A0G(htz, 0);
        HTZ htzB0l2 = htz.B0l(132);
        if (htzB0l2 == null || htzB0l2.A05 != 13366 || (htzB0l = htzB0l2.B0l(54)) == null) {
            return false;
        }
        boolean z = htzB0l.getBoolean(35, false);
        String strA0G = htzB0l.A0G();
        if (strA0G == null) {
            strA0G = "start";
        }
        return z && strA0G.equals("start");
    }
}
