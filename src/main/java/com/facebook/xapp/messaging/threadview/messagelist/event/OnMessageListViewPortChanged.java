package com.facebook.xapp.messaging.threadview.messagelist.event;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.C24750yX;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnMessageListViewPortChanged implements InterfaceC872644c {
    public final int A00;
    public final int A01;
    public final ThreadKey A02;
    public final List A03;

    public OnMessageListViewPortChanged(ThreadKey threadKey, List list, int i, int i2) {
        C24750yX.A0G(threadKey, 1);
        this.A02 = threadKey;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = list;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
