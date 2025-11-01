package p000X;

import java.util.List;

/* renamed from: X.J9y, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40329J9y {
    public String A00;
    public String A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40329J9y) {
                C40329J9y c40329J9y = (C40329J9y) obj;
                if (!C24750yX.areEqual(this.A00, c40329J9y.A00) || !C24750yX.areEqual(this.A01, c40329J9y.A01) || !C24750yX.areEqual(this.A02, c40329J9y.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
        int iA00 = AbstractC56782gY.A00();
        return ((iA03 + iA00) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxSwitcherAccountsDataQueryParams(callerName=");
        sbA0k.append(this.A00);
        sbA0k.append(", familyDeviceId=");
        sbA0k.append(this.A01);
        sbA0k.append(", igLoggedInUsernames=");
        sbA0k.append(this.A02);
        boolean zA1b = AbstractC36440HSv.A1b(", igLoggedOutBadgeClientDisable=", sbA0k);
        sbA0k.append(", shouldForceBadgeRefresh=");
        return AbstractC36440HSv.A0i(sbA0k, zA1b);
    }
}
