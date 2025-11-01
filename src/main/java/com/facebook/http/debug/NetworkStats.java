package com.facebook.http.debug;

import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0Js;
import p000X.C18P;
import p000X.ECI;
import p000X.InterfaceC17960lN;

/* loaded from: classes9.dex */
public final class NetworkStats {
    public long A00;
    public final InterfaceC17960lN A01;
    public final Map A02 = AnonymousClass001.A0w();
    public final C0Js A03;

    public NetworkStats() {
        C0Js c0JsA0G = ECI.A0G();
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        this.A03 = c0JsA0G;
        this.A01 = interfaceC17960lNA0P;
        c0JsA0G.now();
        this.A00 = interfaceC17960lNA0P.now();
    }
}
