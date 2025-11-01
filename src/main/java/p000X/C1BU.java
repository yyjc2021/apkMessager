package p000X;

import android.os.Handler;

/* renamed from: X.1BU */
/* loaded from: classes2.dex */
public class C1BU extends C47W {
    public final C1BT A00;

    public C1BU(Handler handler, C1BT c1bt) {
        super(handler);
        this.A00 = c1bt;
    }

    @Override // p000X.C47W
    public Runnable A00(Runnable runnable) {
        return this.A00.CRF(runnable);
    }
}
