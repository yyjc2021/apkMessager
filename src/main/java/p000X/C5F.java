package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class C5F extends AbstractC26045CPo {
    public Summary A00;
    public ImmutableList A01;
    public Integer A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5F) {
                C5F c5f = (C5F) obj;
                if (!C24750yX.areEqual(this.A02, c5f.A02) || !C24750yX.areEqual(this.A01, c5f.A01) || this.A04 != c5f.A04 || !C24750yX.areEqual(this.A03, c5f.A03) || this.A05 != c5f.A05 || !C24750yX.areEqual(this.A00, c5f.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AbstractC56782gY.A01(((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A01)) * 31, this.A04) + C18P.A05(this.A03)) * 31, this.A05) + AbstractC93734aB.A02(this.A00);
    }
}
