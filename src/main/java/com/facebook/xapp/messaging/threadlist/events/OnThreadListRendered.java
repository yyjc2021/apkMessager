package com.facebook.xapp.messaging.threadlist.events;

import java.util.List;
import p000X.C45201yg;
import p000X.InterfaceC872644c;

/* loaded from: classes2.dex */
public final class OnThreadListRendered implements InterfaceC872644c {
    public final C45201yg A00;
    public final List A01;

    public OnThreadListRendered(C45201yg c45201yg, List list) {
        this.A00 = c45201yg;
        this.A01 = list;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
