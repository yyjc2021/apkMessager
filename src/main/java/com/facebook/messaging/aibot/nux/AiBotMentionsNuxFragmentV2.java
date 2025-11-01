package com.facebook.messaging.aibot.nux;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C143036mS;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2J8;
import p000X.C2ON;

/* loaded from: classes6.dex */
public final class AiBotMentionsNuxFragmentV2 extends MigBottomSheetDialogFragment {
    public C143036mS A00;
    public MigColorScheme A01;
    public C2J8 A02;

    public static final C2ON A06(AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2) {
        Bundle bundle = aiBotMentionsNuxFragmentV2.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable(AbstractC93724aA.A00(579)) : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    public static final ThreadKey A0B(AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2) {
        ThreadKey threadKeyA0a;
        Bundle bundle = aiBotMentionsNuxFragmentV2.mArguments;
        if (bundle == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle, AbstractC93724aA.A00(580))) == null) {
            return null;
        }
        return threadKeyA0a;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-174407368);
        super.onCreate(bundle);
        this.A01 = AbstractC22361AkM.A0V(this);
        this.A00 = AbstractC22361AkM.A0S(this);
        this.A02 = AbstractC165627oS.A10();
        C0DX.A08(724421563, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C2J8 c2j8 = this.A02;
        if (c2j8 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.fbUserSession;
        C2ON c2onA06 = A06(this);
        ThreadKey threadKeyA0B = A0B(this);
        Bundle bundle = this.mArguments;
        c2j8.A0W(c2onA06, fbUserSession, threadKeyA0B, bundle != null ? bundle.getBoolean("AiBotMentionsNuxFragmentV2.enable_unified_nux") : false);
        C0X0 parentFragmentManager = getParentFragmentManager();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("ai_bot_mentions_nux_accepted_key", true);
        parentFragmentManager.A1P("ai_bot_mentions_nux_request_key", bundleA0G);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C2J8 c2j8 = this.A02;
        if (c2j8 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.fbUserSession;
        C2ON c2onA06 = A06(this);
        ThreadKey threadKeyA0B = A0B(this);
        Bundle bundle2 = this.mArguments;
        c2j8.A0X(c2onA06, fbUserSession, threadKeyA0B, bundle2 != null ? bundle2.getBoolean("AiBotMentionsNuxFragmentV2.enable_unified_nux") : false);
    }
}
