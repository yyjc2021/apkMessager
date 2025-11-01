package com.facebook.messaging.encryptedbackups.pinreset.bottomsheet;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass223;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C26861Ckl;
import p000X.C272118f;

/* loaded from: classes6.dex */
public final class EbPinResetSuccessBottomSheetFragment extends MigBottomSheetDialogFragment {
    public AnonymousClass223 A00;
    public final C26861Ckl A01 = new C26861Ckl(this);

    @NeverInline
    public EbPinResetSuccessBottomSheetFragment() {
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1687525755);
        super.onCreate(bundle);
        this.A00 = (AnonymousClass223) C272118f.A01(67219);
        C0DX.A08(531671591, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
    }
}
