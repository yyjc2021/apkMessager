package p000X;

import com.google.common.base.MoreObjects;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class Fh1 {
    public long A00;
    public long A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        Fh1 fh1;
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && (obj instanceof Fh1) && (fh1 = (Fh1) obj) != null && this.A00 == fh1.A00 && C24750yX.areEqual(this.A02, fh1.A02) && C24750yX.areEqual(this.A03, fh1.A03));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A03, Long.valueOf(this.A00)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("messageId", this.A02);
        stringHelper.add("reactionEmoji", this.A03);
        stringHelper.add("offsetMs", this.A00);
        stringHelper.add("timestampMs", this.A01);
        return C24750yX.A03(stringHelper);
    }
}
