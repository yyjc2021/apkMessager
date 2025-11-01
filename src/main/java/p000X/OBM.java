package p000X;

import android.os.Bundle;
import java.util.Collection;
import java.util.List;

/* loaded from: classes9.dex */
public final class OBM implements Runnable {
    public static final String __redex_internal_original_name = "OpenIDAuth$8$1";
    public final /* synthetic */ L9u A00;
    public final /* synthetic */ List A01;

    public OBM(L9u l9u, List list) {
        this.A00 = l9u;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        L9u l9u = this.A00;
        NNZ nnz = (NNZ) l9u.A00;
        List list = this.A01;
        Collection collection = (Collection) l9u.A01;
        Bundle bundleA01 = NNZ.A01(nnz, list);
        bundleA01.putStringArrayList("device_emails", AnonymousClass001.A0v(collection));
        if (nnz.A09.AH9(bundleA01)) {
            return;
        }
        OZR.A00(nnz);
    }
}
