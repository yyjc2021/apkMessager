package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mma, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47690Mma {
    public final MVM A00;

    public C47690Mma(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MVM mvm = new MVM();
        mvm.A02 = C1Y9.A02;
        mvm.A05 = C1YE.A01;
        mvm.A00 = context;
        mvm.A03 = threadKey;
        mvm.A04 = threadSummary;
        mvm.A06 = user;
        mvm.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mvm;
    }
}
