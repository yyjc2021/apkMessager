package com.facebook.messaging.channels.plugins.pause.memberpausedchannelhintcard;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C22724AqU;

/* loaded from: classes5.dex */
public final class MemberPausedChannelHintCardImplementation {
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;
    public MigColorScheme A03;

    public static final void A00(MemberPausedChannelHintCardImplementation memberPausedChannelHintCardImplementation) {
        ThreadSummary threadSummary = memberPausedChannelHintCardImplementation.A02;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17()) {
            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
            ThreadKey threadKey2 = threadSummary.A0g;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0O();
            }
            c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadKey2), String.valueOf(threadSummary.A06), C18O.A0g(threadKey), null, null, "paused_chat_member_view_bottom_sheet", "paused_chat_member_view_rendered", "thread_view", null, null));
        }
    }
}
