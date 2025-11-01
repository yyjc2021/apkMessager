package com.facebook.messaging.msys.thread.customization.theme.creation;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.collect.SingletonImmutableSet;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C147606uW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C27309CsP;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27694D0d;
import p000X.C28146DNw;
import p000X.C5VO;
import p000X.FKM;

/* loaded from: classes6.dex */
public final class CustomThemeCreationFragment extends MigBottomSheetDialogFragment {
    public C27309CsP A00;
    public final C273418w A03 = AbstractC22354AkF.A0A();
    public final C273418w A04 = C273318u.A00(82597);
    public final C273418w A01 = C273318u.A00(82598);
    public final C273418w A02 = C273318u.A00(82596);
    public final C273418w A05 = AbstractC29061Hl.A02(this.fbUserSession, 68023);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-619242305);
        super.onCreate(bundle);
        if (bundle != null) {
            AbstractC22359AkK.A1D(this, getParentFragmentManager());
            i = -1825376614;
        } else {
            this.overrideColorScheme = AbstractC22361AkM.A0W(this);
            i = 486907235;
        }
        C0DX.A08(i, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iA08;
        int iA082;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C0M4 c0m4 = this.A05.A00;
        if (C18N.A1X(((C147606uW) c0m4.get()).A01, 72342281651692081L)) {
            iA08 = AbstractC93744aC.A05(this).getConfiguration().screenWidthDp;
            iA082 = AbstractC93744aC.A05(this).getConfiguration().screenHeightDp;
        } else {
            iA08 = C18N.A08(((C147606uW) c0m4.get()).A01, 72623756628133345L);
            iA082 = C18N.A08(((C147606uW) c0m4.get()).A01, 72623756628198882L);
        }
        int iA083 = C18N.A08(((C147606uW) c0m4.get()).A01, 72623756628329955L);
        CropImageParams cropImageParams = new CropImageParams(true, iA08, iA082, (iA083 * iA08) / iA082, iA083);
        FKM fkm = FKM.A03;
        C5VO c5vo = C5VO.A0G;
        new SingletonImmutableSet(c5vo);
        PickMediaDialogParams pickMediaDialogParams = new PickMediaDialogParams(cropImageParams, fkm, null, new SingletonImmutableSet(c5vo), true);
        C273418w.A0G(this.A04);
        C27694D0d.A00(getChildFragmentManager(), new C28146DNw(this, 2), pickMediaDialogParams);
    }
}
