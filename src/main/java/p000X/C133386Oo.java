package p000X;

import java.util.Arrays;

/* renamed from: X.6Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133386Oo {
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C133386Oo c133386Oo = (C133386Oo) obj;
                if (this.A01 != c133386Oo.A01 || this.A02 != c133386Oo.A02 || this.A00 != c133386Oo.A00 || !Arrays.equals(this.A03, c133386Oo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A01 * 31) + Arrays.hashCode(this.A03)) * 31) + this.A02) * 31) + this.A00;
    }
}
