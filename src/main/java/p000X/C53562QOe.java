package p000X;

import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.Service;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.QOe */
/* loaded from: classes10.dex */
public final class C53562QOe {
    public Hash A00;
    public Hash A01;
    public PrivateKey A02;
    public PublicKey A03;
    public Connection A04;
    public LocalChannel A05;
    public Service A06;
    public C53592QQg A07;
    public AtomicBoolean A08;
    public Function0 A09;
    public Function1 A0A;

    public static final void A00(C53562QOe c53562QOe, Function0 function0) {
        function0.invoke();
        C53592QQg c53592QQg = c53562QOe.A07;
        synchronized (c53592QQg) {
            if (c53592QQg.A01.get() && c53592QQg.A00.get()) {
                c53562QOe.A09.invoke();
            }
        }
    }

    public final void A01() {
        if (this.A08.compareAndSet(false, true)) {
            this.A06.unregister();
            LocalChannel localChannel = this.A05;
            C24750yX.A0G(localChannel, 0);
            try {
                localChannel.close();
            } catch (Throwable unused) {
            }
        }
    }
}
