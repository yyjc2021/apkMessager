package com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.time.Instant;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC462821t;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1DM;
import p000X.C22F;
import p000X.C23081Awm;
import p000X.C24750yX;
import p000X.C28061Ce;
import p000X.C29054DmG;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.C48c;
import p000X.DG6;
import p000X.DMU;
import p000X.EnumC25999CMt;
import p000X.InterfaceC17960lN;

/* loaded from: classes6.dex */
public final class EbDefaultUpsellBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public C23081Awm A00;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1357053146);
        super.onCreate(bundle);
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(this, 11);
        C0K4 c0k4A00 = C29687Dwg.A00(C0RG.A0C, C29687Dwg.A01(this, 8), 9);
        C23081Awm c23081Awm = (C23081Awm) AbstractC22358AkJ.A0w(C29687Dwg.A01(c0k4A00, 10), c29687DwgA01, C29677DwW.A00(c0k4A00, null, 16), AbstractC93734aB.A1G(C23081Awm.class));
        this.A00 = c23081Awm;
        if (c23081Awm == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        if (bundle == null) {
            DMU dmu = c23081Awm.A03;
            EnumC25999CMt enumC25999CMt = EnumC25999CMt.A04;
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(dmu.A06);
            long j = dmu.A03;
            String string = enumC25999CMt.toString();
            AbstractC22355AkG.A1T(userFlowLoggerA0O, string, j, false);
            AbstractC93744aC.A0O(dmu.A06).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
            dmu.A00 = enumC25999CMt;
            dmu.A02 = true;
            dmu.A09("DEFAULT_EB_UPSELL_IMPRESSION");
            C22F c22f = c23081Awm.A05;
            FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22f);
            C28061Ce c28061Ce = C1DM.A5s;
            dmu.A0B("DISMISS_COUNT", fbSharedPreferencesA03.Atr(AbstractC462821t.A00(c22f, c28061Ce), 0));
            C48c c48cA02 = C22F.A02(c22f);
            c48cA02.Ck8(AbstractC462821t.A00(c22f, c28061Ce), C22F.A03(c22f).Atr(AbstractC462821t.A00(c22f, c28061Ce), 0) + 1);
            c48cA02.commitImmediately();
            InterfaceC17960lN interfaceC17960lNA00 = C22F.A00(c22f);
            C24750yX.A0G(interfaceC17960lNA00, 0);
            Instant instantOfEpochMilli = Instant.ofEpochMilli(interfaceC17960lNA00.now());
            C24750yX.A0C(instantOfEpochMilli);
            C48c c48cA022 = C22F.A02(c22f);
            c48cA022.CkB(AbstractC462821t.A00(c22f, C1DM.A5t), instantOfEpochMilli.toEpochMilli());
            c48cA022.commitImmediately();
            C29054DmG.A04(c23081Awm, null, AbstractC93754aD.A10(), 34);
        }
        getChildFragmentManager().A1M(new DG6(c23081Awm, 8), this, "EbUpsellBsIntroFragment");
        getChildFragmentManager().A1M(new DG6(c23081Awm, 9), this, "EbUpsellPinSetupFragment");
        C0DX.A08(1867620081, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1806670307);
        C23081Awm c23081Awm = this.A00;
        if (c23081Awm == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        boolean zIsChangingConfigurations = requireActivity().isChangingConfigurations();
        boolean zIsFinishing = requireActivity().isFinishing();
        if ((!zIsChangingConfigurations || zIsFinishing) && !AbstractC22359AkK.A1Y(c23081Awm.A01.get("isFlowFinished"))) {
            c23081Awm.A03.A07("DEFAULT_EB_UPSELL_PIN_BOTTOM_SHEET_DISMISS");
            C22F c22f = c23081Awm.A05;
            AbstractC22354AkF.A1X(C22F.A02(c22f), AbstractC462821t.A00(c22f, C1DM.A5r), false);
        }
        super.onDestroy();
        C0DX.A08(49073248, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            C0A7 c0a7A0H = AbstractC22360AkL.A0H(this);
            c0a7A0H.A0T(new EbUpsellBsIntroFragment(), "EbUpsellBsIntroFragment", R.id._name_removed__res_0x7f0b0456);
            c0a7A0H.A06();
        }
        C29054DmG.A04(this, null, AbstractC22355AkG.A0D(this), 32);
    }
}
