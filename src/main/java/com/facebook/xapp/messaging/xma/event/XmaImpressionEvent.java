package com.facebook.xapp.messaging.xma.event;

import java.util.List;
import p000X.C113955Wf;
import p000X.C24750yX;
import p000X.InterfaceC872644c;

/* loaded from: classes5.dex */
public final class XmaImpressionEvent implements InterfaceC872644c {
    public final C113955Wf A00;
    public final Integer A01;

    public XmaImpressionEvent(C113955Wf c113955Wf, Integer num) {
        C24750yX.A0G(c113955Wf, 1);
        this.A00 = c113955Wf;
        this.A01 = num;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.xma.event.XmaImpressionEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
