package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hpx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37405Hpx extends C0U5 {

    /* renamed from: $t */
    public final int f2212$t;
    public final Object A00;
    public final String A01;

    public C37405Hpx(String str, Object obj, int i) {
        this.f2212$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.f2212$t == 0) {
            boolean zA0V = C24750yX.A0V(view, accessibilityNodeInfoCompat);
            super.A0Z(view, accessibilityNodeInfoCompat);
            C2KC.A03(accessibilityNodeInfoCompat, C0RG.A02);
            accessibilityNodeInfoCompat.A0J(zA0V);
            accessibilityNodeInfoCompat.A0K(AbstractC165627oS.A1Z(this.A01, (Function1) this.A00));
            return;
        }
        boolean zA0U = C24750yX.A0U(view, accessibilityNodeInfoCompat);
        super.A0Z(view, accessibilityNodeInfoCompat);
        C2KC.A03(accessibilityNodeInfoCompat, (Integer) this.A00);
        String str = this.A01;
        if (str != null && str.length() != 0) {
            AbstractC165627oS.A1D(accessibilityNodeInfoCompat, str);
            return;
        }
        accessibilityNodeInfoCompat.A0L(zA0U);
        accessibilityNodeInfoCompat.A02.setLongClickable(zA0U);
        accessibilityNodeInfoCompat.A0B(C0QJ.A08);
        accessibilityNodeInfoCompat.A0B(C0QJ.A0L);
    }
}
