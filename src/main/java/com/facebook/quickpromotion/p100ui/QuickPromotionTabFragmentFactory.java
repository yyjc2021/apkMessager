package com.facebook.quickpromotion.p100ui;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import p000X.AnonymousClass001;
import p000X.C1BN;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC44217Ksz;
import p000X.LT0;
import p000X.NF0;

/* loaded from: classes9.dex */
public final class QuickPromotionTabFragmentFactory implements InterfaceC44217Ksz {
    public final C273418w A00 = C273518x.A00(131680);

    @Override // p000X.InterfaceC44217Ksz
    public Fragment AKN(Intent intent) {
        LT0 lt0A01 = ((NF0) C273418w.A0D(this.A00)).A01(intent, C1BN.A02());
        if (lt0A01 != null) {
            return lt0A01;
        }
        throw AnonymousClass001.A0O();
    }
}
