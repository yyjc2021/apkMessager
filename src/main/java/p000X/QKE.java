package p000X;

import android.os.Handler;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class QKE {
    public final Handler A00;
    public final Handler A01;
    public final LinkedList A02 = C18N.A11();
    public final AtomicBoolean A03 = AbstractC93744aC.A10();
    public final boolean A04;
    public final boolean A05;

    public QKE(Handler handler, boolean z, boolean z2) {
        this.A05 = z;
        this.A04 = z2;
        this.A00 = handler;
        this.A01 = new Handler(handler.getLooper());
    }
}
