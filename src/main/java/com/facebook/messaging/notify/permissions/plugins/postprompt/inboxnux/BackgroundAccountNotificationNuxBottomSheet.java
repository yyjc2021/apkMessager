package com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44809L6o;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C5Y4;
import p000X.CAZ;
import p000X.COA;
import p000X.ECr;
import p000X.InterfaceC50504OVv;
import p000X.N3U;
import p000X.NQE;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class BackgroundAccountNotificationNuxBottomSheet extends MigNuxBottomSheet implements INeueNuxMilestoneFragment {
    public N3U A00;
    public BackgroundAccountNotificationManager A01;
    public final C273418w A02 = C27791Ba.A01(this, 132370);
    public final View.OnClickListener A04 = ViewOnClickListenerC34510Gai.A00(this, 107);
    public final View.OnClickListener A03 = ViewOnClickListenerC34510Gai.A00(this, 106);

    @Override // com.facebook.mig.nux.MigNuxBottomSheet
    public BW5 A1e() {
        String strA0q = AbstractC22356AkH.A0q(this, AbstractC22360AkL.A0q(requireContext()), 2132019054);
        CAZ caz = new CAZ(COA.A0E, null);
        String strA02 = C18P.A0Y().A0a.A02();
        if (strA02.length() == 0) {
            strA02 = getString(2132019051);
        }
        C24750yX.A0E(strA02);
        String strA0q2 = AbstractC22356AkH.A0q(this, strA02, 2132019050);
        String strA0x = AbstractC22354AkF.A0x(this, 2132019053);
        return new BW5(new BT7(this.A04, this.A03, strA0x, getString(2132019052), true), caz, strA0q2, null, strA0q, null, true, true);
    }

    @Override // com.facebook.base.fragment.NavigableFragment
    public void D1j(InterfaceC50504OVv interfaceC50504OVv) {
    }

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1626933281);
        super.onCreate(bundle);
        this.A01 = (BackgroundAccountNotificationManager) AbstractC29061Hl.A06(this.fbUserSession, 100220);
        this.A00 = (N3U) AbstractC165617oR.A0l(this, 132369);
        C0M4 c0m4 = this.A02.A00;
        ((NQE) c0m4.get()).A0F(AbstractC44809L6o.A00(44));
        ((NQE) c0m4.get()).A09 = getClass();
        C0DX.A08(1999047897, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-28747113);
        super.onStart();
        BackgroundAccountNotificationManager backgroundAccountNotificationManager = this.A01;
        if (backgroundAccountNotificationManager != null) {
            ((C5Y4) C273418w.A0D(backgroundAccountNotificationManager.A04)).A00(ECr.A00(backgroundAccountNotificationManager, 78), true);
            BackgroundAccountNotificationManager backgroundAccountNotificationManager2 = this.A01;
            if (backgroundAccountNotificationManager2 != null) {
                backgroundAccountNotificationManager2.A04(requireContext());
                C0DX.A08(1312391260, iA02);
                return;
            }
        }
        C24750yX.A0O("backgroundAccountNotificationManager");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        N3U n3u = this.A00;
        if (n3u == null) {
            C24750yX.A0O("nuxAnalyticsLogger");
            throw C0RU.createAndThrow();
        }
        n3u.A03("background_account_notification");
    }
}
