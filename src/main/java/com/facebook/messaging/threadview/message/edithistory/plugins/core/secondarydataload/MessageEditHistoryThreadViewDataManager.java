package com.facebook.messaging.threadview.message.edithistory.plugins.core.secondarydataload;

import android.content.Context;
import p000X.AbstractC90674Kz;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C6TP;
import p000X.C97L;

/* loaded from: classes5.dex */
public final class MessageEditHistoryThreadViewDataManager {
    public final C180548eO A00;
    public final C97L A01;
    public final C6TP A02;
    public final Context A03;
    public final AbstractC90674Kz A04;

    public MessageEditHistoryThreadViewDataManager(Context context, AbstractC90674Kz abstractC90674Kz, C180548eO c180548eO) {
        C18Q.A0W(context, c180548eO, abstractC90674Kz);
        this.A03 = context;
        this.A00 = c180548eO;
        this.A04 = abstractC90674Kz;
        this.A02 = (C6TP) abstractC90674Kz.A00(67530);
        this.A01 = new C97L(this);
    }
}
