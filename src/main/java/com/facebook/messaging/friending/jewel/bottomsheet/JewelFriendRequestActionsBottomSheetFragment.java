package com.facebook.messaging.friending.jewel.bottomsheet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.Executor;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.C119695kc;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C24499Bgm;
import p000X.C24750yX;
import p000X.C26893ClH;
import p000X.C27536Cws;
import p000X.C28534DcO;
import p000X.C34821em;
import p000X.C41681s6;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class JewelFriendRequestActionsBottomSheetFragment extends MigBottomSheetDialogFragment {
    public InterfaceC875145m A01;
    public C27536Cws A02;
    public int A00 = 1;
    public final C34821em A03 = (C34821em) AbstractC272018e.A05(67974);

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1F(bundle, layoutInflater, view, viewGroup);
        if (C18N.A1X(C1CO.A0B(this.fbUserSession, 0), 36323646525624702L)) {
            FbUserSession fbUserSession = this.fbUserSession;
            requireContext();
            Executor executorA1F = AbstractC93734aB.A1F(16398);
            C1E6.A0E(C28534DcO.A00(this, 36), ((C119695kc) AbstractC272018e.A05(67288)).A00(fbUserSession), executorA1F);
        }
        if (this.A02 == null) {
            A0z();
        }
    }

    public final C24499Bgm A1e(C41681s6 c41681s6) {
        long j = requireArguments().getLong("target_user_id");
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C26893ClH c26893ClH = new C26893ClH(this);
        FbUserSession fbUserSession = this.fbUserSession;
        int i = this.A00;
        C18P.A1I(fbUserSession, migColorSchemeA0d);
        C24499Bgm c24499Bgm = new C24499Bgm();
        c24499Bgm.A02 = fbUserSession;
        c24499Bgm.A04 = migColorSchemeA0d;
        c24499Bgm.A01 = j;
        c24499Bgm.A00 = i;
        c24499Bgm.A03 = c26893ClH;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24499Bgm;
    }
}
