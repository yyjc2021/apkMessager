package p000X;

import android.net.Uri;
import com.google.common.base.Joiner;
import java.util.HashSet;

/* renamed from: X.8AR */
/* loaded from: classes5.dex */
public final class C8AR {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273318u.A00(100163);

    public static final void A00(C8AR c8ar, String str, HashSet hashSet) {
        C48c c48cA0A = C273418w.A0A(c8ar.A00);
        C28051Cd c28051Cd = C1DM.A5F;
        c48cA0A.CkF(C18O.A0K(C1DM.A46.A06(Uri.encode(str)), "/blockee_warning_was_dismissed"), new Joiner(".").join(hashSet));
        c48cA0A.commit();
    }
}
