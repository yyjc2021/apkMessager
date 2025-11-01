package p000X;

import android.os.Handler;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class QQ4 {
    public final Handler A03;
    public final InterfaceC22086AfT A04;
    public final AtomicInteger A06 = AbstractC50863Ofy.A18(0);
    public final LinkedList A05 = C18N.A11();
    public int A00 = 0;
    public boolean A01 = false;
    public boolean A02 = false;

    public QQ4(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        this.A04 = interfaceC22086AfT;
        this.A03 = handler;
    }

    public synchronized R2C A00(Runnable runnable) {
        if (this.A01) {
            throw AnonymousClass001.A0P(AbstractC165597oP.A00(MapboxConstants.ANIMATION_DURATION));
        }
        this.A00++;
        return new R2C(this, runnable, 3);
    }

    public synchronized void A01() {
        try {
            this.A01 = true;
            if (this.A06.get() == this.A00) {
                QSe.A00(this.A03, this.A04);
            }
        } finally {
        }
    }
}
