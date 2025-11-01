package p000X;

import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KQw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42918KQw implements Runnable {
    public static final String __redex_internal_original_name = "StickerUpdateDebouncer$runnable$1";
    public final /* synthetic */ JTG A00;

    public RunnableC42918KQw(JTG jtg) {
        this.A00 = jtg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JTG jtg = this.A00;
        HashSet hashSet = jtg.A04;
        synchronized (hashSet) {
            List listA0m = AbstractC12100Xa.A0m(hashSet);
            if (!listA0m.isEmpty()) {
                Function1 function1 = jtg.A00;
                if (function1 != null) {
                    function1.invoke(listA0m);
                }
                hashSet.clear();
            }
            jtg.A01 = false;
        }
    }
}
