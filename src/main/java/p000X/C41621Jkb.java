package p000X;

import android.content.Context;
import android.os.PowerManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.Jkb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41621Jkb {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public C41621Jkb() {
        Context contextA00 = FbInjector.A00();
        this.A05 = contextA00;
        C24750yX.A0C(contextA00);
        this.A04 = C27791Ba.A00(contextA00, 131204);
        this.A03 = C27791Ba.A00(contextA00, 65620);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.Jkb) */
    public static final synchronized void A00(C41621Jkb c41621Jkb) {
        synchronized (c41621Jkb) {
            c41621Jkb.A00 = ((PowerManager) C273418w.A0D(c41621Jkb.A04)).isPowerSaveMode();
        }
    }
}
