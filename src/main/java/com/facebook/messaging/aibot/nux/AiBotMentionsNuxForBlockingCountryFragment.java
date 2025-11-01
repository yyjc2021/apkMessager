package com.facebook.messaging.aibot.nux;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C113505Ud;
import p000X.C143036mS;
import p000X.C24750yX;
import p000X.C2J8;
import p000X.C2J9;
import p000X.C2ON;
import p000X.C34781ei;

/* loaded from: classes6.dex */
public final class AiBotMentionsNuxForBlockingCountryFragment extends MigBottomSheetDialogFragment {
    public C143036mS A00;
    public MigColorScheme A01;
    public C2J8 A02;

    public static final C2ON A06(AiBotMentionsNuxForBlockingCountryFragment aiBotMentionsNuxForBlockingCountryFragment) {
        Bundle bundle = aiBotMentionsNuxForBlockingCountryFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable(AbstractC93724aA.A00(578)) : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-477607504);
        super.onCreate(bundle);
        this.A01 = AbstractC22361AkM.A0V(this);
        this.A00 = AbstractC22361AkM.A0S(this);
        this.A02 = AbstractC165627oS.A10();
        C0DX.A08(-1657147737, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        ThreadKey threadKeyA0a;
        ThreadKey threadKeyA0a2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C143036mS c143036mS = this.A00;
        if (c143036mS == null) {
            str = "aiBotNuxUtils";
        } else {
            FbUserSession fbUserSession = this.fbUserSession;
            C24750yX.A0G(fbUserSession, 0);
            C143036mS.A03(c143036mS);
            boolean z = C34781ei.A04(fbUserSession) instanceof C113505Ud;
            str = "logger";
            C2J8 c2j8 = this.A02;
            if (z) {
                if (c2j8 != null) {
                    FbUserSession fbUserSession2 = this.fbUserSession;
                    C2ON c2onA06 = A06(this);
                    Bundle bundle2 = this.mArguments;
                    if (bundle2 == null || (threadKeyA0a2 = AbstractC22352AkD.A0a(bundle2, "AiBotMentionsNuxForBlockingCountryFragment.thread_key")) == null) {
                        threadKeyA0a2 = null;
                    }
                    C24750yX.A0G(fbUserSession2, 0);
                    C2J8.A0A(c2onA06, C2J9.A00(threadKeyA0a2), c2j8, AbstractC165647oU.A0W(threadKeyA0a2), null, 1, 65);
                    return;
                }
            } else if (c2j8 != null) {
                FbUserSession fbUserSession3 = this.fbUserSession;
                C2ON c2onA062 = A06(this);
                Bundle bundle3 = this.mArguments;
                if (bundle3 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle3, "AiBotMentionsNuxForBlockingCountryFragment.thread_key")) == null) {
                    threadKeyA0a = null;
                }
                c2j8.A0X(c2onA062, fbUserSession3, threadKeyA0a, false);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
