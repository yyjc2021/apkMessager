package p000X;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import java.util.Arrays;

@Deprecated
/* loaded from: classes11.dex */
public class TN2 {
    public final int A00;
    public final String A01;
    public final boolean A02;
    public static final TN2 A05 = new TN2(null, 0, true);
    public static final TN2 A03 = new TN2(null, 1, true);
    public static final TN2 A04 = new TN2(null, 2, true);

    @Deprecated
    public TN2(String str, int i, boolean z) {
        this.A01 = str;
        this.A00 = i;
        this.A02 = z;
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                TN2 tn2 = (TN2) obj;
                if (this.A02 != tn2.A02 || !Objects.equal(this.A01, tn2.A01) || this.A00 != tn2.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Deprecated
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, Integer.valueOf(this.A00), Boolean.valueOf(this.A02)});
    }

    @Deprecated
    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mCursor", this.A01);
        stringHelper.add("mLocationType", this.A00);
        stringHelper.add("mHasAnotherPage", this.A02);
        return stringHelper.toString();
    }
}
