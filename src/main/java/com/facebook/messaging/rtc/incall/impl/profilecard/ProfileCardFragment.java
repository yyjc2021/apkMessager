package com.facebook.messaging.rtc.incall.impl.profilecard;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.io.Serializable;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C190518y8;
import p000X.C24750yX;
import p000X.C40601pw;
import p000X.C4JB;
import p000X.CJ4;

/* loaded from: classes6.dex */
public final class ProfileCardFragment extends MigBottomSheetDialogFragment {
    public C40601pw A00;
    public CJ4 A01;
    public ProfileCardUserInfo A02;
    public final C4JB A03 = new C190518y8(this, 6);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(331809116);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("user_info");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1509198576, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A02 = (ProfileCardUserInfo) parcelable;
        Serializable serializable = requireArguments().getSerializable("style");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardStyle");
        this.A01 = (CJ4) serializable;
        this.overrideColorScheme = AbstractC22361AkM.A0W(this);
        requireContext();
        C40601pw c40601pw = (C40601pw) AbstractC22353AkE.A0r(this, 68132);
        this.A00 = c40601pw;
        if (c40601pw != null) {
            c40601pw.A02(this.A03);
        }
        C0DX.A08(235001519, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(428756293);
        C40601pw c40601pw = this.A00;
        if (c40601pw != null) {
            c40601pw.A03(this.A03);
        }
        super.onDestroy();
        C0DX.A08(-11212530, iA02);
    }
}
