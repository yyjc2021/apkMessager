package com.facebook.xapp.messaging.threadlist.events;

import com.facebook.proxygen.LigerHttpResponseHandler;
import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes2.dex */
public final class OnInboxLoadStateUpdate implements InterfaceC872644c {
    public final String A00;
    public final String A01;
    public static final InterfaceC872644c A04 = new OnInboxLoadStateUpdate("loading", null);
    public static final InterfaceC872644c A03 = new OnInboxLoadStateUpdate("loaded", null);
    public static final InterfaceC872644c A02 = new OnInboxLoadStateUpdate(LigerHttpResponseHandler.DEFAULT_REASON, null);

    public OnInboxLoadStateUpdate(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
