package p000X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ScrollView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.Hpy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37406Hpy extends C0U5 {
    @Override // p000X.C0U5
    public void A0T(View view, AccessibilityEvent accessibilityEvent) {
        super.A0T(view, accessibilityEvent);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        accessibilityEvent.setClassName(ScrollView.class.getName());
        accessibilityEvent.setScrollable(C18O.A1T(nestedScrollView.A0L()));
        accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
        accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setMaxScrollY(nestedScrollView.A0L());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r7 != 16908346) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    @Override // p000X.C0U5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0W(View view, int i, Bundle bundle) {
        int iMin;
        if (!super.A0W(view, i, bundle)) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (nestedScrollView.isEnabled()) {
                int height = nestedScrollView.getHeight();
                Rect rectA0Y = AbstractC36435HSq.A0Y();
                if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rectA0Y)) {
                    height = rectA0Y.height();
                }
                if (i != 4096) {
                    if (i == 8192 || i == 16908344) {
                        iMin = Math.max(nestedScrollView.getScrollY() - (AbstractC36436HSr.A0B(nestedScrollView, height) - nestedScrollView.getPaddingTop()), 0);
                        if (iMin != nestedScrollView.getScrollY()) {
                            NestedScrollView.A0C(nestedScrollView, -nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                        }
                    }
                }
                iMin = Math.min(nestedScrollView.getScrollY() + (AbstractC36436HSr.A0B(nestedScrollView, height) - nestedScrollView.getPaddingTop()), nestedScrollView.A0L());
                if (iMin != nestedScrollView.getScrollY()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        int iA0L;
        super.A0Z(view, accessibilityNodeInfoCompat);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        accessibilityNodeInfoCompat.A0C(ScrollView.class.getName());
        if (!nestedScrollView.isEnabled() || (iA0L = nestedScrollView.A0L()) <= 0) {
            return;
        }
        accessibilityNodeInfoCompat.A02.setScrollable(true);
        if (nestedScrollView.getScrollY() > 0) {
            accessibilityNodeInfoCompat.A0A(C0QJ.A0X);
            accessibilityNodeInfoCompat.A0A(C0QJ.A0e);
        }
        if (nestedScrollView.getScrollY() < iA0L) {
            accessibilityNodeInfoCompat.A0A(C0QJ.A0Z);
            accessibilityNodeInfoCompat.A0A(C0QJ.A0Y);
        }
    }
}
