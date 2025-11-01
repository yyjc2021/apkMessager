package p000X;

import android.net.Uri;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QNI {
    public final C273418w A00 = C273518x.A00(49291);
    public final C273418w A01 = C273518x.A00(16427);

    public void A00(Uri uri, InterfaceC55815RqB interfaceC55815RqB, File file) {
        ((ScheduledExecutorService) C273418w.A0D(this.A01)).schedule(new RunnableC54967RUx(uri, interfaceC55815RqB, this, file), 0L, TimeUnit.SECONDS);
    }
}
