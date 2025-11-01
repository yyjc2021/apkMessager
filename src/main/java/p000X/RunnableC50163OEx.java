package p000X;

import java.util.LinkedHashMap;
import java.util.concurrent.Callable;

/* renamed from: X.OEx */
/* loaded from: classes9.dex */
public final class RunnableC50163OEx implements Runnable {
    public static final String __redex_internal_original_name = "InstantGamePaymentsQueryHelper$fetchProductInfo$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ MUZ A01;
    public final /* synthetic */ C48364N0f A02;
    public final /* synthetic */ Callable A03;

    public RunnableC50163OEx(C45I c45i, MUZ muz, C48364N0f c48364N0f, Callable callable) {
        this.A01 = muz;
        this.A03 = callable;
        this.A00 = c45i;
        this.A02 = c48364N0f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ECH.A0d(this.A01.A03).A08(this.A00, "quicksilver_fetch_product_info_query", this.A03)) {
            return;
        }
        C48364N0f c48364N0f = this.A02;
        C48407N3n c48407N3n = c48364N0f.A02;
        NPc nPcA0R = AbstractC44810L6p.A0R(c48407N3n.A03);
        String strA00 = C18M.A00(229);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put(MJX.A07.value, strA00);
        NPc.A05(nPcA0R, linkedHashMapA10);
        c48407N3n.A07.C4g(c48364N0f.A05, "Existing request pending", C0RG.A0Y, "PENDING_REQUEST");
    }
}
