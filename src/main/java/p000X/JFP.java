package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public abstract class JFP {
    public static void A00(Dialog dialog) {
        Window window = dialog.getWindow();
        Preconditions.checkNotNull(window);
        window.addFlags(8);
        dialog.show();
        Activity activity = (Activity) AnonymousClass039.A00(dialog.getContext(), Activity.class);
        if (activity != null) {
            View decorView = window.getDecorView();
            Window window2 = activity.getWindow();
            Preconditions.checkNotNull(window2);
            decorView.setSystemUiVisibility(window2.getDecorView().getSystemUiVisibility());
        }
        window.clearFlags(8);
    }
}
