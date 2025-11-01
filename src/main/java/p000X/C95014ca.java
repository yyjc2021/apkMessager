package p000X;

import android.os.HandlerThread;
import android.os.Message;
import dalvik.annotation.optimization.NeverInline;
import java.util.Stack;

/* renamed from: X.4ca */
/* loaded from: classes4.dex */
public final class C95014ca implements InterfaceC877246m {
    public C1MK A00;
    public C95504dc A01;
    public C95504dc A02;
    public final InterfaceC88444Ad A03;
    public final AnonymousClass471 A04;
    public final AnonymousClass471 A05;
    public final InterfaceC89474Fi A06;
    public final C4J7 A07;
    public final C95004cZ A08;
    public final HandlerC95024cb A09;
    public final C94924cR A0A;

    public C95014ca(HandlerThread handlerThread, C1MK c1mk, InterfaceC88444Ad interfaceC88444Ad, AnonymousClass471 anonymousClass471, AnonymousClass471 anonymousClass4712, InterfaceC878847n interfaceC878847n, InterfaceC89474Fi interfaceC89474Fi, C4J7 c4j7, C95004cZ c95004cZ, C94924cR c94924cR) {
        this.A09 = new HandlerC95024cb(handlerThread.getLooper(), interfaceC878847n, this);
        this.A05 = anonymousClass471;
        this.A04 = anonymousClass4712;
        this.A08 = c95004cZ;
        this.A06 = interfaceC89474Fi;
        this.A07 = c4j7;
        this.A03 = interfaceC88444Ad;
        this.A0A = c94924cR;
        this.A00 = c1mk;
    }

    @Override // p000X.InterfaceC877246m
    public void Bmn(C1PK c1pk) {
        HandlerC95024cb handlerC95024cb = this.A09;
        HandlerC95024cb.A03(handlerC95024cb);
        C18N.A1C(handlerC95024cb, c1pk, 4);
    }

    @Override // p000X.InterfaceC877246m
    public void CjB(C1UH c1uh) {
        Message messageObtainMessage;
        HandlerC95024cb handlerC95024cb = this.A09;
        if (handlerC95024cb.A06.A06.Alh()) {
            synchronized (handlerC95024cb.A04) {
                Stack stack = handlerC95024cb.A02;
                if (stack == null) {
                    stack = new Stack();
                    handlerC95024cb.A02 = stack;
                }
                stack.push(c1uh);
            }
            messageObtainMessage = handlerC95024cb.obtainMessage(8);
        } else {
            messageObtainMessage = handlerC95024cb.obtainMessage(1, c1uh);
        }
        handlerC95024cb.sendMessageAtFrontOfQueue(messageObtainMessage);
        HandlerC95024cb.A04(handlerC95024cb, c1uh.A07, "event.queued", c1uh.A09, c1uh.A0A);
    }

    @Override // p000X.InterfaceC877246m
    public void CjC(C1UH c1uh) {
        boolean z;
        HandlerC95024cb handlerC95024cb = this.A09;
        HandlerC95024cb.A04(handlerC95024cb, c1uh.A07, "event.queued", c1uh.A09, c1uh.A0A);
        C95014ca c95014ca = handlerC95024cb.A06;
        if (!c95014ca.A06.Alh()) {
            handlerC95024cb.sendMessage(handlerC95024cb.obtainMessage(1, 1, 0, c1uh));
            return;
        }
        synchronized (handlerC95024cb.A05) {
            C3LO c3loA00 = handlerC95024cb.A01;
            if (c3loA00 == null || c3loA00.A06 || c3loA00.A07.length <= c3loA00.A02 || c3loA00.A08.length <= c3loA00.A01) {
                c3loA00 = C3LO.A00(c95014ca.A0A, c95014ca.A07.A8G());
                handlerC95024cb.A01 = c3loA00;
                z = true;
            } else {
                z = false;
            }
            if (c3loA00.A06 || c3loA00.A07.length <= c3loA00.A02 || c3loA00.A08.length <= c3loA00.A01) {
                throw AnonymousClass001.A0P(C18M.A00(680));
            }
            long j = c1uh.A00;
            long j2 = c3loA00.A04.A00(j).A01;
            c1uh.A02 = j2;
            c1uh.A01 = j2;
            if (j == -2 || j == -4) {
                C1UH[] c1uhArr = c3loA00.A08;
                int i = c3loA00.A01;
                c1uhArr[i] = c1uh;
                c3loA00.A01 = i + 1;
                c3loA00.A05 = true;
            } else {
                C1UH[] c1uhArr2 = c3loA00.A07;
                int i2 = c3loA00.A02;
                c1uhArr2[i2] = c1uh;
                c3loA00.A02 = i2 + 1;
            }
            if (z) {
                handlerC95024cb.sendMessage(handlerC95024cb.obtainMessage(1, 2, 0, handlerC95024cb.A01));
            }
        }
    }

    @Override // p000X.InterfaceC877246m
    @NeverInline
    public void DCT(C1UG c1ug) {
        HandlerC95024cb handlerC95024cb = this.A09;
        HandlerC95024cb.A03(handlerC95024cb);
        if (c1ug != null) {
            handlerC95024cb.sendMessage(handlerC95024cb.obtainMessage(3, c1ug));
        } else {
            C0OO.A01(c1ug, "Cannot start a session with null batchSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC877246m
    public void DFy() {
        HandlerC95024cb handlerC95024cb = this.A09;
        HandlerC95024cb.A03(handlerC95024cb);
        handlerC95024cb.sendMessage(handlerC95024cb.obtainMessage(9));
    }
}
