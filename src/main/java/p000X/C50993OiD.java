package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.fury.context.ReqContext;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.OiD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50993OiD implements Handler.Callback {
    public final Handler A00;
    public final InterfaceC22337Ajy A01;
    public final InterfaceC56021RuR A02;
    public final InterfaceC56084RvZ A03;
    public final String A04;
    public final AtomicBoolean A05;
    public final boolean A06;
    public final Thread A07;

    public C50993OiD(Looper looper, InterfaceC22337Ajy interfaceC22337Ajy, InterfaceC56021RuR interfaceC56021RuR, InterfaceC56084RvZ interfaceC56084RvZ, String str, boolean z) {
        C24750yX.A0G(looper, 3);
        this.A01 = interfaceC22337Ajy;
        this.A04 = str;
        this.A02 = interfaceC56021RuR;
        this.A03 = interfaceC56084RvZ;
        this.A06 = z;
        Handler handler = new Handler(looper, this);
        this.A00 = handler;
        Thread threadA0x = AbstractC50863Ofy.A0x(handler);
        C24750yX.A0C(threadA0x);
        this.A07 = threadA0x;
        this.A05 = AbstractC93744aC.A10();
    }

    public static final void A00(C50993OiD c50993OiD, Runnable runnable) {
        Runnable runnableA01 = C0w1.A01(runnable, "GrootPlayerLogger", 0);
        if (Thread.currentThread() == c50993OiD.A07) {
            runnableA01.run();
        } else {
            c50993OiD.A00.post(runnableA01);
        }
    }

    public final void A01(String str) {
        if (this.A02.BSA() > 0) {
            AbstractC103564sq.A02("GrootPlayerLogger", "PlayerId %d end heartbeat for vid %s, reason: %s", AbstractC50864Ofz.A0s(this.A01), this.A04, str);
            this.A00.removeMessages(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:3:0x000a, B:5:0x000f, B:7:0x001e, B:9:0x0026, B:11:0x002c, B:13:0x004f, B:14:0x005e, B:16:0x0062), top: B:25:0x000a }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        ReqContext reqContextA04 = C03H.A04("GrootPlayerLogger", 0);
        try {
            if (message.what == 1) {
                Object obj = message.obj;
                AbstractC44810L6p.A1J(obj);
                String str = (String) obj;
                AtomicBoolean atomicBoolean = this.A05;
                if (!atomicBoolean.get()) {
                    InterfaceC22337Ajy interfaceC22337Ajy = this.A01;
                    if (interfaceC22337Ajy.isPlaying() && interfaceC22337Ajy.Bbl()) {
                        String strA03 = C50994OiE.A01.A03(interfaceC22337Ajy.Apv());
                        AbstractC103564sq.A02("GrootPlayerLogger", "Heartbeat: vid %s, reason: %s", this.A04, str);
                        InterfaceC56021RuR interfaceC56021RuR = this.A02;
                        interfaceC22337Ajy.Ahp();
                        interfaceC56021RuR.Bfs(str, strA03);
                        if (!atomicBoolean.get()) {
                            Handler handler = this.A00;
                            handler.sendMessageDelayed(handler.obtainMessage(1, str), interfaceC56021RuR.BSA());
                        }
                    } else if (this.A06) {
                        A01("not playing state");
                    }
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            return true;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
