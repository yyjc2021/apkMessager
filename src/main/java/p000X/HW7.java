package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.orca.threadview.ThreadViewActivity;

/* loaded from: classes8.dex */
public final class HW7 extends View.AccessibilityDelegate {

    /* renamed from: $t */
    public final int f2144$t;
    public final Object A00;

    public HW7(Object obj, int i) {
        this.f2144$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.f2144$t != 0) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        C24750yX.A0I(view, accessibilityNodeInfo);
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
        accessibilityNodeInfoCompat.A0A(C0QJ.A0g);
        accessibilityNodeInfoCompat.A0G(((View) this.A00).getContentDescription().toString());
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f2144$t) {
            case 1:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                int i = C56319S0n.A1m;
                ((C77143i6) c56319S0n.A0u.get()).A00(accessibilityEvent);
                break;
            case 2:
                ((C77143i6) ((ThreadViewActivity) this.A00).A06.get()).A00(accessibilityEvent);
                break;
            case 3:
                AbstractC93764aE.A13(viewGroup, view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 65536) {
                    ((AbstractC39147IhN) this.A00).A0j();
                }
                break;
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }
}
