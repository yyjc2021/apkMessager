package com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.bottomsheet.fragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18P;
import p000X.C23077Awi;
import p000X.C24356BeT;
import p000X.C26838CkN;
import p000X.C27128CpK;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29054DmG;
import p000X.C29677DwW;
import p000X.C29688Dwh;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbIrbProgressBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C23077Awi A00;
    public final C273418w A01 = C273518x.A00(82210);

    public static final C24356BeT A06(EbIrbProgressBottomSheetFragment ebIrbProgressBottomSheetFragment) {
        FbUserSession fbUserSession = ebIrbProgressBottomSheetFragment.fbUserSession;
        MigColorScheme migColorSchemeA1U = ebIrbProgressBottomSheetFragment.A1U();
        if (ebIrbProgressBottomSheetFragment.A00 == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        float fA01 = (float) (((EbIrbBackupProgressApi) C273418w.A0D(r0.A01)).A01() / 100.0d);
        C26838CkN c26838CkN = new C26838CkN(ebIrbProgressBottomSheetFragment);
        C18P.A1I(fbUserSession, migColorSchemeA1U);
        C24356BeT c24356BeT = new C24356BeT();
        c24356BeT.A01 = fbUserSession;
        c24356BeT.A03 = migColorSchemeA1U;
        c24356BeT.A00 = fA01;
        c24356BeT.A02 = c26838CkN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24356BeT;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-965871672);
        super.onCreate(bundle);
        C0M4 c0m4 = this.A01.A00;
        C27128CpK c27128CpK = (C27128CpK) c0m4.get();
        C0M4 c0m42 = c27128CpK.A01.A00;
        UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m42);
        long j = c27128CpK.A00;
        AbstractC22359AkK.A1R(userFlowLoggerA0b, "IRB_STATUS_BANNER", j);
        AbstractC22360AkL.A17(c0m42, "IRB_STATUS_BANNER", j);
        C27128CpK c27128CpK2 = (C27128CpK) c0m4.get();
        AbstractC93744aC.A0O(c27128CpK2.A01).flowMarkPoint(c27128CpK2.A00, "IRB_STATUS_BANNER_IMPRESSION");
        C29688Dwh c29688DwhA01 = C29688Dwh.A01(this, 24);
        C0K4 c0k4A00 = C29688Dwh.A00(C0RG.A0C, C29688Dwh.A01(this, 21), 22);
        this.A00 = (C23077Awi) AbstractC22358AkJ.A0w(C29688Dwh.A01(c0k4A00, 23), c29688DwhA01, C29677DwW.A00(c0k4A00, null, 27), AbstractC93734aB.A1G(C23077Awi.class));
        C29054DmG.A04(this, null, AbstractC22356AkH.A13(this), 47);
        C0DX.A08(-7846955, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1077709384);
        C23077Awi c23077Awi = this.A00;
        if (c23077Awi == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        C29054DmG.A04(c23077Awi, null, AbstractC93754aD.A10(), 48);
        AbstractC165627oS.A0L().A05(this);
        C27128CpK c27128CpK = (C27128CpK) C273418w.A0D(this.A01);
        AbstractC93744aC.A0O(c27128CpK.A01).flowEndSuccess(c27128CpK.A00);
        super.onDestroy();
        AbstractC22353AkE.A1B(this);
        C0DX.A08(196784689, iA02);
    }
}
