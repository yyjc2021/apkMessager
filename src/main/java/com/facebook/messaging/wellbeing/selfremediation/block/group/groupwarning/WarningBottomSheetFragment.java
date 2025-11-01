package com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22363AkO;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C31939Ew5;
import p000X.C33968Fz2;
import p000X.C41681s6;
import p000X.F0f;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class WarningBottomSheetFragment extends MigBottomSheetDialogFragment {
    public F0f A00;
    public WarningBottomSheetParam A01;
    public final C33968Fz2 A02 = new C33968Fz2(this);

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        WarningBottomSheetParam warningBottomSheetParam = this.A01;
        if (warningBottomSheetParam == null) {
            C24750yX.A0O("param");
            throw C0RU.createAndThrow();
        }
        String str = warningBottomSheetParam.A03;
        String str2 = warningBottomSheetParam.A00;
        String str3 = warningBottomSheetParam.A01;
        String str4 = warningBottomSheetParam.A02;
        C33968Fz2 c33968Fz2 = this.A02;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(migColorSchemeA1U, str, str2, str3, str4);
        C24750yX.A0G(c33968Fz2, 7);
        C31939Ew5 c31939Ew5 = new C31939Ew5();
        c31939Ew5.A00 = fbUserSession;
        c31939Ew5.A02 = migColorSchemeA1U;
        c31939Ew5.A06 = str;
        c31939Ew5.A03 = str2;
        c31939Ew5.A04 = str3;
        c31939Ew5.A05 = str4;
        c31939Ew5.A01 = c33968Fz2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31939Ew5;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        F0f f0f = this.A00;
        if (f0f != null) {
            f0f.A08.A02();
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        WarningBottomSheetParam warningBottomSheetParam;
        int iA02 = C0DX.A02(1683820377);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (warningBottomSheetParam = (WarningBottomSheetParam) bundle2.getParcelable("param")) == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1192449116, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A01 = warningBottomSheetParam;
        C0DX.A08(809151505, iA02);
    }
}
