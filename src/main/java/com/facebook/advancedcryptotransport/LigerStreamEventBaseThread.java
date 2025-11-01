package com.facebook.advancedcryptotransport;

import android.os.Process;
import com.facebook.advancedcryptotransport.LigerStreamEventBaseThread;
import p000X.C18960nH;
import p000X.C1X5;

/* loaded from: classes2.dex */
public class LigerStreamEventBaseThread {
    public static volatile LigerStreamEventBaseThread sInstance;
    public Thread mThread = null;

    static {
        C1X5.A00();
    }

    public static void ligerStreamEventBaseAttachToThread(final long j, int i, final int i2) {
        final LigerStreamEventBaseThread ligerStreamEventBaseThread;
        synchronized (LigerStreamEventBaseThread.class) {
            if (sInstance == null) {
                sInstance = new LigerStreamEventBaseThread();
            }
            ligerStreamEventBaseThread = sInstance;
        }
        synchronized (ligerStreamEventBaseThread) {
            if (ligerStreamEventBaseThread.mThread == null) {
                Thread thread = new Thread() { // from class: X.2dz
                    public static final String __redex_internal_original_name = "LigerStreamEventBaseThread$1";

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("MCCWLigerStreamEventBaseThread");
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() throws IllegalArgumentException {
                        int threadPriority = Process.getThreadPriority(Process.myTid());
                        int i3 = i2;
                        if (i3 != 0) {
                            AbstractC13400bm.A00(i3, -2010190213);
                        }
                        LigerStreamEventBaseThread.nativeLigerStreamEventBaseThreadRun(j);
                        AbstractC13400bm.A00(threadPriority, -1138193468);
                    }
                };
                ligerStreamEventBaseThread.mThread = thread;
                thread.setPriority(i);
                ligerStreamEventBaseThread.mThread.start();
            } else {
                C18960nH.A0E("mccw.liger", "attach_thread");
            }
        }
    }

    public static native void nativeLigerStreamEventBaseThreadRun(long j);
}
