package p000X;

import android.os.Bundle;
import java.util.Collection;
import java.util.List;

/* loaded from: classes9.dex */
public final class OBL implements Runnable {
    public static final String __redex_internal_original_name = "OpenIDAuth$6$1";
    public final /* synthetic */ LGU A00;
    public final /* synthetic */ List A01;

    public OBL(LGU lgu, List list) {
        this.A00 = lgu;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        LGU lgu = this.A00;
        NNZ nnz = (NNZ) lgu.A00;
        List list = this.A01;
        Collection collection = (Collection) lgu.A01;
        Bundle bundleA01 = NNZ.A01(nnz, list);
        bundleA01.putStringArrayList("device_emails", AnonymousClass001.A0v(collection));
        if (nnz.A09.AH9(bundleA01)) {
            return;
        }
        OZR.A00(nnz);
    }
}
