package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;

/* renamed from: X.Cel, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26512Cel {
    public static final String A00(Context context, C37991kY c37991kY, ThreadKey threadKey, ThreadCustomization threadCustomization, ThreadSummary threadSummary, User user, Integer num, Integer num2, int i, int i2) {
        Name name;
        String strA00;
        String strA002;
        NicknamesMap nicknamesMap;
        int iIntValue;
        C18O.A1M(threadKey, 2, c37991kY);
        if (!C2TH.A04(threadSummary) || num == null) {
            boolean zA0a = ThreadKey.A0a(threadKey);
            if (zA0a) {
                if (threadSummary != null) {
                    long j = threadSummary.A06;
                    if (Long.valueOf(j) == null || C1289065j.A00.A03(j)) {
                    }
                }
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
            }
            if (ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0V(threadKey) || zA0a) {
                return context.getString(i2);
            }
            if (user == null || (strA00 = (name = user.A0a).A00()) == null || strA00.length() == 0) {
                return null;
            }
            if (threadCustomization == null || (nicknamesMap = threadCustomization.A00) == null || (strA002 = nicknamesMap.A02(c37991kY, user.A17)) == null) {
                strA002 = name.A00();
                C24750yX.A0C(strA002);
            }
            return C18O.A0f(context, strA002, i);
        }
        iIntValue = num.intValue();
        return context.getString(iIntValue);
    }
}
