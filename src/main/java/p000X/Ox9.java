package p000X;

import android.os.Handler;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Ox9 extends P3Z {

    /* renamed from: $t */
    public final int f3104$t;
    public final Object A00;

    public Ox9(Handler handler, R7O r7o, C54349R1w c54349R1w) {
        this.f3104$t = 4;
        this.A00 = c54349R1w;
        this.A01 = null;
        super.A00 = handler;
        this.A02 = r7o;
        this.A04 = true;
        this.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Ox9(Handler handler, InterfaceC22158Agm interfaceC22158Agm, R7O r7o, C54349R1w c54349R1w, int i) {
        boolean z;
        this.f3104$t = i;
        switch (i) {
            case 0:
                z = false;
                this.A00 = c54349R1w;
                this.A01 = interfaceC22158Agm;
                super.A00 = handler;
                this.A02 = r7o;
                this.A04 = true;
                break;
            case 1:
                z = true;
                this.A00 = c54349R1w;
                this.A01 = interfaceC22158Agm;
                super.A00 = handler;
                this.A02 = r7o;
                this.A04 = z;
                break;
            default:
                z = false;
                this.A00 = c54349R1w;
                this.A01 = interfaceC22158Agm;
                super.A00 = handler;
                this.A02 = r7o;
                this.A04 = z;
                break;
        }
        this.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
