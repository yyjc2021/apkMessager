package p000X;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class BQN extends C0JW {
    public Uri A00;
    public Uri A01;
    public EnumC118355hZ A02;
    public EnumC118355hZ A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQN) {
                BQN bqn = (BQN) obj;
                if (!C24750yX.areEqual(this.A06, bqn.A06) || !C24750yX.areEqual(this.A07, bqn.A07) || !C24750yX.areEqual(this.A00, bqn.A00) || this.A02 != bqn.A02 || !C24750yX.areEqual(this.A01, bqn.A01) || this.A03 != bqn.A03 || !C24750yX.areEqual(this.A04, bqn.A04) || !C24750yX.areEqual(this.A05, bqn.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A05, AnonymousClass001.A04(this.A04, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A06))))))));
    }
}
