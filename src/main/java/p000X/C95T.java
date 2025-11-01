package p000X;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.95T */
/* loaded from: classes5.dex */
public final class C95T {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;

    public C95T(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A02 = C18N.A0L();
        this.A01 = C273518x.A00(68537);
    }

    @NeverInline
    public static final C28051Cd A00(Context context) {
        return C18O.A0K(C1DM.A2v, AbstractC10760Rg.A0N((String) C273318u.A05(context, 66274), '/'));
    }

    @NeverInline
    public static final String A01(C95T c95t, C181488gO c181488gO) {
        C273418w.A0G(c95t.A01);
        ThreadSummary threadSummary = c181488gO.A05;
        return C1281061o.A01(threadSummary != null ? threadSummary.A0i : null) ? "msgr_open" : "";
    }
}
