package com.facebook.messaging.blocking;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.google.common.base.Preconditions;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.C23061AwO;
import p000X.C93784aG;
import p000X.ECH;
import p000X.ECJ;
import p000X.GUS;

/* loaded from: classes7.dex */
public class AskToUnblockDialogFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public BlockUnblockParams A01;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        C93784aG c93784aGA0U = ECH.A0U();
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A01 = (BlockUnblockParams) bundle2.getParcelable("params");
        }
        Preconditions.checkNotNull(this.A01);
        String str = this.A01.A02;
        C23061AwO c23061AwOA04 = c93784aGA0U.A04(getContext());
        String strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A05(this), str, 2132034794);
        c23061AwOA04.A0M(2132034795);
        c23061AwOA04.A0J(strA0l);
        GUS.A02(c23061AwOA04, this, 7, 2132034778);
        c23061AwOA04.A0B(GUS.A00(this, 6), 2132019730);
        c23061AwOA04.A0K(false);
        return c23061AwOA04.A0L();
    }
}
