package com.facebook.onecamera.outputcontrollers.camera.basic;

import com.google.common.base.Preconditions;
import p000X.C54043Qmt;
import p000X.InterfaceC56103Rvt;
import p000X.InterfaceC56133RwY;
import p000X.InterfaceC56165Rx4;
import p000X.P2Y;
import p000X.P3B;
import p000X.P3F;
import p000X.P3M;

/* loaded from: classes10.dex */
public final class BasicCameraOutputController extends P3M implements InterfaceC56165Rx4 {
    public volatile C54043Qmt A00;

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        P3F p3f = InterfaceC56133RwY.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P3M) this).A00;
        Preconditions.checkNotNull(interfaceC56103Rvt);
        this.A00 = ((P2Y) ((InterfaceC56133RwY) interfaceC56103Rvt.AfJ(p3f))).A02;
    }

    @Override // p000X.InterfaceC56169Rx8
    public P3B Auv() {
        return InterfaceC56165Rx4.A00;
    }
}
