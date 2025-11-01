package com.facebook.messaging.navigation.plugins.settingsfolder.folderitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22363AkO;
import p000X.C124255t9;
import p000X.C35429Grt;
import p000X.CKX;
import p000X.HNK;

/* loaded from: classes7.dex */
public final class SettingsFolderItem {
    public final Context A00;
    public final FbUserSession A01;
    public final CKX A02;
    public final HNK A03;
    public final C124255t9 A04;

    public SettingsFolderItem(Context context, FbUserSession fbUserSession, CKX ckx, HNK hnk) {
        AbstractC22363AkO.A1U(context, fbUserSession, ckx, hnk);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = ckx;
        this.A03 = hnk;
        this.A04 = C124255t9.A00(context, fbUserSession, new C35429Grt(this, 1));
    }
}
