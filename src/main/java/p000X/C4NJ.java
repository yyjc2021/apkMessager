package p000X;

import android.os.BaseBundle;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.CancellationException;

/* renamed from: X.4NJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NJ implements OVS {
    public final /* synthetic */ C36911ia A00;

    public C4NJ(C36911ia c36911ia) {
        this.A00 = c36911ia;
    }

    @Override // p000X.OVS
    public final /* synthetic */ Object DEt(AnonymousClass416 anonymousClass416) throws IOException {
        Object obj;
        synchronized (anonymousClass416.A04) {
            boolean z = anonymousClass416.A02;
            if (!z) {
                C1ZW.A09(z, "Task is not yet complete");
                throw C0RU.createAndThrow();
            }
            if (anonymousClass416.A05) {
                throw new CancellationException("Task is already canceled.");
            }
            if (IOException.class.isInstance(anonymousClass416.A00)) {
                throw ((Throwable) IOException.class.cast(anonymousClass416.A00));
            }
            Exception exc = anonymousClass416.A00;
            if (exc != null) {
                throw new OK7(exc);
            }
            obj = anonymousClass416.A01;
        }
        BaseBundle baseBundle = (BaseBundle) obj;
        if (baseBundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = baseBundle.getString("registration_id");
        if (string != null || (string = baseBundle.getString(AnonymousClass000.A00(330))) != null) {
            return string;
        }
        String string2 = baseBundle.getString("error");
        if ("RST".equals(string2)) {
            throw new IOException(C18M.A00(753));
        }
        if (string2 != null) {
            throw new IOException(string2);
        }
        String strValueOf = String.valueOf(baseBundle);
        Log.w("FirebaseInstanceId", C18P.A0n("Unexpected response: ", strValueOf, AnonymousClass001.A0l(String.valueOf(strValueOf).length() + 21)), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}
