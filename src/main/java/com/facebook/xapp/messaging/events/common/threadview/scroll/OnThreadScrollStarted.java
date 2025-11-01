package com.facebook.xapp.messaging.events.common.threadview.scroll;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.AbstractC22351AkC;
import p000X.C24750yX;
import p000X.InterfaceC872644c;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class OnThreadScrollStarted implements InterfaceC872644c {
    public ThreadKey A00;

    public OnThreadScrollStarted(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return AbstractC22351AkC.A00(483);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
