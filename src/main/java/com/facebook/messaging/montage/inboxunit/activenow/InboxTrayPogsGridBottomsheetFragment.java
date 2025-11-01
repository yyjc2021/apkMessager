package com.facebook.messaging.montage.inboxunit.activenow;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.Map;
import p000X.AnonymousClass348;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C27408CuV;
import p000X.C2QP;
import p000X.C44791xx;
import p000X.InterfaceC881948z;
import p000X.InterfaceC90114Ij;

/* loaded from: classes6.dex */
public final class InboxTrayPogsGridBottomsheetFragment extends MigBottomSheetDialogFragment {
    public static final C27408CuV A05 = new C27408CuV();
    public C44791xx A00;
    public InterfaceC881948z A01;
    public InterfaceC90114Ij A02;
    public C2QP A03;
    public Map A04;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1537708468);
        super.onCreate(bundle);
        A0u(true);
        C0DX.A08(-925703857, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C2QP c2qp = this.A03;
        if (c2qp != null) {
            FbUserSession fbUserSession = this.fbUserSession;
            Integer num = C0RG.A1O;
            Integer num2 = C0RG.A00;
            Integer num3 = C0RG.A01;
            Map map = this.A04;
            C2QP.A08(fbUserSession, new AnonymousClass348(num2, num3, Integer.valueOf(map != null ? map.size() : 0), null), c2qp, num, null);
        }
    }
}
