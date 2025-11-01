package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class NtO implements OWY {
    public final Pattern A00 = AbstractC36436HSr.A0r("\\b([0-9]|1[0-2]):([0-5][0-9])\\b");
    public final Pattern A01 = AbstractC36436HSr.A0r("\\b([01][0-9]|2[0-3]):([0-5][0-9])?\\b");
    public final Pattern A02 = AbstractC36436HSr.A0r("\\b([01][0-9]|2[0-3])\\.([0-5][0-9])?\\b");
    public final Pattern A03 = AbstractC36436HSr.A0r("\\b([01][0-9]|2[0-3])h([0-5][0-9])?\\b");

    @Override // p000X.OWY
    public boolean ASC(String str) {
        C24750yX.A0G(str, 0);
        List listA1H = AbstractC16250gj.A1H(this.A00, this.A01, this.A03, this.A02);
        if (!(listA1H instanceof Collection) || !listA1H.isEmpty()) {
            Iterator it = listA1H.iterator();
            while (it.hasNext()) {
                if (AbstractC44811L6q.A1Y(str, (Pattern) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.OWY
    public /* synthetic */ boolean ASF(List list) {
        return AbstractC47257Mf6.A00(this, list);
    }
}
