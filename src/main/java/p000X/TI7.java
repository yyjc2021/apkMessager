package p000X;

import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class TI7 {
    public static final ImmutableList A00(List list, List list2) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (C0DB.A00(list2)) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                hashSetA0x.add(A01(((PollingPublishedOption) it.next()).A05));
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PollingDraftOption pollingDraftOption = (PollingDraftOption) it2.next();
            String strA01 = A01(pollingDraftOption.A05);
            if (strA01 != null && strA01.length() != 0 && !hashSetA0x.contains(strA01)) {
                builder.add((Object) pollingDraftOption);
                hashSetA0x.add(strA01);
            }
        }
        return C1C4.A01(builder);
    }

    public static final String A01(String str) {
        if (str == null) {
            return null;
        }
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
        return AbstractC93754aD.A0o(length, i, str);
    }
}
