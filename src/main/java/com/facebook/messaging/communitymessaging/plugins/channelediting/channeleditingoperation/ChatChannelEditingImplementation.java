package com.facebook.messaging.communitymessaging.plugins.channelediting.channeleditingoperation;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22358AkJ;
import p000X.C22724AqU;
import p000X.E9M;

/* loaded from: classes6.dex */
public final class ChatChannelEditingImplementation {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public E9M A03;

    public static final void A00(ThreadSummary threadSummary, Long l, String str, String str2, String str3, String str4) {
        ThreadKey threadKey;
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        Long lA0j = null;
        String strA0z = AbstractC22358AkJ.A0z(l);
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
            lA0j = AbstractC165617oR.A0j(threadKey);
        }
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0z, str, String.valueOf(lA0j), null, str4, str3, "thread_edit", str2, null, null));
    }
}
