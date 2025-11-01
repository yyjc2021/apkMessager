package p000X;

import android.view.View;
import java.util.ArrayList;

/* renamed from: X.RNg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54788RNg implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerImpl$play$1";
    public final /* synthetic */ C50905Ogl A00;

    public RunnableC54788RNg(C50905Ogl c50905Ogl) {
        this.A00 = c50905Ogl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        String str;
        C50905Ogl c50905Ogl = this.A00;
        if (c50905Ogl.A0B.A0Y()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            View view = c50905Ogl.A05;
            if (view == null || !N6R.A01(view.getContext(), arrayListA0t)) {
                C24750yX.A0C(N6R.A00(arrayListA0t));
                objArr = new Object[]{N6R.A00(arrayListA0t)};
                str = "Failed to set secure Groot window for DRM video : %s";
            } else {
                str = "Groot window successfully set as secure for DRM video";
                objArr = new Object[0];
            }
            AbstractC103564sq.A02("GrootPlayer", str, objArr);
        }
    }
}
