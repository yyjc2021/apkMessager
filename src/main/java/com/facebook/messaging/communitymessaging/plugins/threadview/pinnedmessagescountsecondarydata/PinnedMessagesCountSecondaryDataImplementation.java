package com.facebook.messaging.communitymessaging.plugins.threadview.pinnedmessagescountsecondarydata;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93764aE;
import p000X.C180548eO;
import p000X.C21096A8d;
import p000X.C271918d;
import p000X.C27374Ctn;

/* loaded from: classes5.dex */
public final class PinnedMessagesCountSecondaryDataImplementation {
    public final LiveData A00;
    public final Observer A01;
    public final C180548eO A02;
    public final Context A03;
    public final FbUserSession A04;
    public final ThreadKey A05;
    public final C27374Ctn A06;

    public PinnedMessagesCountSecondaryDataImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        AbstractC93764aE.A0k(1, context, fbUserSession, c180548eO);
        this.A03 = context;
        this.A05 = threadKey;
        this.A04 = fbUserSession;
        this.A02 = c180548eO;
        C271918d.A00(83081).get();
        C27374Ctn c27374Ctn = new C27374Ctn(context, fbUserSession, threadKey, null);
        this.A06 = c27374Ctn;
        this.A00 = Transformations.distinctUntilChanged(c27374Ctn.A04);
        this.A01 = new C21096A8d(this, 0);
    }
}
