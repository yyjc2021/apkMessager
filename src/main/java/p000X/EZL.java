package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class EZL extends LAI {
    public static final String __redex_internal_original_name = "FetchThreadGQLMethod";
    public Context A00;
    public FbUserSession A01;
    public GT3 A02;

    @Override // p000X.LAF
    public /* bridge */ /* synthetic */ C84783ws A09(Object obj) {
        FetchThreadParams fetchThreadParams = (FetchThreadParams) obj;
        ThreadCriteria threadCriteria = fetchThreadParams.A05;
        ImmutableSet immutableSet = threadCriteria.A00;
        C34443GSd c34443GSd = (C34443GSd) C1C7.A04(this.A01, 100323);
        boolean zIsEmpty = immutableSet.isEmpty();
        Boolean boolA0K = AnonymousClass001.A0K();
        if (!zIsEmpty) {
            return c34443GSd.A06(boolA0K, Boolean.valueOf(fetchThreadParams.A09), immutableSet, fetchThreadParams.A01);
        }
        String str = threadCriteria.A01;
        Preconditions.checkNotNull(str);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) str);
        int i = fetchThreadParams.A01;
        Boolean boolValueOf = Boolean.valueOf(fetchThreadParams.A09);
        C64352vo c64352voA00 = C64352vo.A00(44);
        c34443GSd.A0C(c64352voA00, immutableListM411of, boolA0K, boolValueOf, i);
        return c64352voA00;
    }

    @Override // p000X.LAI
    public /* bridge */ /* synthetic */ Object A0A(Object obj, Object obj2) {
        return A0B((List) obj2);
    }

    public FetchThreadResult A0B(List list) {
        Preconditions.checkNotNull(list);
        Preconditions.checkState(AbstractC93754aD.A1R(list.size()), "Expected 1 result. size = %s", list.size());
        C58462jc c58462jc = (C58462jc) list.get(0);
        Context context = this.A00;
        User user = (User) AbstractC272018e.A07(context, 69404);
        try {
            GT3 gt3 = this.A02;
            ThreadKey threadKeyA09 = gt3.A09(c58462jc, user);
            Preconditions.checkNotNull(threadKeyA09);
            return gt3.A0C(this.A01, c58462jc, threadKeyA09, (User) AbstractC272018e.A07(context, 69404));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
