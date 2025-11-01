package p000X;

import com.google.common.base.Objects;

/* renamed from: X.Ffx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32955Ffx {
    public String A00;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C32955Ffx) {
            return Objects.equal(this.A00, ((C32955Ffx) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
