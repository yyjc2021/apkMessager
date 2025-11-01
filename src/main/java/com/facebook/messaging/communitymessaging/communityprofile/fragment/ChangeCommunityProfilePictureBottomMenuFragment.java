package com.facebook.messaging.communitymessaging.communityprofile.fragment;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigActionMenuDialogFragment;
import kotlin.jvm.functions.Function0;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C51p;
import p000X.DRS;
import p000X.InterfaceC165107nL;
import p000X.UBW;

/* loaded from: classes6.dex */
public final class ChangeCommunityProfilePictureBottomMenuFragment extends MigActionMenuDialogFragment {
    public static final String[] A09 = {"android.permission.CAMERA"};
    public UBW A00;
    public UBW A01;
    public InterfaceC165107nL A02;
    public C51p A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;
    public final C273418w A07 = C273518x.A00(67365);
    public final UBW A08 = DRS.A00(this, 43);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1181796274);
        super.onCreate(bundle);
        if (bundle != null) {
            this.A06 = bundle.getBoolean("arg_is_cover_photo");
        }
        C0DX.A08(-1067354038, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("arg_is_cover_photo", this.A06);
    }
}
