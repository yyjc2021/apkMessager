package androidx.compose.foundation.gestures;

import java.util.List;
import p000X.C57329SlT;
import p000X.TCs;

/* loaded from: classes11.dex */
public abstract class DragGestureDetectorKt {
    public static final float A00 = 0.125f / 18.0f;

    public static final boolean A00(TCs tCs, long j) {
        Object obj;
        List list = tCs.A03;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (((C57329SlT) obj).A02 == j) {
                break;
            }
            i++;
        }
        C57329SlT c57329SlT = (C57329SlT) obj;
        if (c57329SlT != null && c57329SlT.A0D) {
            z = true;
        }
        return !z;
    }
}
