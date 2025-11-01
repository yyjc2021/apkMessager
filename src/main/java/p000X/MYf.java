package p000X;

import com.google.common.base.Objects;

/* loaded from: classes9.dex */
public final class MYf {
    public long A00;
    public String A01;

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MYf mYf = (MYf) obj;
        return Objects.equal(this.A01, mYf.A01) && Objects.equal(Long.valueOf(this.A00), Long.valueOf(mYf.A00));
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, Long.valueOf(this.A00));
    }
}
