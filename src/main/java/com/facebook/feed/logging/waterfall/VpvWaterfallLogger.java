package com.facebook.feed.logging.waterfall;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1CO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class VpvWaterfallLogger {
    public boolean A00;
    public final InterfaceC90164Io A05;
    public final List A06;
    public final InterfaceC17960lN A07;
    public final C273418w A04 = C273318u.A00(16425);
    public final C273418w A02 = C273318u.A00(98420);
    public final C273418w A01 = C273518x.A00(65727);
    public final C273418w A03 = C273518x.A00(65723);

    public VpvWaterfallLogger() {
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A07 = interfaceC17960lNA0P;
        interfaceC17960lNA0P.now();
        this.A06 = AnonymousClass001.A0t();
        this.A05 = interfaceC90164IoA08;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A00 = mobileConfigUnsafeContext.Ac4(36310911948949212L);
        mobileConfigUnsafeContext.Ac4(36310911948883675L);
    }
}
