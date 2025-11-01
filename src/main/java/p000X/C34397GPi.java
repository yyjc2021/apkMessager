package p000X;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.GPi */
/* loaded from: classes7.dex */
public final class C34397GPi {
    public volatile Boolean A04;
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public final C273418w A01 = ECF.A0c();
    public final Context A00 = C18N.A0D();
    public final AtomicInteger A03 = new AtomicInteger();

    public static final void A00(C34397GPi c34397GPi, String str) {
        if (A01(c34397GPi)) {
            C273418w.A0C(c34397GPi.A02).markerAnnotate(24461564, str, true);
        }
    }

    public static final boolean A01(C34397GPi c34397GPi) {
        if (c34397GPi.A04 == null) {
            C1BN.A0A();
            c34397GPi.A04 = C18P.A0b(C1CO.A08(), 36312969236191434L);
        }
        Boolean bool = c34397GPi.A04;
        C24750yX.A0F(bool);
        return bool.booleanValue();
    }
}
