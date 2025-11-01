package p000X;

import java.util.Map;

/* renamed from: X.FEq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32388FEq extends H08 {
    public static final C58942lE A00 = ECF.A0z("message", (byte) 12, 1);
    public static final C58942lE A01 = ECK.A0v("messageReply", (byte) 12);
    public static final Map A02 = AnonymousClass001.A0w();

    public boolean equals(Object obj) {
        if (obj instanceof C32388FEq) {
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
