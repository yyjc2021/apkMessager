package p000X;

import android.os.Handler;
import android.view.Choreographer;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kq2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44063Kq2 extends AbstractC63382tr {
    public boolean A02;
    public boolean A03;
    public final Handler A04;
    public final Choreographer A05;
    public final ECC A06;
    public static final C0K4 A0B = AnonymousClass016.A01(C43408Kez.A00);
    public static final ThreadLocal A0A = new C43278Kc8();
    public final Object A08 = AnonymousClass001.A0S();
    public final C06E A09 = new C06E();
    public List A01 = AnonymousClass001.A0t();
    public List A00 = AnonymousClass001.A0t();
    public final RunnableC43195Kad A07 = new RunnableC43195Kad(this);

    public C44063Kq2(Handler handler, Choreographer choreographer) {
        this.A05 = choreographer;
        this.A04 = handler;
        K2I k2i = new K2I();
        k2i.A00 = choreographer;
        k2i.A01 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = k2i;
    }

    public static final void A00(C44063Kq2 c44063Kq2) {
        C06E c06e;
        Runnable runnable;
        boolean z;
        while (true) {
            Object obj = c44063Kq2.A08;
            synchronized (obj) {
                c06e = c44063Kq2.A09;
                runnable = (Runnable) c06e.A0T();
            }
            if (runnable != null) {
                runnable.run();
            } else {
                synchronized (obj) {
                    z = true;
                    if (c06e.isEmpty()) {
                        z = false;
                        c44063Kq2.A03 = false;
                    }
                }
                if (!z) {
                    return;
                }
            }
        }
    }

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        synchronized (this.A08) {
            this.A09.addLast(runnable);
            if (!this.A03) {
                this.A03 = true;
                Handler handler = this.A04;
                RunnableC43195Kad runnableC43195Kad = this.A07;
                handler.post(runnableC43195Kad);
                if (!this.A02) {
                    this.A02 = true;
                    this.A05.postFrameCallback(runnableC43195Kad);
                }
            }
        }
    }
}
