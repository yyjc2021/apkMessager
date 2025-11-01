package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Objects;
import java.util.Arrays;

/* renamed from: X.J8r */
/* loaded from: classes8.dex */
public final class C40296J8r {
    public int A00;
    public ThreadKey A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C40296J8r)) {
            return false;
        }
        C40296J8r c40296J8r = (C40296J8r) obj;
        return this.A02 == c40296J8r.A02 && this.A00 == c40296J8r.A00 && this.A03 == c40296J8r.A03 && this.A0B == c40296J8r.A0B && this.A0A == c40296J8r.A0A && this.A09 == c40296J8r.A09 && this.A08 == c40296J8r.A08 && this.A0C == c40296J8r.A0C && this.A04 == c40296J8r.A04 && this.A07 == c40296J8r.A07 && this.A0D == c40296J8r.A0D && this.A05 == c40296J8r.A05 && this.A06 == c40296J8r.A06 && this.A0E == c40296J8r.A0E && Objects.equal(this.A01, c40296J8r.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A02), Integer.valueOf(this.A00), Boolean.valueOf(this.A03), Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A09), Boolean.valueOf(this.A08), Boolean.valueOf(this.A0C), Boolean.valueOf(this.A04), Boolean.valueOf(this.A0D), Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), C18N.A0g(), Boolean.valueOf(this.A07), Boolean.valueOf(this.A0E), this.A01});
    }
}
