package com.facebook.messaging.rtc.marketplace.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22361AkM;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C29465Dt4;
import p000X.C29466Dt5;

/* loaded from: classes6.dex */
public final class MarketplaceCallingRequestBottomSheetFragment extends MigBottomSheetDialogFragment {
    public MigColorScheme A00;
    public Function0 A03 = C29466Dt5.A00;
    public Function0 A02 = C29465Dt4.A00;
    public String A01 = "";

    @NeverInline
    public MarketplaceCallingRequestBottomSheetFragment() {
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1352034877);
        super.onCreate(bundle);
        this.A00 = AbstractC22361AkM.A0V(this);
        this.A01 = requireArguments().getString("name", "");
        C0DX.A08(-1946325272, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        this.A02.invoke();
    }
}
