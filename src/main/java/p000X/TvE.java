package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TvE implements Runnable {
    public static final String __redex_internal_original_name = "VisibilityFlippedItemAnimator$1";
    public final /* synthetic */ C135816Yi A00;
    public final /* synthetic */ ArrayList A01;

    public TvE(C135816Yi c135816Yi, ArrayList arrayList) {
        this.A00 = c135816Yi;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.A01;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C57172Shu c57172Shu = (C57172Shu) it.next();
            this.A00.A0Z(c57172Shu.A04, c57172Shu.A00, c57172Shu.A01, c57172Shu.A02, c57172Shu.A03);
        }
        arrayList.clear();
        this.A00.A0A.remove(arrayList);
    }
}
