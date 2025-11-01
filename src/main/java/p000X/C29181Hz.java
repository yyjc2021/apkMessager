package p000X;

import android.os.StrictMode;
import com.facebook.inject.FbInjector;

/* renamed from: X.1Hz */
/* loaded from: classes2.dex */
public final class C29181Hz {
    public final L79 A00;

    public C29181Hz() {
        this.A00 = ((C61612qq) AbstractC272018e.A05(137)).A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, (C4EH) C272118f.A01(65807));
    }

    public static final C50052Ij A00(C29181Hz c29181Hz) {
        C61762r5 c61762r5 = new C61762r5(c29181Hz, 15);
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(AbstractC54612c2.A00);
        try {
            Object objInvoke = c61762r5.invoke();
            StrictMode.setThreadPolicy(threadPolicy);
            return (C50052Ij) objInvoke;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th;
        }
    }
}
