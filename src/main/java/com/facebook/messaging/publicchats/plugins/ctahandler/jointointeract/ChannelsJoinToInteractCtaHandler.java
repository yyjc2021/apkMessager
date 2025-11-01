package com.facebook.messaging.publicchats.plugins.ctahandler.jointointeract;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C118315hS;
import p000X.C209359xQ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C8YU;
import p000X.InterfaceC187018r0;
import p000X.RunnableC21611ATj;

/* loaded from: classes5.dex */
public final class ChannelsJoinToInteractCtaHandler {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(View view, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(c8yu, 4);
        if (interfaceC187018r0 == null || threadKey == null) {
            return;
        }
        C273418w.A0G(this.A01);
        C118315hS.A08(1, 141, threadKey.A04);
        C209359xQ c209359xQ = new C209359xQ(null, null, "xma_action_open_public_channel_join_to_interact_bottomsheet");
        c209359xQ.A00.putString("extra_thread_entrypoint", c8yu.A01("thread_entrypoint", ""));
        C273418w.A0E(this.A02).execute(new RunnableC21611ATj(view, c209359xQ, interfaceC187018r0));
    }
}
