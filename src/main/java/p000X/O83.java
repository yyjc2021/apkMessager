package p000X;

import java.util.Iterator;

/* loaded from: classes9.dex */
public final class O83 implements Runnable {
    public static final String __redex_internal_original_name = "FbLocationSource$2";
    public final /* synthetic */ C49948O5i A00;

    public O83(C49948O5i c49948O5i) {
        this.A00 = c49948O5i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA0u = C18O.A0u(this.A00.mRequests);
        while (itA0u.hasNext()) {
            C46856MTb c46856MTb = (C46856MTb) itA0u.next();
            c46856MTb.A02.A0C(c46856MTb.A00, c46856MTb.A01, c46856MTb.A03, null);
        }
    }
}
