package com.facebook.messaging.storagemanagement.upsells.bottomsheet;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22354AkF;
import p000X.AbstractC29061Hl;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18P;
import p000X.C22M;
import p000X.C24750yX;
import p000X.C27015CnR;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27585Cy6;
import p000X.C462421p;

/* loaded from: classes6.dex */
public final class StorageManagementUpsellBottomSheetFragment extends MigBottomSheetDialogFragment {
    public final C273418w A00 = AbstractC22354AkF.A09();
    public final C273418w A01 = C273518x.A00(82307);
    public final C27015CnR A02 = new C27015CnR(this);

    @NeverInline
    public StorageManagementUpsellBottomSheetFragment() {
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C462421p c462421p = (C462421p) AbstractC29061Hl.A06(C18P.A0L(this), 68191);
        ((C22M) C273418w.A0D(c462421p.A06)).A02(C273418w.A00(c462421p.A02));
        C0M4 c0m4 = this.A01.A00;
        ((C27585Cy6) c0m4.get()).A00(C0RG.A0C);
        ((C27585Cy6) c0m4.get()).A01("STORAGE_UPSELL_IMPRESSION");
    }
}
