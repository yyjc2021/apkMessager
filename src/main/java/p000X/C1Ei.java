package p000X;

import android.content.Context;
import com.facebook.fbservice.service.AuthQueue;
import com.facebook.fbservice.service.messenger.PhoneConfirmationQueue;
import com.facebook.inject.FbInjector;
import java.util.Set;

/* renamed from: X.1Ei */
/* loaded from: classes2.dex */
public final class C1Ei {
    public boolean A00;
    public final Context A01;
    public final C0M4 A03 = new C271818c(16477);
    public final C0M4 A02 = new C271818c(67435);
    public final Set A04 = new C0SN(0);

    public C1Ei() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public static boolean A00(C1El c1El) {
        Class cls = c1El.A0E;
        return cls == AuthQueue.class || cls == PhoneConfirmationQueue.class;
    }
}
