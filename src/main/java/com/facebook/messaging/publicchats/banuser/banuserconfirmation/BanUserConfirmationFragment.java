package com.facebook.messaging.publicchats.banuser.banuserconfirmation;

import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import p000X.AbstractC165617oR;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC26051CPu;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C22951AuO;
import p000X.C30185ECc;
import p000X.C31902EvT;
import p000X.C32695FXh;
import p000X.C33869FxI;
import p000X.C34820Gfu;
import p000X.C41681s6;
import p000X.C93784aG;
import p000X.ECI;
import p000X.ViewOnClickListenerC34510Gai;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BanUserConfirmationFragment extends MigBottomSheetDialogFragment {
    public C34820Gfu A00;
    public C30185ECc A01;
    public C32695FXh A02;
    public C93784aG A03;
    public final C33869FxI A04 = new C33869FxI(this);

    public static final User A06(BanUserConfirmationFragment banUserConfirmationFragment) {
        Object parcelable;
        int i = Build.VERSION.SDK_INT;
        Bundle bundleRequireArguments = banUserConfirmationFragment.requireArguments();
        if (i >= 33) {
            parcelable = bundleRequireArguments.getParcelable("user", User.class);
            if (parcelable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            parcelable = bundleRequireArguments.getParcelable("user");
            if (parcelable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return (User) parcelable;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(100);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        this.A01 = ECI.A0S();
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        User userA06 = A06(this);
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 114);
        C18Q.A0W(fbUserSession, migColorSchemeA1U, userA06);
        C31902EvT c31902EvT = new C31902EvT();
        c31902EvT.A01 = fbUserSession;
        c31902EvT.A02 = migColorSchemeA1U;
        c31902EvT.A03 = userA06;
        c31902EvT.A00 = viewOnClickListenerC34510GaiA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31902EvT;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1512651063);
        super.onCreate(bundle);
        this.A03 = AbstractC22358AkJ.A0l();
        this.A02 = (C32695FXh) AbstractC165617oR.A0l(this, 98779);
        C0DX.A08(-1470404168, iA02);
    }
}
