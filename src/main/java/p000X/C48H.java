package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

/* renamed from: X.48H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C48H extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C48H(Context context, ViewPager2 viewPager2) {
        super(context);
        this.A00 = viewPager2;
    }

    @Override // p000X.AbstractC882949k
    public boolean A15(Bundle bundle, C43591vq c43591vq, C43651vw c43651vw, int i) {
        return super.A15(bundle, c43591vq, c43651vw, i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1Z(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        super.A1Z(accessibilityNodeInfoCompat, c43591vq, c43651vw);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A21(C43651vw c43651vw, int[] iArr) {
        ViewPager2 viewPager2 = this.A00;
        int i = viewPager2.A01;
        if (i == -1) {
            super.A21(c43651vw, iArr);
            return;
        }
        int iA02 = viewPager2.A02() * i;
        iArr[0] = iA02;
        iArr[1] = iA02;
    }
}
