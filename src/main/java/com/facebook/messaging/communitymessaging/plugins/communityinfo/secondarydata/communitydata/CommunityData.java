package com.facebook.messaging.communitymessaging.plugins.communityinfo.secondarydata.communitydata;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93764aE;
import p000X.C1C7;
import p000X.C30392ELa;
import p000X.C34131G8i;
import p000X.LBf;

/* loaded from: classes9.dex */
public final class CommunityData {
    public final LiveData A00;
    public final Observer A01;
    public final C34131G8i A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C30392ELa A05;
    public final ThreadKey A06;

    public CommunityData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC93764aE.A0k(1, context, c34131G8i, fbUserSession);
        this.A03 = context;
        this.A06 = threadKey;
        this.A02 = c34131G8i;
        this.A04 = fbUserSession;
        C30392ELa c30392ELa = (C30392ELa) C1C7.A05(fbUserSession, 100309);
        this.A05 = c30392ELa;
        this.A00 = c30392ELa.A00(threadKey.A0w());
        this.A01 = LBf.A00(this, 8);
    }
}
