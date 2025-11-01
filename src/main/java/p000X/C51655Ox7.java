package p000X;

import android.os.Handler;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ox7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51655Ox7 extends P3S {

    /* renamed from: $t */
    public final int f3103$t;
    public final Object A00;

    public C51655Ox7(Handler handler, C54349R1w c54349R1w) {
        this.f3103$t = 0;
        this.A00 = c54349R1w;
        this.A01 = null;
        super.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C51655Ox7(Handler handler, InterfaceC22084AfR interfaceC22084AfR, C54349R1w c54349R1w, int i) {
        this.f3103$t = i;
        this.A00 = c54349R1w;
        this.A01 = interfaceC22084AfR;
        super.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
