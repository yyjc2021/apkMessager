package p000X;

import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.facebook.widget.SwitchCompat;

/* renamed from: X.CFx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25829CFx extends SwitchCompat implements CompoundButton.OnCheckedChangeListener {
    public C89744Gn A00;
    public boolean A01;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        C24750yX.A0G(compoundButton, 0);
        C89744Gn c89744Gn = this.A00;
        if (c89744Gn != null) {
            C27090Coh c27090Coh = new C27090Coh();
            c27090Coh.A00 = compoundButton;
            c27090Coh.A01 = z;
            c89744Gn.A00(c27090Coh);
        }
    }

    @Override // com.facebook.widget.SwitchCompat, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        C24750yX.A0G(accessibilityNodeInfo, 0);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
    }
}
