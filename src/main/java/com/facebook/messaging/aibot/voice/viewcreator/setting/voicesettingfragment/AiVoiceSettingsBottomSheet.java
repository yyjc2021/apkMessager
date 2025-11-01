package com.facebook.messaging.aibot.voice.viewcreator.setting.voicesettingfragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC31971Xk;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C28218DQq;
import p000X.C73;
import p000X.C74;

/* loaded from: classes6.dex */
public final class AiVoiceSettingsBottomSheet extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public FbFrameLayout A01;
    public boolean A02;

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        MigColorScheme migColorSchemeA0W = AbstractC22361AkM.A0W(this);
        int iAlQ = migColorSchemeA0W.AlQ(C0RG.A1G);
        if (fragment instanceof C73) {
            C73 c73 = (C73) fragment;
            c73.A02 = migColorSchemeA0W;
            c73.A03 = Integer.valueOf(iAlQ);
            c73.A01 = new C28218DQq(this);
        } else if (fragment instanceof C74) {
            C74 c74 = (C74) fragment;
            c74.A03 = migColorSchemeA0W;
            c74.A04 = Integer.valueOf(iAlQ);
        }
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            lithoView.A11(A1T(AbstractC22352AkD.A0O(lithoView)).AJi(AbstractC22352AkD.A0O(lithoView), A1U()));
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(166473311);
        super.onCreate(bundle);
        this.overrideColorScheme = AbstractC22361AkM.A0W(this);
        C0DX.A08(149097660, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1474308484);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-1195619302, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b09c4);
        if (bundle == null) {
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
            C73 c73 = new C73();
            if ((AbstractC31971Xk.A00(AbstractC93734aB.A0B(view)) || !((activity = getActivity()) == null || activity.isFinishing())) && !c0x0A0C.A1S()) {
                C0A7 c0a7 = new C0A7(c0x0A0C);
                c0a7.A0T(c73, AbstractC93744aC.A0s(c73), R.id._name_removed__res_0x7f0b00de);
                c0a7.A0X(AbstractC93744aC.A0s(c73));
                c0a7.A06();
            }
        }
    }
}
