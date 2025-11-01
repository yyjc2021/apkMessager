package com.facebook.messaging.communitymessaging.plugins.communitycontainers.menuitems.mutecommunitymenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C0X0;
import p000X.C272118f;
import p000X.C30394ELd;
import p000X.EnumC81693qi;

/* loaded from: classes7.dex */
public final class MuteCommunityMenuItemImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ThreadSummary A03;

    public final void A00() {
        C272118f.A01(83024);
        ThreadSummary threadSummary = this.A03;
        long j = threadSummary.A06;
        ThreadKey threadKey = threadSummary.A0i;
        long jA0w = threadKey.A0w();
        MuteCommunityNotificationDialogFragment.A0A.A01(this.A01, threadKey, String.valueOf(j), jA0w);
        C30394ELd.A00(EnumC81693qi.A1I, this.A02, jA0w);
    }
}
