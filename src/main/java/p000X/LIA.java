package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.util.Collections;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LIA extends Handler {
    public final /* synthetic */ C48985NeW A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LIA(Looper looper, C48985NeW c48985NeW) {
        super(looper);
        this.A00 = c48985NeW;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            throw AbstractC10760Rg.A03(AbstractC93724aA.A00(119), i);
        }
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) message.obj;
        C48985NeW c48985NeW = this.A00;
        C153067Dr c153067Dr = new C153067Dr(c48985NeW.A03, byteArrayOutputStream);
        c153067Dr.A00 = byteArrayOutputStream;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC89934Hl interfaceC89934Hl = c48985NeW.A05;
        Integer num = c48985NeW.A04.A08;
        Iterator it = Collections.singletonList(c153067Dr).iterator();
        C40U c40u = new C40U(new C48986NeX(), interfaceC89934Hl, c48985NeW.A06, c48985NeW.A07, num, it);
        while (c40u.A00.hasNext()) {
            c40u.A00();
        }
    }
}
