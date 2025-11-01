package p000X;

import android.view.accessibility.AccessibilityNodeInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11760Vo {
    public Object A00;

    public static C11760Vo A00(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfoObtain = AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2);
        C11760Vo c11760Vo = new C11760Vo();
        c11760Vo.A00 = collectionItemInfoObtain;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11760Vo;
    }
}
