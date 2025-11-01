package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.JFe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40461JFe {
    public static final boolean A00(View view, FbUserSession fbUserSession) {
        if (view.getWindowToken() != null) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            try {
                view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                if (!accessibilityNodeInfoObtain.isAccessibilityFocused()) {
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            if (!A00(AbstractC36436HSr.A0L(i, viewGroup), fbUserSession)) {
                            }
                        }
                    }
                }
                return true;
            } catch (IllegalArgumentException e) {
                C18960nH.A0R("VideoAccessibilityUtil", e, "ViewCompat.onInitializeAccessibility threw exception");
                return false;
            }
        }
        return false;
    }
}
