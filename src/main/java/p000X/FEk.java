package p000X;

import java.util.Map;

/* loaded from: classes7.dex */
public final class FEk extends H08 {
    public static final C58942lE A00 = ECF.A0z("commercePlatformData", (byte) 12, 1);
    public static final Map A01 = AnonymousClass001.A0w();

    public boolean equals(Object obj) {
        if (obj instanceof FEk) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A00;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
