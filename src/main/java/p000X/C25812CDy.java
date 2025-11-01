package p000X;

import java.util.Arrays;

/* renamed from: X.CDy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25812CDy extends AbstractC25800CDm implements EC3 {
    public long A00;
    public long A01;

    public float A00() {
        long j = this.A01;
        if (j <= 0) {
            return 0.0f;
        }
        return this.A00 / j;
    }

    @Override // p000X.DU2
    public boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof C25812CDy) && super.equals(obj)) {
                C25812CDy c25812CDy = (C25812CDy) obj;
                if (this.A00 != c25812CDy.A00 || this.A01 != c25812CDy.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.DU2
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), Long.valueOf(this.A00), Long.valueOf(this.A01)});
    }
}
