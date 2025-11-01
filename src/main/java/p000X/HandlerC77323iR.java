package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class HandlerC77323iR extends Handler {
    public final int A00;
    public final C06E A01;
    public final Function1 A02;
    public final int A03;
    public final Function0 A04;
    public final boolean A05;

    public HandlerC77323iR(Looper looper, Function0 function0, Function1 function1, boolean z) {
        super(looper);
        this.A02 = function1;
        this.A04 = function0;
        this.A05 = z;
        this.A03 = 1;
        this.A00 = 2;
        this.A01 = new C06E();
        sendEmptyMessageDelayed(1, 500L);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        long j;
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i == this.A00) {
            C06E c06e = this.A01;
            Object obj = message.obj;
            C24750yX.A0B(obj);
            c06e.add(obj);
            return;
        }
        int i2 = this.A03;
        if (i == i2) {
            if (((Boolean) this.A04.invoke()).booleanValue()) {
                if (!this.A05) {
                    while (true) {
                        C06E c06e2 = this.A01;
                        if (c06e2.isEmpty()) {
                            break;
                        } else {
                            this.A02.invoke(c06e2.removeFirst());
                        }
                    }
                } else {
                    this.A02.invoke(this.A01);
                }
                j = 500;
            } else {
                j = 100;
            }
            sendEmptyMessageDelayed(i2, j);
        }
    }
}
