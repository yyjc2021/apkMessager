package com.facebook.messaging.events.plugins.threadview.eventssecondarydata;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC165637oT;
import p000X.AbstractC93744aC;
import p000X.C180548eO;
import p000X.C21096A8d;

/* loaded from: classes5.dex */
public final class EventsSecondaryData {
    public LiveData A00;
    public final Observer A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final C180548eO A04;
    public final AtomicBoolean A05;
    public final Context A06;

    public EventsSecondaryData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        AbstractC165637oT.A1P(context, fbUserSession, c180548eO);
        this.A06 = context;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A04 = c180548eO;
        this.A01 = new C21096A8d(this, 1);
        this.A05 = AbstractC93744aC.A10();
    }
}
