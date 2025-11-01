package com.facebook.xapp.messaging.xma.event;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.C113955Wf;
import p000X.C18P;
import p000X.InterfaceC1519178w;
import p000X.InterfaceC872644c;
import p000X.InterfaceC875945w;

/* loaded from: classes5.dex */
public final class OnXmaCtaClicked implements InterfaceC872644c {
    public final InterfaceC1519178w A00;
    public final C113955Wf A01;
    public final Integer A02;

    @NeverInline
    public OnXmaCtaClicked(InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf, Integer num) {
        C18P.A1I(c113955Wf, interfaceC1519178w);
        this.A01 = c113955Wf;
        this.A00 = interfaceC1519178w;
        this.A02 = num;
    }

    public static void A00(InterfaceC1519178w interfaceC1519178w, InterfaceC875945w interfaceC875945w, C113955Wf c113955Wf, Integer num) {
        interfaceC875945w.Cjl(new OnXmaCtaClicked(interfaceC1519178w, c113955Wf, num));
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
