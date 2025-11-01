package p000X;

import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* renamed from: X.RcC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55190RcC extends Thread {
    public static final String __redex_internal_original_name = "ActivityThreadHandlerHook$ActivityThreadHandlerMonitor";
    public Handler A00;
    public MessageQueue A01;
    public C7Yc A02;
    public QKE A03;
    public QKE A04;

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Message message;
        AbstractC13400bm.A00(-16, -1138706046);
        while (true) {
            try {
                C7Yc c7Yc = this.A02;
                MessageQueue messageQueue = this.A01;
                Method method = c7Yc.A02;
                if (method != null && (message = (Message) method.invoke(messageQueue, null)) != null) {
                    final QKE qke = this.A04;
                    if (qke == null || !AbstractC50863Ofy.A1T(qke.A02)) {
                        qke = this.A03;
                    }
                    LinkedList linkedList = qke.A02;
                    linkedList.isEmpty();
                    boolean z = qke.A05;
                    message.hashCode();
                    message.getCallback();
                    synchronized (linkedList) {
                        linkedList.add(message);
                    }
                    Handler handler = qke.A01;
                    if (z) {
                        handler.postAtFrontOfQueue(new Runnable() { // from class: X.RMP
                            public static final String __redex_internal_original_name = "ActivityThreadHandlerHook$MessageScheduler$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() throws IllegalArgumentException {
                                Message message2;
                                QKE qke2 = qke;
                                LinkedList linkedList2 = qke2.A02;
                                synchronized (linkedList2) {
                                    message2 = (Message) linkedList2.pollFirst();
                                }
                                if (message2 != null) {
                                    if (qke2.A04) {
                                        int threadPriority = Process.getThreadPriority(Process.myTid());
                                        boolean z2 = false;
                                        if (threadPriority > -16) {
                                            z2 = true;
                                            AbstractC13400bm.A00(-16, -1718986887);
                                        }
                                        message2.hashCode();
                                        Handler target = message2.getTarget();
                                        if (target == null) {
                                            target = qke2.A00;
                                        }
                                        target.dispatchMessage(message2);
                                        if (z2) {
                                            AbstractC13400bm.A00(threadPriority, 1033377503);
                                        }
                                    } else {
                                        message2.hashCode();
                                        Handler target2 = message2.getTarget();
                                        if (target2 == null) {
                                            target2 = qke2.A00;
                                        }
                                        target2.dispatchMessage(message2);
                                    }
                                    linkedList2.isEmpty();
                                }
                            }
                        });
                    } else {
                        handler.post(new Runnable() { // from class: X.RMP
                            public static final String __redex_internal_original_name = "ActivityThreadHandlerHook$MessageScheduler$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() throws IllegalArgumentException {
                                Message message2;
                                QKE qke2 = qke;
                                LinkedList linkedList2 = qke2.A02;
                                synchronized (linkedList2) {
                                    message2 = (Message) linkedList2.pollFirst();
                                }
                                if (message2 != null) {
                                    if (qke2.A04) {
                                        int threadPriority = Process.getThreadPriority(Process.myTid());
                                        boolean z2 = false;
                                        if (threadPriority > -16) {
                                            z2 = true;
                                            AbstractC13400bm.A00(-16, -1718986887);
                                        }
                                        message2.hashCode();
                                        Handler target = message2.getTarget();
                                        if (target == null) {
                                            target = qke2.A00;
                                        }
                                        target.dispatchMessage(message2);
                                        if (z2) {
                                            AbstractC13400bm.A00(threadPriority, 1033377503);
                                        }
                                    } else {
                                        message2.hashCode();
                                        Handler target2 = message2.getTarget();
                                        if (target2 == null) {
                                            target2 = qke2.A00;
                                        }
                                        target2.dispatchMessage(message2);
                                    }
                                    linkedList2.isEmpty();
                                }
                            }
                        });
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        C7Yc c7Yc = this.A02;
        Handler handler = this.A00;
        MessageQueue messageQueue = this.A01;
        Field field = c7Yc.A01;
        if (field != null) {
            try {
                field.set(handler, messageQueue);
            } catch (Throwable unused) {
            }
        }
        super.start();
    }
}
