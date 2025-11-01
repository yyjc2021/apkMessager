package com.facebook.messaging.aibot.nux;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C143036mS;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2J8;
import p000X.C2ON;

/* loaded from: classes6.dex */
public final class CommunityAiBotMentionsNuxFragment extends MigBottomSheetDialogFragment {
    public C143036mS A00;
    public MigColorScheme A01;
    public C2J8 A02;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1571461098);
        super.onCreate(bundle);
        this.A00 = AbstractC22361AkM.A0S(this);
        this.A01 = AbstractC22361AkM.A0V(this);
        this.A02 = AbstractC165627oS.A10();
        C0DX.A08(-726648027, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ThreadKey threadKeyA0a;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        AbstractC22363AkO.A12(this);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C2J8 c2j8 = this.A02;
        if (c2j8 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        Bundle bundle = this.mArguments;
        C2ON c2onA0H = AbstractC22356AkH.A0H(bundle != null ? bundle.getSerializable("arg_entry_point") : null);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "arg_thread_key")) == null) {
            threadKeyA0a = null;
        }
        c2j8.A0W(c2onA0H, fbUserSessionA0L, threadKeyA0a, false);
    }
}
