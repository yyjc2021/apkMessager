package com.facebook.messaging.aibot.nux;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.Serializable;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C143036mS;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27265Crd;
import p000X.C28051Cd;
import p000X.C2J8;
import p000X.C2J9;
import p000X.C2ON;
import p000X.C34781ei;
import p000X.C45401z8;
import p000X.C50942Ne;
import p000X.EnumC170477xf;

/* loaded from: classes6.dex */
public final class MetaAiMessageSharingFeatureNuxFragment extends MigBottomSheetDialogFragment {
    public C50942Ne A00;
    public C34781ei A01;
    public C27265Crd A02;
    public MigColorScheme A03;
    public C2J8 A04;
    public C143036mS A05;
    public C45401z8 A06;

    public static final EnumC170477xf A06(MetaAiMessageSharingFeatureNuxFragment metaAiMessageSharingFeatureNuxFragment) {
        Bundle bundle = metaAiMessageSharingFeatureNuxFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable(AbstractC93724aA.A00(793)) : null;
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.xapp.messaging.aibot.sharing.models.MetaAiMessageSharingFeature");
        return (EnumC170477xf) serializable;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-667992987);
        super.onCreate(bundle);
        this.A04 = AbstractC165627oS.A10();
        this.A03 = AbstractC22361AkM.A0V(this);
        this.A05 = AbstractC22361AkM.A0S(this);
        this.A00 = (C50942Ne) C272118f.A01(67758);
        this.A06 = (C45401z8) C272118f.A01(67779);
        this.A01 = AbstractC22359AkK.A0U();
        C0DX.A08(-1928087002, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Boolean boolValueOf;
        ThreadKey threadKeyA0a;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C2J8 c2j8 = this.A04;
        if (c2j8 != null) {
            Bundle bundle = this.mArguments;
            Serializable serializable = bundle != null ? bundle.getSerializable("MetaAiMessageSharingFeatureNuxFragment.entry_point") : null;
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
            C2ON c2on = (C2ON) serializable;
            Bundle bundle2 = this.mArguments;
            ThreadKey threadKey = null;
            if (bundle2 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "MetaAiMessageSharingFeatureNuxFragment.thread_key")) == null) {
                boolValueOf = null;
            } else {
                threadKey = threadKeyA0a;
                boolValueOf = Boolean.valueOf(threadKeyA0a.A15());
            }
            C2J8.A07(c2on, C2J9.A00(threadKey), c2j8, boolValueOf, "cancel");
        }
        C27265Crd c27265Crd = this.A02;
        if (c27265Crd == null) {
            C24750yX.A0O("listener");
            throw C0RU.createAndThrow();
        }
        if (c27265Crd.A03) {
            return;
        }
        c27265Crd.A00.invoke();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        ThreadKey threadKeyA0a;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C45401z8 c45401z8 = this.A06;
        if (c45401z8 == null) {
            C24750yX.A0O("aiBotPrefs");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.fbUserSession;
        EnumC170477xf enumC170477xfA06 = A06(this);
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, enumC170477xfA06);
        FbSharedPreferences fbSharedPreferencesA03 = C45401z8.A03(c45401z8);
        C28051Cd c28051CdA00 = C45401z8.A05(c45401z8).A00("meta_ai_feature_nux_impression_count");
        String string = enumC170477xfA06.toString();
        int iAtr = fbSharedPreferencesA03.Atr(C18O.A0K(c28051CdA00, string), 0);
        if (iAtr > 0) {
            c45401z8.A0F(fbUserSession, enumC170477xfA06);
        } else {
            C18O.A1H(C45401z8.A02(c45401z8), C18O.A0K(C45401z8.A04(c45401z8, "meta_ai_feature_nux_impression_count"), string), iAtr);
        }
        C2J8 c2j8 = this.A04;
        if (c2j8 != null) {
            Bundle bundle2 = this.mArguments;
            Serializable serializable = bundle2 != null ? bundle2.getSerializable("MetaAiMessageSharingFeatureNuxFragment.entry_point") : null;
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.AIAgentEntryPoint");
            C2ON c2on = (C2ON) serializable;
            Bundle bundle3 = this.mArguments;
            ThreadKey threadKey = null;
            if (bundle3 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle3, "MetaAiMessageSharingFeatureNuxFragment.thread_key")) == null) {
                boolValueOf = null;
            } else {
                threadKey = threadKeyA0a;
                boolValueOf = Boolean.valueOf(threadKeyA0a.A15());
            }
            C2J8.A09(c2on, C2J9.A00(threadKey), c2j8, boolValueOf, null, zA0Q ? 1 : 0);
        }
    }
}
