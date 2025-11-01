package p000X;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Htk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37611Htk extends C43751w7 {
    public final /* synthetic */ AbstractC882949k A00;
    public final /* synthetic */ C37521HsG A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37611Htk(AbstractC882949k abstractC882949k, RecyclerView recyclerView, C37521HsG c37521HsG) {
        super(recyclerView);
        this.A01 = c37521HsG;
        this.A00 = abstractC882949k;
    }

    @Override // p000X.C43751w7, p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean zA0U = C24750yX.A0U(view, accessibilityNodeInfoCompat);
        super.A0Z(view, accessibilityNodeInfoCompat);
        int size = this.A01.A0K().size();
        AbstractC882949k abstractC882949k = this.A00;
        int i = abstractC882949k.A1o() ? size : 1;
        if (!abstractC882949k.A1n()) {
            size = 1;
        }
        accessibilityNodeInfoCompat.A02.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i, size, zA0U, zA0U ? 1 : 0));
    }
}
