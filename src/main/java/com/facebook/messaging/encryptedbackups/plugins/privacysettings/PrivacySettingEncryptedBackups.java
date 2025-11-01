package com.facebook.messaging.encryptedbackups.plugins.privacysettings;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.setting.activity.EncryptedBackupsSettingActivity;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.InterfaceC36308HNj;
import p000X.TRw;

/* loaded from: classes11.dex */
public final class PrivacySettingEncryptedBackups {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC36308HNj A02;

    public final C27602CyP A00() throws Resources.NotFoundException {
        Context context = this.A00;
        String strA0t = C18N.A0t(context, 2132022178);
        String string = context.getResources().getString(2132022217);
        C24750yX.A0C(string);
        return ((C34350GJk) AbstractC272018e.A05(99787)).A01(new Intent(context, (Class<?>) EncryptedBackupsSettingActivity.class), TRw.A00.A01(context), null, string, strA0t, "secure_storage");
    }
}
