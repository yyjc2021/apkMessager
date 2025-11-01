package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class BQD extends C0JW {
    public long A00;
    public ThreadKey A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQD) {
                BQD bqd = (BQD) obj;
                if (!C24750yX.areEqual(this.A05, bqd.A05) || !C24750yX.areEqual(this.A03, bqd.A03) || !C24750yX.areEqual(this.A02, bqd.A02) || this.A00 != bqd.A00 || !C24750yX.areEqual(this.A04, bqd.A04) || !C24750yX.areEqual(this.A01, bqd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A04(this.A04, AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A05))))));
    }
}
