package p000X;

import java.util.List;

/* renamed from: X.5iA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC118575iA implements Runnable {
    public static final String __redex_internal_original_name = "RecyclerBinder$postReleaseComponentTreeHolders$1";
    public final /* synthetic */ List A00;

    public RunnableC118575iA(List list) {
        this.A00 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = C44291x3.A1E;
        List list = this.A00;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C51612Qg c51612Qg = (C51612Qg) list.get(i2);
            if (c51612Qg != null) {
                c51612Qg.A04();
            }
        }
    }
}
