package p000X;

import java.util.Iterator;

/* renamed from: X.8Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC175618Hq implements Runnable {
    public static final String __redex_internal_original_name = "EffectAvailabilitySharedStateImpl$updateListeners$1";
    public final /* synthetic */ C175478Hb A00;

    public RunnableC175618Hq(C175478Hb c175478Hb) {
        this.A00 = c175478Hb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.A00.A0M.iterator();
        while (it.hasNext()) {
            ((C8HX) it.next()).A00.A08();
        }
    }
}
