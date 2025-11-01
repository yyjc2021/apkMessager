package p000X;

import java.util.Arrays;

/* renamed from: X.7TH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TH {
    public byte[] A00;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7TH) {
            return Arrays.equals(this.A00, ((C7TH) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }
}
