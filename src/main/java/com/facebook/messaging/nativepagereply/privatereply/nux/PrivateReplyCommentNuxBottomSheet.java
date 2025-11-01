package com.facebook.messaging.nativepagereply.privatereply.nux;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC26051CPu;
import p000X.C18P;
import p000X.C1GB;
import p000X.C22415AlF;
import p000X.C22951AuO;
import p000X.C41681s6;
import p000X.C9KK;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PrivateReplyCommentNuxBottomSheet extends MigBottomSheetDialogFragment {
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(100);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.fbUserSession;
        C22415AlF c22415AlF = new C22415AlF(this, 0);
        MigColorScheme migColorSchemeA1U = A1U();
        C18P.A1J(fbUserSession, migColorSchemeA1U);
        C9KK c9kk = new C9KK();
        c9kk.A00 = fbUserSession;
        c9kk.A02 = c22415AlF;
        c9kk.A01 = migColorSchemeA1U;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9kk;
    }
}
