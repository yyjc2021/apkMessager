package p000X;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class SRC extends AbstractC57228SjF {
    public SU6 A00;
    public String A01;
    public byte[] A02;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57228SjF) {
                SRC src = (SRC) ((AbstractC57228SjF) obj);
                if (!this.A01.equals(src.A01) || !Arrays.equals(this.A02, src.A02) || !this.A00.equals(src.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((1000003 ^ this.A01.hashCode()) * 1000003) ^ Arrays.hashCode(this.A02)) * 1000003) ^ this.A00.hashCode();
    }
}
