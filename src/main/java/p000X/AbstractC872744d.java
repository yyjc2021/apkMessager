package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* renamed from: X.44d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC872744d {
    public static int A00(C4uf c4uf, ThreadKey threadKey, String str) {
        Set set = (Set) c4uf.A03(AbstractC104354uk.A01(threadKey));
        int size = 1;
        if (set != null) {
            boolean zContains = set.contains(str);
            size = set.size();
            if (!zContains) {
                return size + 1;
            }
        }
        return size;
    }

    public static String A01(Message message) {
        C2M9 c2m9;
        String str;
        ThreadKey threadKey = message.A0V;
        return (threadKey == null || !((c2m9 = threadKey.A06) == C2M9.A02 || c2m9 == C2M9.A01) || (str = message.A1q) == null) ? message.A1f : str;
    }
}
