package p000X;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class AUV implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayerEventBus$dispatchEventToSubscribersInternal$1";
    public final /* synthetic */ C7c1 A00;
    public final /* synthetic */ C6IC A01;
    public final /* synthetic */ List A02;

    public AUV(C7c1 c7c1, C6IC c6ic, List list) {
        this.A02 = list;
        this.A01 = c6ic;
        this.A00 = c7c1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            AbstractC1521779z abstractC1521779z = (AbstractC1521779z) ((Reference) it.next()).get();
            if (abstractC1521779z != null) {
                C6IC.A01(this.A00, abstractC1521779z);
            }
        }
    }
}
