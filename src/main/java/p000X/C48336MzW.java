package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;

/* renamed from: X.MzW */
/* loaded from: classes9.dex */
public final class C48336MzW {
    public final Context A00 = FbInjector.A00();
    public final Runnable A02 = new O7V(this);
    public final Runnable A01 = new O7W(this);

    public void A00(Context context) {
        Bundle bundleA0G = C18N.A0G();
        if (((TriState) AbstractC272018e.A05(66263)).asBoolean(false)) {
            bundleA0G.putBoolean("BrowserLiteIntent.EXTRA_LOGCAT", true);
        }
        if (bundleA0G.isEmpty()) {
            bundleA0G = null;
        }
        N4N.A00(context, bundleA0G, "ACTION_CLOSE_BROWSER", false);
    }
}
