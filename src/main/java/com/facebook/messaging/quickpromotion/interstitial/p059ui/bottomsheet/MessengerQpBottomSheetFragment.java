package com.facebook.messaging.quickpromotion.interstitial.p059ui.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C23Q;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MessengerQpBottomSheetFragment extends MigNuxBottomSheet {
    public InterstitialTrigger A00;
    public C23Q A01;
    public MessengerQuickPromotionViewModel A02;

    public final MessengerQuickPromotionViewModel A1g() {
        MessengerQuickPromotionViewModel messengerQuickPromotionViewModel = this.A02;
        if (messengerQuickPromotionViewModel != null) {
            return messengerQuickPromotionViewModel;
        }
        C24750yX.A0O("quickPromotionViewModel");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable thA0i;
        int i;
        Parcelable.Creator creator;
        int iA02 = C0DX.A02(2146007583);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A01 = (C23Q) AbstractC29061Hl.A06(C18P.A0L(this), 115545);
        Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(MessengerQuickPromotionViewModel.class.getDeclaredField("CREATOR"));
        if (creatorA0F != null) {
            Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundleRequireArguments, creatorA0F, MessengerQuickPromotionViewModel.class, "qp_view_model");
            if (parcelableA0I != null) {
                MessengerQuickPromotionViewModel messengerQuickPromotionViewModel = (MessengerQuickPromotionViewModel) parcelableA0I;
                C24750yX.A0G(messengerQuickPromotionViewModel, 0);
                this.A02 = messengerQuickPromotionViewModel;
                Object objA0r = AbstractC22355AkG.A0r(InterstitialTrigger.class);
                if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                    thA0i = AbstractC22361AkM.A0i(InterstitialTrigger.class);
                    i = -1062247870;
                } else {
                    Parcelable parcelableA0I2 = AbstractC22358AkJ.A0I(bundleRequireArguments, creator, InterstitialTrigger.class, "qp_trigger");
                    if (parcelableA0I2 != null) {
                        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) parcelableA0I2;
                        C24750yX.A0G(interstitialTrigger, 0);
                        this.A00 = interstitialTrigger;
                        C0DX.A08(-1705246067, iA02);
                        return;
                    }
                    thA0i = AnonymousClass001.A0P("An InterstitialTrigger must be passed via intent");
                    i = 46495165;
                }
            } else {
                thA0i = AnonymousClass001.A0P("A MessengerQuickPromotionViewModel object must be passed via intent");
                i = -1647728976;
            }
        } else {
            thA0i = AbstractC22361AkM.A0i(MessengerQuickPromotionViewModel.class);
            i = -1061307113;
        }
        C0DX.A08(i, iA02);
        throw thA0i;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        Window window;
        int iA02 = C0DX.A02(-1564219048);
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(48);
        }
        C0DX.A08(1944714227, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        C23Q c23q = this.A01;
        if (c23q == null) {
            str = "quickPromotionMsysManager";
        } else {
            long j = A1g().A00;
            InterstitialTrigger interstitialTrigger = this.A00;
            if (interstitialTrigger != null) {
                InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                c23q.A04(interstitialTriggerContext != null ? interstitialTriggerContext.A00("client_context_id") : null, null, j);
                return;
            }
            str = "trigger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
