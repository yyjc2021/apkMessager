package com.facebook.messaging.avatar.style2.p027ui;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22408Al8;
import p000X.C22429AlT;
import p000X.C22445All;
import p000X.C23136Axn;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class AutoMigrationBannerFragment extends MigBottomSheetDialogFragment {
    public final C0K4 A00;

    public AutoMigrationBannerFragment() {
        C22445All c22445All = new C22445All(this, 34);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C22445All(new C22445All(this, 31), 32));
        this.A00 = AbstractC22352AkD.A0C(new C22445All(c0k4A00, 33), c22445All, C22408Al8.A08(null, c0k4A00, 18), AbstractC93734aB.A1G(C23136Axn.class));
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22429AlT.A0D(this, AbstractC22355AkG.A0E(this), 42);
    }
}
