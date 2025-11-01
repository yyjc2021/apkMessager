package com.facebook.messaging.montage.msys.plugins.storiesthreadviewdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class StoriesThreadViewData {
    public final C273418w A00;
    public final C273418w A01;
    public final C180548eO A02;
    public final AtomicBoolean A03;
    public final Context A04;

    public StoriesThreadViewData(Context context, FbUserSession fbUserSession, C180548eO c180548eO) {
        C18Q.A0W(context, fbUserSession, c180548eO);
        this.A04 = context;
        this.A02 = c180548eO;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65743);
        this.A01 = C273518x.A00(16436);
        this.A03 = AbstractC93744aC.A10();
    }
}
