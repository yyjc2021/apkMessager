package p000X;

import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.google.common.base.Predicate;

/* loaded from: classes11.dex */
public final class TnX implements Predicate {
    public static final TnX A00 = new TnX();

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        PollingDraftOption pollingDraftOption = (PollingDraftOption) obj;
        if ((pollingDraftOption != null ? pollingDraftOption.A05 : null) != null) {
            String str = pollingDraftOption.A05;
            C24750yX.A0C(str);
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1K = AbstractC93764aE.A1K(str, i2);
                if (z) {
                    if (!zA1K) {
                        break;
                    }
                    length--;
                } else if (zA1K) {
                    i++;
                } else {
                    z = true;
                }
            }
            String strA0o = AbstractC93754aD.A0o(length, i, str);
            if (strA0o != null && strA0o.length() != 0) {
                return true;
            }
        }
        return false;
    }
}
