package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.2we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64812we implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f282$t;
    public final Object A00;

    public C64812we(Object obj, int i) {
        this.f282$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        if (this.f282$t == 0) {
            C64802wd c64802wd = (C64802wd) obj;
            return C1E6.A09(Boolean.valueOf(c64802wd != null && (c64802wd.A02 || c64802wd.A01)));
        }
        C1XT c1xt = (C1XT) this.A00;
        Boolean bool = (Boolean) obj;
        C1XN c1xn = c1xt.A0B;
        C0M4 c0m4 = c1xn.A00.A00;
        c1xn.A06((UserFlowLogger) c0m4.get(), "unregister_result", String.valueOf(bool));
        if (bool == null || !bool.booleanValue()) {
            c1xn.A04((UserFlowLogger) c0m4.get(), "remove peer device not successful");
        } else {
            c1xn.A01((UserFlowLogger) c0m4.get());
        }
        return c1xt.A04();
    }
}
