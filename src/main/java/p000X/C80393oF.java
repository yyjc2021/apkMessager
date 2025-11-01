package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import java.util.ArrayDeque;

/* renamed from: X.3oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80393oF {
    public Runnable A01;
    public Handler A02;
    public HandlerThread A03;
    public final Context A04;
    public final SparseArray A05 = new SparseArray(2);
    public int A00 = 0;

    public C80393oF(Context context) {
        this.A04 = context;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.3oF) */
    public static synchronized Handler A00(C80393oF c80393oF) {
        Handler handler;
        synchronized (c80393oF) {
            handler = c80393oF.A02;
            if (handler == null) {
                HandlerThread handlerThread = new HandlerThread("LogsUploadThread");
                AbstractC11190Tg.A00(handlerThread);
                handlerThread.start();
                c80393oF.A03 = handlerThread;
                Looper looper = handlerThread.getLooper();
                C0OO.A00(looper);
                handler = new Handler(looper);
                c80393oF.A02 = handler;
            }
        }
        return handler;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.3oF) */
    public static synchronized void A01(AnonymousClass408 anonymousClass408, final C4Z6 c4z6, final C80393oF c80393oF) {
        synchronized (c80393oF) {
            final int i = anonymousClass408.A00;
            C4Z6 c4z62 = new C4Z6(c4z6, c80393oF, i) { // from class: X.40B
                public final int A00;
                public final C4Z6 A01;
                public final /* synthetic */ C80393oF A02;

                {
                    this.A02 = c80393oF;
                    this.A00 = i;
                    this.A01 = c4z6;
                }

                @Override // p000X.C4Z6
                public void C3v() {
                    Runnable runnable;
                    int i2 = this.A00;
                    C80393oF c80393oF2 = this.A02;
                    synchronized (c80393oF2) {
                        C40A c40a = (C40A) c80393oF2.A05.get(i2);
                        if (c40a != null) {
                            c40a.A00 = null;
                            c40a.A00 = null;
                            ArrayDeque arrayDeque = c40a.A01;
                            if (arrayDeque != null && (runnable = (Runnable) arrayDeque.poll()) != null) {
                                runnable.run();
                            }
                        }
                        this.A01.C3v();
                    }
                }

                @Override // p000X.C4Z6
                public void Ceb(boolean z) {
                    this.A01.Ceb(z);
                }
            };
            Context context = c80393oF.A04;
            C30081Mc c30081McA00 = C30081Mc.A00(context);
            AnonymousClass405 anonymousClass405 = anonymousClass408.A01;
            C4GN c4gnA04 = c30081McA00.A04(anonymousClass405.A09);
            SparseArray sparseArray = c80393oF.A05;
            if (sparseArray.get(i) != null && ((C40A) sparseArray.get(i)).A00 != null) {
                throw C18O.A0W("Trying to create a new handler when one already exists for jobId: ", String.valueOf(i));
            }
            C40C c40c = new C40C(context, c4gnA04.AJW(AbstractC10760Rg.A0V("UploadJobHandlerManager-", i), anonymousClass405.A03 == C0RG.A01 ? 18 : 19), anonymousClass408, c4z62);
            C40A c40a = (C40A) sparseArray.get(i);
            if (c40a == null) {
                c40a = new C40A();
                sparseArray.put(i, c40a);
            }
            c40a.A00 = c40c;
            if (c80393oF.A01 == null) {
                c40c.A01();
            }
        }
    }

    public synchronized void A02() {
        C40C c40c;
        int i = 0;
        if (this.A01 != null) {
            A00(this).removeCallbacks(this.A01);
            this.A01 = null;
            while (true) {
                SparseArray sparseArray = this.A05;
                if (i >= sparseArray.size()) {
                    break;
                }
                C40A c40a = (C40A) sparseArray.valueAt(i);
                if (c40a != null && (c40c = c40a.A00) != null) {
                    c40c.A01();
                }
                i++;
            }
        }
    }
}
