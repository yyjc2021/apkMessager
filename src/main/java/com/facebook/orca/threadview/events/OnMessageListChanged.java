package com.facebook.orca.threadview.events;

import java.util.List;
import p000X.C24750yX;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnMessageListChanged implements InterfaceC872644c {
    public final List A00;

    public OnMessageListChanged(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.orca.threadview.events.OnMessageListChanged";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
