package p000X;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class SkP {
    public SYS A00;
    public Integer A01;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof SkP) {
                SkP skP = (SkP) obj;
                if (!AbstractC94814cG.A01(this.A00, skP.A00) || !AbstractC94814cG.A01(this.A01, skP.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, null, null});
    }
}
