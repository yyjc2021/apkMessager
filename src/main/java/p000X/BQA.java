package p000X;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class BQA extends C0JW {
    public Uri A00;
    public Uri A01;
    public Long A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQA) {
                BQA bqa = (BQA) obj;
                if (!C24750yX.areEqual(this.A03, bqa.A03) || !C24750yX.areEqual(this.A01, bqa.A01) || !C24750yX.areEqual(this.A00, bqa.A00) || !C24750yX.areEqual(this.A02, bqa.A02) || this.A04 != bqa.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A03))) + AnonymousClass001.A00(this.A02)) * 31, this.A04);
    }
}
