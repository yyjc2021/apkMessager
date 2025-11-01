package p000X;

import android.os.HandlerThread;
import android.os.Message;
import dalvik.annotation.optimization.NeverInline;
import java.util.Stack;

/* renamed from: X.4eM */
/* loaded from: classes4.dex */
public final class C4eM {
    public C96064ef A00;
    public C96064ef A01;
    public final InterfaceC88444Ad A02;
    public final AnonymousClass471 A03;
    public final InterfaceC89474Fi A04;
    public final C95874eJ A05;
    public final HandlerC95954eU A06;

    @NeverInline
    public C4eM(HandlerThread handlerThread, InterfaceC88444Ad interfaceC88444Ad, AnonymousClass471 anonymousClass471, InterfaceC878847n interfaceC878847n, InterfaceC89474Fi interfaceC89474Fi, C95874eJ c95874eJ, Integer num) {
        this.A06 = new HandlerC95954eU(handlerThread.getLooper(), interfaceC878847n, this, num);
        this.A03 = anonymousClass471;
        this.A05 = c95874eJ;
        this.A04 = interfaceC89474Fi;
        this.A02 = interfaceC88444Ad;
    }

    public void A00(C1UH c1uh) {
        Message messageObtainMessage;
        HandlerC95954eU handlerC95954eU = this.A06;
        if (handlerC95954eU.A09.A04.Alh()) {
            synchronized (handlerC95954eU.A06) {
                Stack stack = handlerC95954eU.A03;
                if (stack == null) {
                    stack = new Stack();
                    handlerC95954eU.A03 = stack;
                }
                stack.push(c1uh);
            }
            messageObtainMessage = handlerC95954eU.obtainMessage(8);
        } else {
            messageObtainMessage = handlerC95954eU.obtainMessage(1, c1uh);
        }
        handlerC95954eU.sendMessageAtFrontOfQueue(messageObtainMessage);
        HandlerC95954eU.A06(handlerC95954eU, c1uh.A07, "event.queued", c1uh.A09, c1uh.A0A);
    }

    @NeverInline
    public void A01(C1UG c1ug) {
        HandlerC95954eU handlerC95954eU = this.A06;
        HandlerC95954eU.A05(handlerC95954eU);
        if (c1ug != null) {
            handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(3, c1ug));
        } else {
            C0OO.A01(c1ug, "Cannot start a session with null batchSession");
            throw C0RU.createAndThrow();
        }
    }
}
