package com.facebook.messaging.business.bizrtc.pagertcsettings;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.A8B;
import p000X.AbstractC272018e;
import p000X.AbstractC35491g3;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C195069Id;
import p000X.C1GB;
import p000X.C41681s6;
import p000X.C9P3;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public class PageRTCDisableCallingWarningBottomSheet extends MigBottomSheetDialogFragment {
    public FbUserSession A00;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C9P3 c9p3 = new C9P3();
        C195069Id c195069Id = new C195069Id(c9p3, c41681s6, 0, 0);
        c195069Id.A03 = new String[]{"colorScheme", "fbUserSession", "primaryButtonClickHandler"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c195069Id.A02 = bitSetA1D;
        c195069Id.A01 = c9p3;
        c195069Id.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        c195069Id.A01.A01 = fbUserSession;
        c195069Id.A02.set(1);
        MigColorScheme migColorSchemeA1U = A1U();
        C9P3 c9p32 = c195069Id.A01;
        c9p32.A02 = migColorSchemeA1U;
        BitSet bitSet = c195069Id.A02;
        bitSet.set(0);
        c9p32.A00 = A8B.A00(this, 6);
        bitSet.set(2);
        AbstractC88894Cm.A05(bitSet, c195069Id.A03, 3);
        c195069Id.A0D();
        return c195069Id.A01;
    }

    public void A1e() {
        super.A0z();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(672982842);
        super.onCreate(bundle);
        this.A00 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A07(requireContext(), 65552));
        C0DX.A08(779212507, iA02);
    }
}
