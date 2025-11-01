package p000X;

import android.os.Message;

/* renamed from: X.RcG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55194RcG extends Thread {
    public static final String __redex_internal_original_name = "LightweightAppChoreoMessageHandler$1";
    public final /* synthetic */ QX9 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55194RcG(QX9 qx9) {
        super("lwappchoreo");
        this.A00 = qx9;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                QX9 qx9 = this.A00;
                C54039Qmn c54039Qmn = qx9.A06;
                AnonymousClass066.A00(c54039Qmn);
                c54039Qmn.A04((Message) qx9.A04.take());
            } catch (InterruptedException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
    }
}
