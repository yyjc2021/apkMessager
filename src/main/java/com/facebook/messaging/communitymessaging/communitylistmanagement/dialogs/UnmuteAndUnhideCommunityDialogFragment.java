package com.facebook.messaging.communitymessaging.communitylistmanagement.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC48312Ay;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.DCC;
import p000X.DialogInterfaceOnClickListenerC27864DBb;

/* loaded from: classes6.dex */
public final class UnmuteAndUnhideCommunityDialogFragment extends AbstractC48312Ay {
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        long j = requireArguments().getLong("COMMUNITY_ID");
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(this, AbstractC22358AkJ.A0l());
        C273418w c273418wA00 = C273318u.A00(101066);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA0L, 65699);
        c23061AwOA0V.A0M(2132034886);
        c23061AwOA0V.A05(2132034884);
        c23061AwOA0V.A07(DCC.A00);
        c23061AwOA0V.A0D(new DialogInterfaceOnClickListenerC27864DBb(0, j, c273418wA00, this, c273418wA02, fbUserSessionA0L), 2132034885);
        return c23061AwOA0V.A0L();
    }
}
