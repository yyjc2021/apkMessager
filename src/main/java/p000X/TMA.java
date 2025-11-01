package p000X;

import java.util.Map;

/* loaded from: classes11.dex */
public abstract class TMA {
    public final int A00;
    public final int A01;

    public TMA(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    public static void A00(UA6 ua6, Object obj) {
        if (obj instanceof TEg) {
            ua6.AVR((TEg) obj);
        } else if (obj instanceof C58610TZj) {
            ((C58610TZj) obj).A03();
        }
    }

    public String toString() {
        Class<?> cls = getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        String strA01 = AbstractC069208n.A01(cls);
        return strA01 == null ? "" : strA01;
    }
}
