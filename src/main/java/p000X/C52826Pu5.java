package p000X;

import java.util.Arrays;

/* renamed from: X.Pu5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52826Pu5 {
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C52826Pu5 c52826Pu5 = (C52826Pu5) obj;
                if (this.A01 != c52826Pu5.A01 || this.A02 != c52826Pu5.A02 || this.A00 != c52826Pu5.A00 || !Arrays.equals(this.A03, c52826Pu5.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AbstractC50865Og0.A0F(this.A03, this.A01 * 31) * 31) + this.A02) * 31) + this.A00;
    }
}
