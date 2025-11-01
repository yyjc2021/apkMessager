package com.facebook.messaging.montage.inboxunit.activenow;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.AnonymousClass348;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C2QP;
import p000X.C2QR;
import p000X.C48U;
import p000X.C56512ft;
import p000X.C78453ki;
import p000X.InterfaceC881948z;

/* loaded from: classes6.dex */
public final class InboxTrayActiveNowListBottomsheetFragment extends MigBottomSheetDialogFragment {
    public C2QR A00;
    public InterfaceC881948z A01;
    public C2QP A02;
    public List A03;

    @NeverInline
    public static final void A06(C48U c48u, InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment) {
        C2QR c2qr;
        if (c48u instanceof C78453ki) {
            InterfaceC881948z interfaceC881948z = inboxTrayActiveNowListBottomsheetFragment.A01;
            if (interfaceC881948z != null) {
                interfaceC881948z.Bnl((C78453ki) c48u);
                return;
            }
            return;
        }
        if (!(c48u instanceof C56512ft) || (c2qr = inboxTrayActiveNowListBottomsheetFragment.A00) == null) {
            return;
        }
        c2qr.A0B((C56512ft) c48u);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1522672047);
        super.onCreate(bundle);
        A0u(true);
        C0DX.A08(1606902144, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C2QP c2qp = this.A02;
        if (c2qp != null) {
            C2QP.A08(this.fbUserSession, new AnonymousClass348(C0RG.A01, C0RG.A00, Integer.valueOf(AbstractC22359AkK.A05(this.A03)), null), c2qp, C0RG.A1O, null);
        }
    }
}
