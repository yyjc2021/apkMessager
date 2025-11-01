package p000X;

import java.util.Map;

/* renamed from: X.FEs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32390FEs extends H08 {
    public static final C58942lE A00 = ECF.A0z("message", (byte) 12, 1);
    public static final C58942lE A01 = ECK.A0v("messageReply", (byte) 12);
    public static final Map A02 = AnonymousClass001.A0w();

    public static Object A00(C32390FEs c32390FEs, int i) {
        int i2 = c32390FEs.setField_;
        if (i2 == i) {
            return c32390FEs.value_;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0x("Cannot get field '", c32390FEs.getFieldDesc(i).A01, "' because union is currently set to ", c32390FEs.getFieldDesc(i2).A01));
    }

    public boolean equals(Object obj) {
        if (obj instanceof C32390FEs) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A00;
        }
        if (i == 2) {
            return A01;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
