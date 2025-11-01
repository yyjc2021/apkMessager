package com.facebook.messaging.navigation.plugins.communities.zerochatsuggestioncommunitiesdrawerfolder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.BRK;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C22598AoH;
import p000X.C30874EdP;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CKX;
import p000X.EDM;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ZeroChatSuggestionCommunitiesDrawerFolderImplementation {
    public Context A00;
    public FbUserSession A01;
    public CKX A02;
    public C22598AoH A03;
    public ListenableFuture A04;
    public Integer A05;
    public List A06;

    public ZeroChatSuggestionCommunitiesDrawerFolderImplementation(Context context, FbUserSession fbUserSession, CKX ckx, C22598AoH c22598AoH) {
        AbstractC22363AkO.A1U(context, c22598AoH, ckx, fbUserSession);
        this.A00 = context;
        this.A03 = c22598AoH;
        this.A02 = ckx;
        this.A01 = fbUserSession;
        this.A06 = C17700kr.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final BRK A00() {
        Integer num = C0RG.A01;
        String string = this.A00.getString(2132035686);
        List list = this.A06;
        Integer num2 = this.A05;
        if (num2 == null) {
            num2 = C0RG.A00;
        }
        return new BRK(null, num, num2, string, null, null, list, false);
    }

    public final void A01() {
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C30874EdP.class, null, "CommunitiesWithZeroChatQuery", null, "fbandroid", null, 890010040, 0, 893092087L, 893092087L, false, true));
        c84793wtA0F.A0B(300L);
        c84793wtA0F.A0C(3600L);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, c84793wtA0F);
        this.A04 = settableFutureA0T;
        EDM.A02(settableFutureA0T, this, AbstractC93734aB.A1F(16437), 53);
    }
}
