package com.facebook.messaging.aibot.aiplugins.subscriptions.dialog;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import p000X.AbstractC22352AkD;
import p000X.AbstractC62092re;
import p000X.C0DX;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22463Am3;
import p000X.C24750yX;
import p000X.C25753CBr;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27383Ctz;
import p000X.C27848D9r;
import p000X.CBK;
import p000X.DR2;
import p000X.DT2;
import p000X.E8F;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class AiSingleSubscriptionBottomSheetDialogFragment extends BaseMigBottomSheetDialogFragment {
    public static final C27383Ctz A03 = new C27383Ctz();
    public LithoView A00;
    public LithoView A01;
    public final C273418w A02 = C273318u.A00(82520);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(13158537);
        super.onDestroyView();
        this.A01 = null;
        this.A00 = null;
        C0DX.A08(1305761969, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b09c4);
        DR2 dr2 = new DR2(this);
        C27848D9r c27848D9r = (C27848D9r) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.fbUserSession;
        long j = requireArguments().getLong("subscription_id");
        C24750yX.A0G(fbUserSession, 0);
        CBK cbk = (CBK) C1C7.A05(fbUserSession, 82519);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cbk, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT2(11, j, new C25753CBr(interfaceExecutorC879147rA0P, cbk), cbk, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(new C22463Am3((E8F) dr2, c27848D9r, 76));
    }
}
