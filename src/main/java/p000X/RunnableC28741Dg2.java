package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dg2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28741Dg2 implements Runnable {
    public static final String __redex_internal_original_name = "UgcImmersiveEmbeddedThreadViewCreator$maybeCreateTextModeThread$1";
    public final /* synthetic */ CZL A00;
    public final /* synthetic */ boolean A01;

    public RunnableC28741Dg2(CZL czl, boolean z) {
        this.A00 = czl;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CZL czl = this.A00;
        FrameLayout frameLayout = czl.A02;
        Integer numValueOf = frameLayout != null ? Integer.valueOf(frameLayout.getId()) : null;
        ThreadKey threadKey = czl.A0A.A07;
        FrameLayout frameLayout2 = czl.A02;
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0 || numValueOf == null || threadKey == null) {
            return;
        }
        Context context = czl.A01;
        CUR cur = czl.A08;
        C34251de c34251deA01 = AbstractC27699D0j.A01(context, threadKey, new C28166DOq(czl), cur.A02.A07, null, null, false, false, true, false);
        C24750yX.A0G(c34251deA01, 0);
        cur.A03.A02 = c34251deA01;
        c34251deA01.A1X(cur.A04);
        if (czl.A03.A0B) {
            return;
        }
        AnonymousClass001.A09().post(new RunnableC28881DiI(threadKey, czl, c34251deA01, numValueOf, this.A01));
    }
}
