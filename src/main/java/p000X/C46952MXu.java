package p000X;

import android.content.Context;
import android.os.Handler;
import java.util.HashMap;

/* renamed from: X.MXu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46952MXu {
    public Context A00;
    public Handler A01;
    public C273418w A02;
    public Runnable A03;
    public boolean A04;

    public final void A00(int i) {
        if (!this.A04) {
            AbstractC93754aD.A14(this.A00);
            NP2 np2 = (NP2) C273418w.A0D(this.A02);
            if (!np2.A0G) {
                HashMap mapA0w = AnonymousClass001.A0w();
                AbstractC44810L6p.A1M("heartbeat_interval", mapA0w, i);
                np2.A0C(EnumC46668MKu.A0U, mapA0w);
            }
        }
        if (this.A03 == null) {
            this.A03 = new OCF(this, i);
        }
        Handler handler = this.A01;
        if (handler == null) {
            handler = new Handler();
            this.A01 = handler;
        }
        Runnable runnable = this.A03;
        if (runnable == null || handler == null) {
            return;
        }
        handler.postDelayed(runnable, i * 1000);
    }
}
