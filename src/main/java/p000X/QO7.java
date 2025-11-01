package p000X;

import android.opengl.EGL14;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import org.webrtc.EglBase$Context;
import org.webrtc.EglBase10Impl;
import org.webrtc.ThreadUtils;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QO7 {
    public List A00;
    public Map A01;
    public InterfaceC56222RyQ A02;
    public HandlerC51349OrS A03;

    public static QO7 A00(EglBase$Context eglBase$Context, int[] iArr) {
        HandlerC51349OrS handlerC51349OrS = new HandlerC51349OrS(AbstractC50863Ofy.A0L(AbstractC50864Ofz.A0V("EglThread")));
        handlerC51349OrS.A00 = AnonymousClass001.A0S();
        handlerC51349OrS.A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC56222RyQ interfaceC56222RyQ = (InterfaceC56222RyQ) ThreadUtils.invokeAtFrontUninterruptibly(handlerC51349OrS, new CallableC51116OkM(iArr, eglBase$Context, 19));
        QO7 qo7 = new QO7();
        qo7.A01 = AnonymousClass001.A0w();
        qo7.A00 = AnonymousClass001.A0t();
        qo7.A03 = handlerC51349OrS;
        qo7.A02 = interfaceC56222RyQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qo7;
    }

    public InterfaceC56097Rvm A01() {
        InterfaceC56222RyQ interfaceC56222RyQ = this.A02;
        QB4 qb4 = QB4.$redex_init_class;
        if (interfaceC56222RyQ == null) {
            return new C55143Raz(null, InterfaceC56097Rvm.A03);
        }
        if (interfaceC56222RyQ instanceof C55141Raw) {
            C55141Raw c55141Raw = (C55141Raw) interfaceC56222RyQ;
            C55143Raz c55143Raz = new C55143Raz();
            c55143Raz.A00 = EGL14.EGL_NO_SURFACE;
            c55143Raz.A01 = c55141Raw;
            c55141Raw.retain();
            return c55143Raz;
        }
        if (!(interfaceC56222RyQ instanceof C55142Rax)) {
            throw AnonymousClass001.A0L("Unrecognized EglConnection");
        }
        C55142Rax c55142Rax = (C55142Rax) interfaceC56222RyQ;
        EglBase10Impl eglBase10Impl = new EglBase10Impl();
        eglBase10Impl.A00 = EGL10.EGL_NO_SURFACE;
        eglBase10Impl.A01 = c55142Rax;
        c55142Rax.retain();
        return eglBase10Impl;
    }
}
