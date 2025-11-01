package com.facebook.messaging.archivedchats.plugins.archive.folderitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import p000X.AbstractC26466Ce0;
import p000X.AbstractC93764aE;
import p000X.BRJ;
import p000X.C18N;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C33901cz;
import p000X.C4C0;
import p000X.C52;
import p000X.CKX;
import p000X.EnumC25945CKr;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.U9Q;

/* loaded from: classes7.dex */
public final class ArchiveFolderItem {
    public Context A00;
    public FbUserSession A01;
    public CKX A02;

    public final BRJ A00() {
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        CKX ckx = this.A02;
        AbstractC93764aE.A13(context, fbUserSession, ckx);
        C4C0 c4c0 = (C4C0) C1C7.A02(context, fbUserSession, 99140);
        U9Q u9q = EnumC25945CKr.A03.iconColor;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A09);
        C52 c52 = new C52(EnumC34131dQ.A1G, u9q);
        String strA0t = C18N.A0t(context, 2132018718);
        int i = c4c0.A00.A00;
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        return new BRJ(null, ckx, c52, folderNameDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, c33901cz, i), null, strA0t, null);
    }
}
