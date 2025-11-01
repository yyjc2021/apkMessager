package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KUL implements Runnable {
    public static final String __redex_internal_original_name = "BaseBinder$1";
    public final /* synthetic */ KAH A00;
    public final /* synthetic */ List A01;

    public KUL(KAH kah, List list) {
        this.A00 = kah;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        KAH.A00(this.A00, this.A01);
    }
}
