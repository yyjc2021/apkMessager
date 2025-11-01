package p000X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.4fm */
/* loaded from: classes4.dex */
public final class C96614fm implements InterfaceC162167iI {
    public Handler A00;
    public final C96654fq A01;
    public final C96644fp A02;
    public final C96634fo A03;
    public final C96634fo A04;
    public final /* synthetic */ C95514dd A05;

    public C96614fm(C95514dd c95514dd) {
        this.A05 = c95514dd;
        C96634fo c96634fo = new C96634fo();
        c96634fo.mFixer = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c96634fo;
        C96634fo c96634fo2 = new C96634fo();
        c96634fo2.mFixer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c96634fo2;
        C96644fp c96644fp = new C96644fp(this);
        this.A02 = c96644fp;
        C96654fq c96654fq = new C96654fq();
        c96654fq.A01 = new LinkedList();
        c96654fq.A00 = c96644fp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c96654fq;
    }

    public static void A00(C96614fm c96614fm) {
        LinkedList linkedListA02;
        if (c96614fm.A00 != null) {
            try {
                if (!AbstractC96574fi.A04()) {
                    throw AnonymousClass001.A0P("Check RefQueuedWork.isSupported() first");
                }
                Object obj = AbstractC96574fi.A00;
                obj.getClass();
                synchronized (obj) {
                    try {
                        linkedListA02 = AbstractC96574fi.A02();
                        AbstractC96574fi.A03(c96614fm.A04, c96614fm.A03);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (linkedListA02 != null) {
                    C96654fq c96654fq = c96614fm.A01;
                    synchronized (c96654fq) {
                        try {
                            Iterator it = linkedListA02.iterator();
                            while (it.hasNext()) {
                                c96654fq.A01.add((Runnable) it.next());
                            }
                            Handler handler = c96654fq.A00.A00.A00;
                            if (handler != null) {
                                handler.sendEmptyMessageDelayed(1, 100L);
                            }
                        } catch (Throwable th2) {
                        }
                    }
                }
            } catch (IllegalAccessException e) {
                c96614fm.A05.A08(e);
            }
        }
    }

    public void A01() {
        if (AbstractC96574fi.A04()) {
            final Looper looper = AbstractC96574fi.A00().getLooper();
            this.A00 = new Handler(looper) { // from class: X.4fr
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    LinkedList linkedList;
                    if (message.what == 1) {
                        C96614fm c96614fm = this;
                        if (c96614fm.A00 != null) {
                            C96654fq c96654fq = c96614fm.A01;
                            synchronized (c96654fq) {
                                Handler handler = c96654fq.A00.A00.A00;
                                if (handler != null) {
                                    handler.removeMessages(1);
                                }
                                linkedList = c96654fq.A01;
                                c96654fq.A01 = new LinkedList();
                            }
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                    }
                }
            };
            A00(this);
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC057302p.A01(new C50886OgN(this, 8));
                if (AbstractC09950Nn.A00() == null) {
                    this.A05.A07("Unable to hijack ActivityThread");
                }
            }
        }
    }

    @Override // p000X.InterfaceC162167iI
    public void CkQ(Runnable runnable) {
        if (this.A00 != null) {
            C96654fq c96654fq = this.A01;
            synchronized (c96654fq) {
                c96654fq.A01.add(runnable);
                Handler handler = c96654fq.A00.A00.A00;
                if (handler != null) {
                    handler.sendEmptyMessageDelayed(1, 100L);
                }
            }
        }
    }
}
