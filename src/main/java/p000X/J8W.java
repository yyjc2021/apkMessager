package p000X;

import java.util.Arrays;

/* loaded from: classes8.dex */
public final class J8W {
    public int A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof J8W)) {
                J8W j8w = (J8W) obj;
                if (!C24750yX.areEqual(this.A01, j8w.A01) || this.A02 != j8w.A02 || this.A00 != j8w.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, Boolean.valueOf(this.A02), Integer.valueOf(this.A00), getClass()});
    }
}
