package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;
import com.facebook.common.dextricks.Constants;

/* loaded from: classes8.dex */
public final class KSG implements Runnable {
    public static final String __redex_internal_original_name = "MediaSyncVideoPlayer$clearSecureWindow$1";
    public final /* synthetic */ Context A00;

    public KSG(Context context) {
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        Context contextA0R = this.A00;
        if (contextA0R != null) {
            while (contextA0R instanceof ContextWrapper) {
                if (contextA0R instanceof Activity) {
                    Activity activity = (Activity) contextA0R;
                    if (activity == null || (window = activity.getWindow()) == null) {
                        return;
                    }
                    window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                    return;
                }
                contextA0R = AbstractC36435HSq.A0R(contextA0R);
            }
        }
    }
}
