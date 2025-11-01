package com.facebook.messaging.customthreads.plugins.core.customize.threadsettingsactionbutton;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C209469xc;
import p000X.C273418w;
import p000X.EnumC34141dR;
import p000X.GE9;
import p000X.InterfaceC30126E9m;
import p000X.InterfaceC30127E9n;
import p000X.ViewOnClickListenerC34480GaA;

/* loaded from: classes7.dex */
public final class ThreadSettingsCustomizeChatActionButton {
    public long A00;
    public C273418w A01;
    public ThreadKey A02;
    public ThreadSummary A03;
    public InterfaceC30126E9m A04;
    public InterfaceC30127E9n A05;
    public Capabilities A06;

    public final C209469xc A00() {
        boolean zA01 = ((GE9) C273418w.A0D(this.A01)).A01(this.A02);
        int i = zA01 ? 2132034334 : 2132034475;
        return new C209469xc(null, new ViewOnClickListenerC34480GaA(0, this, zA01), EnumC34141dR.A2b, i, i, true, false, false);
    }
}
