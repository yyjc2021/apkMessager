package p000X;

import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.GiG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34963GiG implements InterfaceC44262Ktj {
    public static final C34963GiG A00 = new C34963GiG();

    @Override // p000X.InterfaceC44262Ktj
    public final boolean C9k(MotionEvent motionEvent, NestedScrollView nestedScrollView) {
        if (!AbstractC22354AkF.A1Z(nestedScrollView) || (!(motionEvent.getAction() == 0 || motionEvent.getAction() == 2) || nestedScrollView.getParent() == null)) {
            ViewParent parent = nestedScrollView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                return false;
            }
        } else {
            nestedScrollView.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return false;
    }
}
