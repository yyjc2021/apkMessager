package p000X;

import android.util.Pair;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TtA implements Runnable {
    public static final String __redex_internal_original_name = "TransientArrowTigonLigerDataCollector$3";
    public final /* synthetic */ SAE A00;

    public TtA(SAE sae) {
        this.A00 = sae;
    }

    @Override // java.lang.Runnable
    public void run() {
        Pair pairA00 = C86133zg.A00();
        SAE sae = this.A00;
        Iterator itA12 = AnonymousClass001.A12(sae.A0A);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            entryA13.setValue(Integer.valueOf(AnonymousClass001.A01(entryA13.getValue()) + AbstractC50864Ofz.A06(pairA00)));
        }
        if (sae.A0H.isEmpty()) {
            return;
        }
        Iterator it = ((List) pairA00.first).iterator();
        while (it.hasNext()) {
            sae.A05((TE3) it.next());
        }
    }
}
