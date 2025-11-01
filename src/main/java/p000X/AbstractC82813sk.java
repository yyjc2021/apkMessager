package p000X;

/* renamed from: X.3sk */
/* loaded from: classes3.dex */
public abstract class AbstractC82813sk {
    public static final boolean A00(Object obj, Object obj2) {
        boolean z = false;
        C24750yX.A0G(obj, 0);
        if (obj2 != null) {
            if ((obj instanceof C51332Ox) && (obj2 instanceof C51332Ox)) {
                z = true;
                if (obj != obj2) {
                    C51332Ox c51332Ox = (C51332Ox) obj;
                    C51332Ox c51332Ox2 = (C51332Ox) obj2;
                    if (c51332Ox.A09 != c51332Ox2.A09 || !C24750yX.areEqual(c51332Ox.A02, c51332Ox2.A02) || !C24750yX.areEqual(c51332Ox.A00, c51332Ox2.A00) || !C24750yX.areEqual(c51332Ox.A01, c51332Ox2.A01) || !C24750yX.areEqual(c51332Ox.A06, c51332Ox2.A06) || c51332Ox.A03 != c51332Ox2.A03 || !C24750yX.areEqual(c51332Ox.A04, c51332Ox2.A04) || !C24750yX.areEqual(c51332Ox.A05, c51332Ox2.A05) || c51332Ox.A07 != c51332Ox2.A07 || !C24750yX.areEqual(c51332Ox.A08, c51332Ox2.A08)) {
                    }
                }
            }
            return false;
        }
        return z;
    }
}
