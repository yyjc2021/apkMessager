package com.facebook.xapp.messaging.events.common.threadview.threadlifecycle;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes4.dex */
public final class OnThreadVisible implements InterfaceC872644c {
    public final ThreadKey A00;

    public OnThreadVisible(ThreadKey threadKey) {
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
