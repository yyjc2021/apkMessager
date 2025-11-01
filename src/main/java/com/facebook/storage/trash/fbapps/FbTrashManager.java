package com.facebook.storage.trash.fbapps;

import java.io.File;
import p000X.AbstractC28831Gk;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC76653fj;

/* loaded from: classes4.dex */
public final class FbTrashManager implements InterfaceC76653fj {
    public final File A03 = AbstractC28831Gk.A00(C18N.A0D()).AZT(null, 331000889);
    public final C273418w A00 = AbstractC93734aB.A0Y();
    public final C273418w A01 = C273518x.A00(16422);
    public final C273418w A02 = C273518x.A00(65992);

    public final void A00() {
        C273418w.A0E(this.A01).execute(new Runnable() { // from class: X.5Uc
            public static final String __redex_internal_original_name = "FbTrashManager$emptyAsync$1";

            @Override // java.lang.Runnable
            public final void run() {
                C0PT.A01(this.A00.A03);
            }
        });
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToMinimum() {
        A00();
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToNothing() {
        A00();
    }
}
