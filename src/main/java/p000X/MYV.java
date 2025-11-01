package p000X;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class MYV {
    public C44961LEk A00;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MYV) {
            return Arrays.equals(this.A00.A00, ((MYV) obj).A00.A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00.A00);
    }
}
