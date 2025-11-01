package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class S1Y {
    public static final C2R7 A00(ImmutableList immutableList, String str) {
        String str2;
        long j;
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("pigeon_reserved_keyword_obj_type", "chathead");
        if (immutableList != null && !immutableList.isEmpty()) {
            if (immutableList.size() == 1) {
                Object objA0p = C18N.A0p(immutableList);
                C24750yX.A0C(objA0p);
                ThreadKey threadKey = (ThreadKey) objA0p;
                if (ThreadKey.A0m(threadKey) || threadKey.A1P()) {
                    str2 = "thread_fbid";
                    j = threadKey.A04;
                } else {
                    str2 = "user_key";
                    j = threadKey.A02;
                }
                c2r7.A0D(str2, j);
            } else {
                ArrayList arrayListA0m = AbstractC56224RyX.A0m(immutableList);
                ArrayList arrayListA0m2 = AbstractC56224RyX.A0m(immutableList);
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    ThreadKey threadKey2 = (ThreadKey) c4ggA0e.next();
                    if (ThreadKey.A0m(threadKey2) || threadKey2.A1P()) {
                        arrayListA0m.add(String.valueOf(threadKey2.A04));
                    } else {
                        arrayListA0m2.add(String.valueOf(threadKey2.A02));
                    }
                }
                if (!arrayListA0m.isEmpty()) {
                    c2r7.A0E("thread_fbids", AbstractC56225RyY.A0z(arrayListA0m));
                }
                if (!arrayListA0m2.isEmpty()) {
                    c2r7.A0E("user_keys", AbstractC56225RyY.A0z(arrayListA0m2));
                    return c2r7;
                }
            }
        }
        return c2r7;
    }
}
