package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TvF implements Runnable {
    public static final String __redex_internal_original_name = "VisibilityFlippedItemAnimator$2";
    public final /* synthetic */ C135816Yi A00;
    public final /* synthetic */ ArrayList A01;

    public TvF(C135816Yi c135816Yi, ArrayList arrayList) {
        this.A00 = c135816Yi;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.A01;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.A00.A0a((C57266Sjz) it.next());
        }
        arrayList.clear();
        this.A00.A08.remove(arrayList);
    }
}
