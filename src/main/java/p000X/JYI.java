package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYI {
    public EnumC39797Iv4 A00;
    public ImmutableList A01;
    public boolean A06;
    public String A02 = "MONTAGE";
    public boolean A07 = false;
    public boolean A04 = false;
    public boolean A08 = false;
    public boolean A05 = false;
    public String A03 = null;

    public JYI(C40757JRc c40757JRc) {
        this.A00 = c40757JRc.A00;
        this.A06 = c40757JRc.A02;
        this.A01 = c40757JRc.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                JYI jyi = (JYI) obj;
                if (this.A07 != jyi.A07 || this.A04 != jyi.A04 || this.A08 != jyi.A08 || this.A05 != jyi.A05 || this.A06 != jyi.A06 || this.A00 != jyi.A00 || !Objects.equal(this.A02, jyi.A02) || !Objects.equal(this.A01, jyi.A01) || !Objects.equal(this.A03, jyi.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A02, Boolean.valueOf(this.A07), Boolean.valueOf(this.A04), Boolean.valueOf(this.A08), Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), this.A01, this.A03});
    }
}
