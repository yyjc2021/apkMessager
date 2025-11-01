package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LAS implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerSeenHeadsController$SortingRunnable";
    public final List A00;
    public final Map A01;
    public final C0M4 A02 = C271818c.A00(16426);
    public final Map A03;

    public LAS(List list, Map map, Map map2) {
        this.A01 = map;
        this.A03 = map2;
        this.A00 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayListA0v = AnonymousClass001.A0v(this.A03.entrySet());
        Collections.sort(arrayListA0v, new LAc(this, 2));
        C18N.A14(this.A02).execute(new LAT(this, arrayListA0v));
    }
}
