package com.facebook.messaging.accountsettings.plugins.settings.mesetting;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC10200Or;
import p000X.AbstractC33009Fhk;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.EnumC93794aH;
import p000X.GI3;
import p000X.GTB;

/* loaded from: classes7.dex */
public final class AccountSettingsSetting {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final void A00(Context context, AccountSettingsSetting accountSettingsSetting) {
        GI3 gi3 = (GI3) C273418w.A0D(accountSettingsSetting.A03);
        FbUserSession fbUserSession = accountSettingsSetting.A01;
        C24750yX.A0G(fbUserSession, 0);
        Uri.Builder builderBuildUpon = GI3.A00(gi3, "settings").buildUpon();
        builderBuildUpon.appendQueryParameter("ref", "messenger_settings");
        AbstractC10200Or.A09(context, GTB.A00(context, builderBuildUpon.build(), fbUserSession, (GTB) C273418w.A0D(gi3.A00), null, AbstractC33009Fhk.A00(EnumC93794aH.A01), false));
    }
}
