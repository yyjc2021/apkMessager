package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* loaded from: classes7.dex */
public final class FhA {
    public static volatile Integer A07;
    public C209109wp A00;
    public ThreadSummary A01;
    public ImmutableList A02;
    public Integer A03;
    public Set A04;
    public boolean A05;
    public boolean A06;

    public int A00() {
        Integer num;
        if (this.A04.contains("bottomButtonResId")) {
            num = this.A03;
        } else {
            if (A07 == null) {
                synchronized (this) {
                    if (A07 == null) {
                        A07 = 2132032784;
                    }
                }
            }
            num = A07;
        }
        return num.intValue();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FhA) {
                FhA fhA = (FhA) obj;
                if (A00() != fhA.A00() || this.A05 != fhA.A05 || this.A06 != fhA.A06 || !C24750yX.areEqual(this.A00, fhA.A00) || !C24750yX.areEqual(this.A02, fhA.A02) || !C24750yX.areEqual(this.A01, fhA.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A02(C2N6.A02(A00() + 31, this.A05), this.A06))));
    }
}
