package p000X;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.Hpw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37404Hpw extends C0U5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ M2P A01;

    public C37404Hpw(Context context, M2P m2p) {
        this.A01 = m2p;
        this.A00 = context;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.A0Z(view, accessibilityNodeInfoCompat);
        C0QJ c0qj = C0QJ.A08;
        accessibilityNodeInfoCompat.A0A(new C0QJ(32, this.A00.getResources().getString(2132033485)));
    }
}
