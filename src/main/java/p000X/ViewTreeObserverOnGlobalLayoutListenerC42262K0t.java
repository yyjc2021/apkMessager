package p000X;

import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import java.lang.ref.WeakReference;

/* renamed from: X.K0t, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42262K0t implements ViewTreeObserver.OnGlobalLayoutListener {
    public FbUserSession A00;
    public WeakReference A01;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        CircularArtPickerView circularArtPickerView = (CircularArtPickerView) this.A01.get();
        if (circularArtPickerView != null) {
            CircularArtPickerView.A04(circularArtPickerView);
        }
    }
}
