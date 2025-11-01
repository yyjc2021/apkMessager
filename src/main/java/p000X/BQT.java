package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rollcall.presentation.viewer.model.ContributionReactionsViewState;

/* loaded from: classes6.dex */
public final class BQT extends C0JW {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Uri A04;
    public FbUserSession A05;
    public ContributionReactionsViewState A06;
    public Integer A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQT) {
                BQT bqt = (BQT) obj;
                if (!C24750yX.areEqual(this.A05, bqt.A05) || !C24750yX.areEqual(this.A08, bqt.A08) || !C24750yX.areEqual(this.A04, bqt.A04) || this.A01 != bqt.A01 || this.A00 != bqt.A00 || this.A07 != bqt.A07 || this.A03 != bqt.A03 || !C24750yX.areEqual(this.A06, bqt.A06) || this.A02 != bqt.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((((AnonymousClass001.A04(this.A08, C18N.A06(this.A05)) + AnonymousClass001.A00(this.A04)) * 31) + this.A01) * 31) + this.A00) * 31;
        int iIntValue = this.A07.intValue();
        int iA01 = (AnonymousClass002.A01(this.A03, AbstractC93754aD.A05(1 != iIntValue ? "PHOTO" : "VIDEO", iIntValue, iA04)) + AbstractC93734aB.A02(this.A06)) * 31;
        long j = this.A02;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }
}
