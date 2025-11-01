package com.facebook.messaging.navigation.plugins.communities.standalonecommunitiesdrawerfolder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import p000X.AbstractC22363AkO;
import p000X.C22598AoH;
import p000X.C22750Ar1;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.CKX;

/* loaded from: classes7.dex */
public final class StandaloneCommunitiesDrawerFolderImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final CKX A02;
    public final C22598AoH A03;
    public final Context A04;

    public StandaloneCommunitiesDrawerFolderImplementation(Context context, FbUserSession fbUserSession, CKX ckx, C22598AoH c22598AoH) {
        AbstractC22363AkO.A1U(context, c22598AoH, fbUserSession, ckx);
        this.A04 = context;
        this.A03 = c22598AoH;
        this.A00 = fbUserSession;
        this.A02 = ckx;
        C273418w c273418wA00 = C27791Ba.A00(context, 83039);
        this.A01 = c273418wA00;
        ((C22750Ar1) C273418w.A0D(c273418wA00)).A02(CommunityMessagingCommunityType.A03);
    }
}
