package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.4h6 */
/* loaded from: classes4.dex */
public final class C97354h6 implements C4K2 {
    public final Context A00;
    public final C49Y A01;
    public final AtomicBoolean A02;

    public C97354h6() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A02 = new AtomicBoolean(false);
    }

    public final void A00(boolean z) {
        if (this.A02.getAndSet(z) != z) {
            Intent intent = new Intent();
            intent.setAction("com.facebook.rti.mqtt.intent.ACTION_WAKEUP");
            intent.putExtra("EXTRA_SKIP_PING", true);
            this.A01.Cur(intent);
        }
    }

    @Override // p000X.C4K2
    public boolean BV1() {
        return this.A02.get();
    }
}
