package com.facebook.messaging.threadview.plugins.interfaceextensions.sendercontext.transition;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import p000X.AbstractC51872Rq;
import p000X.C2S0;
import p000X.C51912Ru;
import p000X.EnumC51922Rv;
import p000X.InterfaceC89594Fw;

/* loaded from: classes5.dex */
public final class SenderContextTransition {
    public final C51912Ru A00;
    public final InterfaceC89594Fw A01;
    public final InterfaceC89594Fw A02;

    public SenderContextTransition() {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        this.A01 = new C2S0(accelerateInterpolator, 170);
        this.A02 = new C2S0(new DecelerateInterpolator(), 170);
        this.A00 = new C51912Ru(250.0d, 30.0d);
    }
}
