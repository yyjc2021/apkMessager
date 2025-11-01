package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.HgJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36969HgJ extends C43751w7 {
    public final /* synthetic */ C4BM A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36969HgJ(RecyclerView recyclerView, C4BM c4bm) {
        super(recyclerView);
        this.A00 = c4bm;
    }

    @Override // p000X.C43751w7, p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        C4BM c4bm = this.A00;
        int[] iArr = C4BM.A08;
        C0U5 c0u5 = c4bm.A00;
        if (c0u5 != null) {
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
        }
        accessibilityNodeInfoCompat.A0B(C0QJ.A0e);
        accessibilityNodeInfoCompat.A0B(C0QJ.A0Y);
        accessibilityNodeInfoCompat.A0B(C0QJ.A0b);
        accessibilityNodeInfoCompat.A0B(C0QJ.A0c);
        accessibilityNodeInfoCompat.A0B(C0QJ.A0Z);
        accessibilityNodeInfoCompat.A0B(C0QJ.A0X);
        accessibilityNodeInfoCompat.A02.setScrollable(false);
    }
}
