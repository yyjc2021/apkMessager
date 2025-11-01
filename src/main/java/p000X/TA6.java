package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA6 {
    public final TRq A00;

    public TA6(Context context, FbUserSession fbUserSession, ThreadKey threadKey, PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        TRq tRq = new TRq();
        tRq.A02 = C1Y9.A02;
        tRq.A04 = C1YE.A01;
        tRq.A00 = context;
        tRq.A08 = pollMutationHandlerInterfaceSpec$MutationHandlerOverride;
        tRq.A03 = threadKey;
        tRq.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tRq;
    }
}
