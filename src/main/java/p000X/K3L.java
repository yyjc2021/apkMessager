package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class K3L implements InterfaceC50439OSs {
    public static final K3L A00 = new K3L();

    @Override // p000X.InterfaceC50439OSs
    public final int B6c(View view, int i) {
        if (view instanceof C37396HpZ) {
            view = ((C37396HpZ) view).A01;
        }
        int measuredHeight = view.getMeasuredHeight();
        return measuredHeight > i ? i : measuredHeight;
    }
}
