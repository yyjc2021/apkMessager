package p000X;

import java.util.Arrays;

/* renamed from: X.LEk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44961LEk extends C0JW {
    public final byte[] A00;

    public C44961LEk(byte[] bArr) {
        this.A00 = bArr;
    }

    public boolean equals(Object obj) {
        C44961LEk c44961LEk;
        if (this == obj) {
            return true;
        }
        if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null) && (obj instanceof C44961LEk) && (c44961LEk = (C44961LEk) obj) != null) {
            return Arrays.equals(this.A00, c44961LEk.A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    public String toString() {
        return AbstractC44812L6r.A16(this.A00);
    }
}
