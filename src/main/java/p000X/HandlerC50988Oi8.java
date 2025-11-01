package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.fury.context.ReqContext;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Oi8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC50988Oi8 extends Handler {
    public final C50905Ogl A00;
    public final AtomicReference A01;
    public final InterfaceC22337Ajy A02;
    public volatile int A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC50988Oi8(Looper looper, InterfaceC22337Ajy interfaceC22337Ajy, C50905Ogl c50905Ogl) {
        super(looper);
        if (looper == null) {
            C24750yX.A0F(looper);
        }
        this.A02 = interfaceC22337Ajy;
        this.A00 = c50905Ogl;
        this.A01 = AbstractC50863Ofy.A19(EnumC51005OiP.A04);
    }

    public static final void A00(HandlerC50988Oi8 handlerC50988Oi8) {
        AtomicReference atomicReference = handlerC50988Oi8.A01;
        if (atomicReference.get() == EnumC51005OiP.A04) {
            AbstractC103564sq.A03("PlayedForThreeSecondsDetectingHandler", "PlayedForThreeSeconds status shouldn't be unknown when attempting to send event", C18N.A1Z());
            return;
        }
        Object obj = atomicReference.get();
        EnumC51005OiP enumC51005OiP = EnumC51005OiP.A02;
        if (obj != enumC51005OiP) {
            int iAhp = handlerC50988Oi8.A02.Ahp();
            if (iAhp - handlerC50988Oi8.A03 >= 3000) {
                C50905Ogl c50905Ogl = handlerC50988Oi8.A00;
                c50905Ogl.A0P.BgZ(iAhp, handlerC50988Oi8.A03);
                c50905Ogl.A0Q.Cdi();
                atomicReference.set(enumC51005OiP);
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        ReqContext reqContextA04 = C03H.A04("PlayedForThreeSecondsDetectingHandler", 0);
        try {
            if (message.what == 2) {
                A00(this);
                if (this.A01.get() == EnumC51005OiP.A03) {
                    AbstractC50865Og0.A1L(this);
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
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
