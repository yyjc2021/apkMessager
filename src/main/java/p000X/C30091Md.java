package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;

/* renamed from: X.1Md */
/* loaded from: classes2.dex */
public final class C30091Md {
    public final C4ER A00 = new C4ER() { // from class: X.1Me
        public C30101Me() {
        }

        @Override // p000X.C4ER
        public HandlerThread AIn(String str, int i, boolean z) {
            HandlerThread handlerThread;
            C30091Md c30091Md = this.A00;
            synchronized (c30091Md) {
                ArrayDeque arrayDeque = c30091Md.A03;
                try {
                    HandlerThread handlerThreadA01 = ((C1BC) c30091Md.A02.get()).A01("FastHandlerThreadFactory-idle");
                    handlerThreadA01.start();
                    arrayDeque.offer(handlerThreadA01);
                    handlerThread = (HandlerThread) arrayDeque.poll();
                    if (handlerThread == null) {
                        Preconditions.checkNotNull(handlerThread);
                        throw C0RU.createAndThrow();
                    }
                    if (handlerThread.getLooper() != null) {
                        new Handler(handlerThread.getLooper()).post(new Runnable() { // from class: X.1Mp
                            public static final String __redex_internal_original_name = "FbFastHandlerThreadFactory$2";
                            public final /* synthetic */ int A00;
                            public final /* synthetic */ HandlerThread A01;
                            public final /* synthetic */ String A02;

                            public RunnableC30201Mp(HandlerThread handlerThread2, String str2, int i2) {
                                str = str2;
                                i = i2;
                                handlerThread = handlerThread2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                Thread.currentThread().setName(str);
                                int i2 = i;
                                if (i2 >= 1) {
                                    AbstractC13400bm.A01(handlerThread.getThreadId(), i2, 1828159776);
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return handlerThread2;
        }
    };
    public final C0M4 A02 = new C271818c(16458);
    public final C0M4 A01 = new C271818c(16459);
    public final ArrayDeque A03 = new ArrayDeque(3);
}
