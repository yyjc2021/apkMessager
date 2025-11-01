package com.facebook.messaging.communitymessaging.mccoreevents.plugins.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165617oR;
import p000X.C1289065j;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2M9;
import p000X.C88W;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class MessengerCoreEventsCreationComposerEntryPointImpl {
    public final Context A00;
    public final FbUserSession A01;
    public final EBB A02;
    public final ThreadSummary A03;

    @NeverInline
    public MessengerCoreEventsCreationComposerEntryPointImpl(Context context, FbUserSession fbUserSession, EBB ebb, ThreadSummary threadSummary) {
        C24750yX.A0G(ebb, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A02 = ebb;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = threadSummary;
    }

    public final boolean A00(ThreadSummary threadSummary, Capabilities capabilities) {
        ThreadKey threadKey;
        C24750yX.A0G(capabilities, 1);
        if (capabilities.A00(263)) {
            if (ThreadKey.A0m(threadSummary != null ? threadSummary.A0i : null)) {
                if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
                    C272118f.A01(67851);
                    return C18N.A1X(C1CO.A03(), 72343883672987893L);
                }
            }
            Long lA0j = null;
            if (threadSummary != null) {
                ThreadKey threadKey2 = threadSummary.A0i;
                if (threadKey2 != null && threadKey2.A06 == C2M9.A09 && (threadKey = threadSummary.A0g) != null) {
                    lA0j = AbstractC165617oR.A0j(threadKey);
                }
                long j = threadSummary.A06;
                if (C1289065j.A01(lA0j, j)) {
                    return ((C88W) C272118f.A01(67851)).A00(j);
                }
            }
        }
        return false;
    }
}
