package p000X;

import com.google.common.base.Objects;

/* renamed from: X.MYq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46971MYq {
    public long A00;
    public MYf A01;
    public EnumC46552MFc A02;

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C46971MYq c46971MYq = (C46971MYq) obj;
        return Objects.equal(this.A02, c46971MYq.A02) && Objects.equal(Long.valueOf(this.A00), Long.valueOf(c46971MYq.A00)) && Objects.equal(this.A01, c46971MYq.A01);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A02, Long.valueOf(this.A00), this.A01);
    }
}
