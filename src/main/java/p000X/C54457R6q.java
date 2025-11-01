package p000X;

import android.os.Handler;
import android.view.Choreographer;
import java.util.concurrent.TimeUnit;

/* renamed from: X.R6q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54457R6q implements InterfaceC55934Rsl {
    public long A00;
    public final ChoreographerFrameCallbackC54147Qx9 A01;
    public final Handler A02;
    public final Runnable A03;
    public volatile Choreographer A04;
    public volatile InterfaceC55686Rmn A05;
    public volatile Long A06;
    public volatile boolean A07;

    public C54457R6q(Handler handler) {
        this.A07 = false;
        this.A03 = new RunnableC54769RMn(this);
        this.A01 = new ChoreographerFrameCallbackC54147Qx9(this);
        this.A02 = handler;
    }

    public static void A00(C54457R6q c54457R6q) {
        if (c54457R6q.A04 == null) {
            c54457R6q.A02.post(c54457R6q.A03);
        } else {
            c54457R6q.A03.run();
        }
    }

    @Override // p000X.InterfaceC55934Rsl
    public void C6u() {
        if (this.A06 != null) {
            A00(this);
        }
    }

    @Override // p000X.InterfaceC55934Rsl
    public void D5F(Integer num) {
        Long lValueOf;
        if (num == null) {
            lValueOf = null;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue <= 0) {
                throw AnonymousClass001.A0L("Target FPS must be greater than 0");
            }
            lValueOf = Long.valueOf(TimeUnit.NANOSECONDS.convert(1L, TimeUnit.SECONDS) / iIntValue);
        }
        this.A06 = lValueOf;
    }

    @Override // p000X.InterfaceC55934Rsl
    public void DBf(InterfaceC55686Rmn interfaceC55686Rmn) {
        this.A05 = interfaceC55686Rmn;
        this.A07 = false;
    }

    @Override // p000X.InterfaceC55934Rsl
    public void onFrameAvailable() {
        if (this.A06 != null) {
            A00(this);
            return;
        }
        InterfaceC55686Rmn interfaceC55686Rmn = this.A05;
        if (interfaceC55686Rmn != null) {
            interfaceC55686Rmn.Cpw();
        }
    }

    @Override // p000X.InterfaceC55934Rsl
    public void stop() {
        this.A07 = true;
        this.A05 = null;
    }

    public C54457R6q() {
        this.A07 = false;
        this.A03 = new RunnableC54769RMn(this);
        this.A01 = new ChoreographerFrameCallbackC54147Qx9(this);
        this.A02 = AnonymousClass001.A09();
    }
}
