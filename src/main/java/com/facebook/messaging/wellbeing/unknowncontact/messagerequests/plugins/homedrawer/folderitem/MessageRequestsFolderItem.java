package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.homedrawer.folderitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22363AkO;
import p000X.AbstractC29061Hl;
import p000X.C273418w;
import p000X.C35001Git;
import p000X.C4FL;
import p000X.CKX;
import p000X.HNK;

/* loaded from: classes7.dex */
public final class MessageRequestsFolderItem {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C4FL A03;
    public final CKX A04;
    public final HNK A05;

    public MessageRequestsFolderItem(Context context, FbUserSession fbUserSession, CKX ckx, HNK hnk) {
        AbstractC22363AkO.A1U(context, hnk, fbUserSession, ckx);
        this.A00 = context;
        this.A05 = hnk;
        this.A01 = fbUserSession;
        this.A04 = ckx;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 99138);
        this.A03 = new C35001Git(this, 6);
    }
}
