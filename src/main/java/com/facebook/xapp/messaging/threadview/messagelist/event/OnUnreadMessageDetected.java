package com.facebook.xapp.messaging.threadview.messagelist.event;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.C144826pS;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnUnreadMessageDetected implements InterfaceC872644c {
    public final ThreadKey A00;
    public final C144826pS A01;

    public OnUnreadMessageDetected(ThreadKey threadKey, C144826pS c144826pS) {
        this.A00 = threadKey;
        this.A01 = c144826pS;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
