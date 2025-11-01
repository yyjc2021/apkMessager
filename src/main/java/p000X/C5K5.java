package p000X;

import android.os.HandlerThread;
import com.facebook.stash.core.Stash;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.5K5 */
/* loaded from: classes4.dex */
public final class C5K5 {
    public C52832PuB A00;

    public C5K5(Stash stash, C96274f8 c96274f8, List list) {
        C52832PuB c52832PuB;
        C24750yX.A0G(c96274f8, 2);
        if (c96274f8.A05) {
            c52832PuB = new C52832PuB();
            c52832PuB.A02 = stash;
            c52832PuB.A03 = c96274f8;
            c52832PuB.A05 = list;
            HandlerThread handlerThread = new HandlerThread("signal_store_handler_thread");
            AbstractC11190Tg.A00(handlerThread);
            c52832PuB.A01 = handlerThread;
            c52832PuB.A04 = AnonymousClass001.A0x();
            c52832PuB.A07 = new AtomicReference(C18N.A10());
            c52832PuB.A00 = AnonymousClass001.A0A(handlerThread);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c52832PuB = null;
        }
        this.A00 = c52832PuB;
    }
}
