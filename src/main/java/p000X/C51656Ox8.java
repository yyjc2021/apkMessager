package p000X;

import android.os.Handler;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ox8 */
/* loaded from: classes10.dex */
public final class C51656Ox8 extends P3Z {
    public final /* synthetic */ C54349R1w A00;
    public final /* synthetic */ SettableFuture A01;

    public C51656Ox8(Handler handler, InterfaceC22158Agm interfaceC22158Agm, R7O r7o, C54349R1w c54349R1w, SettableFuture settableFuture) {
        this.A00 = c54349R1w;
        this.A01 = settableFuture;
        super.A01 = interfaceC22158Agm;
        super.A00 = handler;
        this.A02 = r7o;
        this.A04 = false;
        this.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
