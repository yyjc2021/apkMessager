package com.facebook.xapp.messaging.threadview.theme.event;

import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class OnThemeChanged implements InterfaceC872644c {
    public final ThreadThemeInfo A00;

    public OnThemeChanged(ThreadThemeInfo threadThemeInfo) {
        this.A00 = threadThemeInfo;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadview.theme.event.OnThemeChanged";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
