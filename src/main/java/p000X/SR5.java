package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class SR5 extends AbstractC57712Stm {
    public List A00;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC57712Stm) {
            return this.A00.equals(((SR5) ((AbstractC57712Stm) obj)).A00);
        }
        return false;
    }

    public int hashCode() {
        return 1000003 ^ this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BatchedLogRequest{logRequests=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
