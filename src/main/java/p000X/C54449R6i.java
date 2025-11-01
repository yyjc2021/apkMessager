package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.R6i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54449R6i implements InterfaceC55984Rtl, Handler.Callback {
    public Handler A00;
    public InterfaceC55993Rtu A01;
    public C54137Qq0 A02;
    public AtomicBoolean A03;

    private void A00(Long l) {
        if (this.A03.get()) {
            return;
        }
        try {
            AbstractC53794QbQ.A01("StandaloneMediaGraphRendererSession.render");
            this.A02.A03(this, l);
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    @Override // p000X.InterfaceC55984Rtl
    public InterfaceC55993Rtu AyT() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55984Rtl
    public void Cpu(Context context) {
        Cpv(null, null, false);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void Cpv(Context context, Long l, boolean z) {
        if (this.A03.get()) {
            return;
        }
        this.A02.A04.CE9();
        Handler handler = this.A00;
        Message messageObtain = l != null ? Message.obtain(handler, 1, l) : Message.obtain(handler, 1);
        C06D.A02(messageObtain);
        if (z) {
            handler.removeMessages(1);
        }
        handler.sendMessage(messageObtain);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void Cpz() {
        A00(null);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void D1E(InterfaceC56156Rwv interfaceC56156Rwv) {
        this.A02.A02(interfaceC56156Rwv);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void DIl(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A02.A01(i, i2, i3, i4, i5, z);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            A00((Long) message.obj);
        }
        return true;
    }

    @Override // p000X.InterfaceC55984Rtl
    public void pause() {
        if (this.A03.get()) {
            return;
        }
        C54137Qq0 c54137Qq0 = this.A02;
        boolean z = c54137Qq0.A05;
        QjH qjH = c54137Qq0.A03;
        if (!z) {
            qjH.A02();
        } else if (qjH.A0D) {
            qjH.A0G = true;
        }
        c54137Qq0.A01.sendEmptyMessage(2);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void release() {
        if (AbstractC44812L6r.A1Y(this.A03)) {
            this.A02.A01.sendEmptyMessage(3);
        }
    }

    @Override // p000X.InterfaceC55984Rtl
    public void resume() {
        if (this.A03.get()) {
            return;
        }
        this.A02.A01.sendEmptyMessage(1);
    }
}
