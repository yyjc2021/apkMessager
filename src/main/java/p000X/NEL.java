package p000X;

import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NEL {
    public static final MIC A00(String str) {
        if (str != null) {
            String strA01 = AbstractC22352AkD.A0y("[^a-zA-Z]").A01(str, "");
            for (MIC mic : MIC.A01) {
                if (AbstractC18140lj.A0c(AbstractC22352AkD.A0y("[^a-zA-Z]").A01(mic.name(), ""), strA01, true)) {
                    return mic;
                }
            }
        }
        return MIC.A0D;
    }

    public final MIC A01(String str) {
        Object next;
        Iterator<E> it = MIC.A01.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C18O.A1V(str, ((MIC) next).pattern)) {
                break;
            }
        }
        MIC mic = (MIC) next;
        if (mic == null) {
            mic = MIC.A06;
        }
        MIC mic2 = MIC.A06;
        if (mic != mic2 && mic != MIC.A0D) {
            return mic;
        }
        C24750yX.A0F(str);
        return str.length() != 0 ? MIC.A0D : mic2;
    }
}
