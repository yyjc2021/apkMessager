package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GJz */
/* loaded from: classes7.dex */
public final class C34364GJz {
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = ECG.A0N();

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "/admin_model_v2_thread");
        A02 = c28051CdA0K;
        A03 = C18O.A0K(c28051CdA0K, "/creator_tooltip_impression_count");
    }

    public final synchronized void A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C28051Cd c28051CdA0K = C18O.A0K(A02.A06("/creator_tooltip_threads"), Uri.encode(threadKey.toString()));
        C0M4 c0m4 = this.A00.A00;
        if (C18N.A0R(c0m4).Atr(A03, 0) < 2 && !C18N.A0R(c0m4).BRj(c28051CdA0K)) {
            AbstractC22359AkK.A1Q(C18P.A0U(c0m4), c28051CdA0K);
        }
    }
}
