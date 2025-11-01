package p000X;

import android.view.View;
import com.facebook.video.player.RichVideoPlayer;
import java.util.ArrayList;

/* renamed from: X.Oju, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51093Oju implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayer$playInternal$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ RichVideoPlayer A01;

    public RunnableC51093Oju(View view, RichVideoPlayer richVideoPlayer) {
        this.A01 = richVideoPlayer;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        String str;
        if (this.A01.A0V()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            View view = this.A00;
            String strA00 = AbstractC93724aA.A00(271);
            if (N6R.A01(view.getContext(), arrayListA0t)) {
                str = "RVP window successfully set as secure for DRM video";
                objArr = new Object[0];
            } else {
                String strA002 = N6R.A00(arrayListA0t);
                C24750yX.A0C(strA002);
                objArr = new Object[]{strA002};
                str = "Failed to set secure RVP window for DRM video : %s";
            }
            AbstractC103564sq.A02(strA00, str, objArr);
        }
    }
}
