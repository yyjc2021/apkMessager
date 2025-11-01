package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.orca.R;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0AG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0AG extends View.AccessibilityDelegate {
    public final C0U5 A00;

    @Override // android.view.View.AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.A00.A0X(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        C11780Vs c11780VsA0a = this.A00.A0a(view);
        if (c11780VsA0a != null) {
            return (AccessibilityNodeProvider) c11780VsA0a.A00;
        }
        return null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.A00.A0T(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
        boolean zA0L = C0AH.A0L(view);
        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo2.setScreenReaderFocusable(zA0L);
        accessibilityNodeInfo2.setHeading(C0AH.A0K(view));
        accessibilityNodeInfo2.setPaneTitle((CharSequence) new C17R(1).A00(view));
        accessibilityNodeInfoCompat.A0G((CharSequence) new C17R(2).A00(view));
        this.A00.A0Z(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfo.getText();
        List listEmptyList = (List) view.getTag(R.id._name_removed__res_0x7f0b163f);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        for (int i = 0; i < listEmptyList.size(); i++) {
            accessibilityNodeInfoCompat.A0A((C0QJ) listEmptyList.get(i));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.A00.A0U(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.A00.A0Y(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return this.A00.A0W(view, i, bundle);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i) {
        this.A00.A0S(view, i);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.A00.A0V(view, accessibilityEvent);
    }

    public C0AG(C0U5 c0u5) {
        this.A00 = c0u5;
    }
}
