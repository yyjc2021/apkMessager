package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;

/* renamed from: X.CvK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27451CvK {
    public final /* synthetic */ MediaViewFragment A00;

    public C27451CvK(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    public final void A00(int i, int i2) {
        Window window;
        MediaViewFragment mediaViewFragment = this.A00;
        Dialog dialog = mediaViewFragment.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        AbstractC272018e.A05(49152);
        Activity activityA1J = mediaViewFragment.A1J();
        if (mediaViewFragment.A0x) {
            i = -16777216;
            i2 = -16777216;
        }
        C93774aF.A00(activityA1J, window, i, i2);
    }
}
