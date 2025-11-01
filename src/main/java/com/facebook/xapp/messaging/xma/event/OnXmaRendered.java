package com.facebook.xapp.messaging.xma.event;

import java.util.List;
import p000X.C113955Wf;
import p000X.C24750yX;
import p000X.InterfaceC872644c;
import p000X.InterfaceC875945w;

/* loaded from: classes5.dex */
public final class OnXmaRendered implements InterfaceC872644c {
    public final C113955Wf A00;

    public OnXmaRendered(C113955Wf c113955Wf) {
        C24750yX.A0G(c113955Wf, 1);
        this.A00 = c113955Wf;
    }

    public static void A00(InterfaceC875945w interfaceC875945w, C113955Wf c113955Wf) {
        interfaceC875945w.Cjl(new OnXmaRendered(c113955Wf));
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.xma.event.OnXmaRendered";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
