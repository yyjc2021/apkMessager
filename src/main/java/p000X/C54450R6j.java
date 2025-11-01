package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.PerformanceHintManager;
import android.os.Process;

/* renamed from: X.R6j, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54450R6j implements InterfaceC55984Rtl, Handler.Callback {
    public Handler A00;
    public InterfaceC55993Rtu A01;
    public C54137Qq0 A02;
    public boolean A03;
    public volatile Context A04;
    public volatile PerformanceHintManager.Session A05;

    private void A00(Long l) {
        Context context = this.A04;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && this.A03 && context != null && this.A05 == null) {
            int[] iArr = {Process.myTid()};
            PerformanceHintManager performanceHintManager = (PerformanceHintManager) context.getSystemService(C18M.A00(1990));
            if (performanceHintManager != null) {
                this.A05 = performanceHintManager.createHintSession(iArr, 16670000L);
            }
        }
        long jNanoTime = System.nanoTime();
        if (l != null) {
            try {
                AbstractC53794QbQ.A02("MediaGraphRendererSession.renderInternal ts: ", AbstractC93734aB.A07(l.longValue()));
            } finally {
                long jA0J = AbstractC50863Ofy.A0J(jNanoTime);
                PerformanceHintManager.Session session = this.A05;
                if (i >= 31 && session != null) {
                    session.reportActualWorkDuration(jA0J);
                }
                if (l != null) {
                    AbstractC53794QbQ.A00();
                }
            }
        }
        this.A02.A03(this, l);
    }

    @Override // p000X.InterfaceC55984Rtl
    public InterfaceC55993Rtu AyT() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55984Rtl
    public void Cpu(Context context) {
        Cpv(context, null, false);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void Cpv(Context context, Long l, boolean z) {
        if (this.A04 == null) {
            this.A04 = context;
        }
        this.A02.A04.CE9();
        Handler handler = this.A00;
        Message messageObtain = l != null ? Message.obtain(handler, 1, l) : Message.obtain(handler, 1);
        C06D.A02(messageObtain);
        if (z) {
            handler.removeMessages(1);
        }
        handler.sendMessage(messageObtain);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void Cpz() {
        A00(null);
    }

    @Override // p000X.InterfaceC55984Rtl
    public void D1E(InterfaceC56156Rwv interfaceC56156Rwv) {
        throw AnonymousClass001.A0q("setMediaGraph is not supported");
    }

    @Override // p000X.InterfaceC55984Rtl
    public void DIl(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A02.A01(i, i2, i3, i4, i5, z);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            A00((Long) message.obj);
        }
        return true;
    }

    @Override // p000X.InterfaceC55984Rtl
    public void pause() {
    }

    @Override // p000X.InterfaceC55984Rtl
    public void release() {
        if (Build.VERSION.SDK_INT >= 31) {
            PerformanceHintManager.Session session = this.A05;
            if (session != null) {
                session.close();
            }
            this.A05 = null;
        }
        this.A01.release();
    }

    @Override // p000X.InterfaceC55984Rtl
    public void resume() {
    }
}
