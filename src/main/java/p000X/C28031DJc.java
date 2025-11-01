package p000X;

import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.DJc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28031DJc implements InterfaceC44262Ktj {
    public static final C28031DJc A00 = new C28031DJc();

    @Override // p000X.InterfaceC44262Ktj
    public final boolean C9k(MotionEvent motionEvent, NestedScrollView nestedScrollView) {
        ViewParent parent = nestedScrollView.getParent();
        if (parent == null) {
            throw AnonymousClass001.A0O();
        }
        parent.requestDisallowInterceptTouchEvent(true);
        return false;
    }
}
