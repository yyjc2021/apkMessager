package p000X;

/* loaded from: classes8.dex */
public abstract class JF8 {
    public static final Integer A00(String str) {
        C24750yX.A0G(str, 0);
        String strA0t = AbstractC93754aD.A0t(str);
        int iHashCode = strA0t.hashCode();
        if (iHashCode != -383989871) {
            if (iHashCode != 2329238) {
                if (iHashCode == 948123647 && strA0t.equals("IMMEDIATE_CLEAR")) {
                    return C0RG.A0C;
                }
            } else if (strA0t.equals("LAST")) {
                return C0RG.A01;
            }
        }
        return C0RG.A00;
    }
}
