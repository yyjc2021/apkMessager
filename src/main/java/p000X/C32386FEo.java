package p000X;

import java.util.Map;

/* renamed from: X.FEo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32386FEo extends H08 {
    public static final C58942lE A01 = ECF.A0z("newValue", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("mutation", (byte) 12);
    public static final Map A02 = AnonymousClass001.A0w();

    public boolean equals(Object obj) {
        if (obj instanceof C32386FEo) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A01;
        }
        if (i == 2) {
            return A00;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
