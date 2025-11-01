package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: X.8tM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tM extends Handler {
    public long A00;
    public long A01;
    public long A02;
    public EnumC77263iL A03;
    public final InterfaceC22258Aie A04;

    public C8tM(Looper looper, InterfaceC22258Aie interfaceC22258Aie) {
        super(looper);
        this.A04 = interfaceC22258Aie;
        this.A02 = -1L;
        this.A01 = -1L;
        this.A00 = -1L;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        if (message.what == 1) {
            InterfaceC22258Aie interfaceC22258Aie = this.A04;
            interfaceC22258Aie.BgV(this.A03, this.A02, this.A00);
            interfaceC22258Aie.BgU(null, this.A03, this.A01, this.A00);
            this.A02 = -1L;
            this.A01 = -1L;
            this.A00 = -1L;
        }
    }
}
