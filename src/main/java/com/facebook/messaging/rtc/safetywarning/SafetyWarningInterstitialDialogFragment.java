package com.facebook.messaging.rtc.safetywarning;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import p000X.AEJ;
import p000X.AbstractC165627oS;
import p000X.AbstractC26499CeY;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C209069wg;
import p000X.C209369xS;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.DialogC39082Ift;
import p000X.InterfaceC22112Afu;

/* loaded from: classes5.dex */
public final class SafetyWarningInterstitialDialogFragment extends AbstractC48312Ay {
    public Dialog A00;
    public InterfaceC22112Afu A01;
    public final C273418w A02 = C273318u.A02(this, 66203);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        SafetyWarningInterstitialViewState safetyWarningInterstitialViewState = (SafetyWarningInterstitialViewState) requireArguments().getParcelable("safety_warning_interstitial_view_state");
        if (safetyWarningInterstitialViewState == null) {
            throw AnonymousClass001.A0O();
        }
        Context contextRequireContext = requireContext();
        ImmutableList immutableList = safetyWarningInterstitialViewState.A02;
        String str = safetyWarningInterstitialViewState.A04;
        C24750yX.A0C(str);
        String str2 = safetyWarningInterstitialViewState.A06;
        C24750yX.A0C(str2);
        C209069wg c209069wg = new C209069wg();
        c209069wg.A01 = new AEJ(this, 9);
        c209069wg.A00(safetyWarningInterstitialViewState.A03);
        c209069wg.A00 = safetyWarningInterstitialViewState.A00();
        C209369xS c209369xS = new C209369xS(c209069wg);
        C209069wg c209069wg2 = new C209069wg();
        c209069wg2.A01 = new AEJ(this, 10);
        c209069wg2.A00(safetyWarningInterstitialViewState.A05);
        c209069wg2.A00 = safetyWarningInterstitialViewState.A01();
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c209369xS, (Object) new C209369xS(c209069wg2));
        C24750yX.A0C(immutableListM412of);
        DialogC39082Ift dialogC39082IftA00 = AbstractC26499CeY.A00(contextRequireContext, AbstractC165627oS.A0o(this.A02), immutableListM412of, str, str2, immutableList, false);
        this.A00 = dialogC39082IftA00;
        C24750yX.A0K(dialogC39082IftA00, "null cannot be cast to non-null type com.facebook.fbui.bottomsheetdialog.BottomSheetDialog");
        return dialogC39082IftA00;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        InterfaceC22112Afu interfaceC22112Afu = this.A01;
        if (interfaceC22112Afu != null) {
            interfaceC22112Afu.CGv();
        }
    }
}
