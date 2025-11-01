package p000X;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class O8L implements Runnable {
    public static final String __redex_internal_original_name = "MsysBannerDataSource$loadAndUpdate$1$4";
    public final /* synthetic */ LBl A00;

    public O8L(LBl lBl) {
        this.A00 = lBl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LBl lBl = this.A00;
        Iterator itA10 = AnonymousClass001.A10(lBl.A0C);
        while (itA10.hasNext()) {
            Map.Entry entry = (Map.Entry) C18N.A0o(itA10);
            ((Function1) entry.getValue()).invoke(lBl.A0E.get(entry.getKey()));
        }
    }
}
