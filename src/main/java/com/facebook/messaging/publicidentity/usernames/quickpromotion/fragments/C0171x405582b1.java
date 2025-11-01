package com.facebook.messaging.publicidentity.usernames.quickpromotion.fragments;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AEW;
import p000X.AWu;
import p000X.AbstractC22998Av9;
import p000X.AbstractC26051CPu;
import p000X.AbstractC93744aC;
import p000X.C0C4;
import p000X.C195699Kq;
import p000X.C1GB;
import p000X.C22490AmU;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C82;
import p000X.E8O;
import redex.C$StoreFenceHelper;

/* renamed from: com.facebook.messaging.publicidentity.usernames.quickpromotion.fragments.MessengerPublicIdentityUsernamesUpsellNuxSecondaryBottomSheetFragment */
/* loaded from: classes5.dex */
public final class C0171x405582b1 extends MigBottomSheetDialogFragment {
    public final E8O A00 = new AEW(this);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C82();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public E8O A1T(C41681s6 c41681s6) {
        return this.A00;
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        Uri uriA04;
        String strBGD = ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(AbstractC22998Av9.A00)).BGD(36887086104577738L);
        if (strBGD == null || strBGD.length() == 0) {
            uriA04 = null;
        } else {
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(strBGD);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        AWu aWu = new AWu(this, 1);
        C22490AmU c22490AmU = uriA04 != null ? new C22490AmU(35, this, uriA04) : null;
        C24750yX.A0H(fbUserSession, 1, migColorSchemeA1U);
        C195699Kq c195699Kq = new C195699Kq();
        c195699Kq.A00 = fbUserSession;
        c195699Kq.A01 = migColorSchemeA1U;
        c195699Kq.A02 = aWu;
        c195699Kq.A03 = c22490AmU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195699Kq;
    }
}
