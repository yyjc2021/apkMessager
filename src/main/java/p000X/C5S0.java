package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import java.util.Collections;
import java.util.List;

/* renamed from: X.5S0 */
/* loaded from: classes4.dex */
public final class C5S0 {
    public final ThreadCriteria A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        List listSingletonList = Collections.singletonList(threadKey);
        C24750yX.A0C(listSingletonList);
        return new ThreadCriteria(null, listSingletonList);
    }
}
