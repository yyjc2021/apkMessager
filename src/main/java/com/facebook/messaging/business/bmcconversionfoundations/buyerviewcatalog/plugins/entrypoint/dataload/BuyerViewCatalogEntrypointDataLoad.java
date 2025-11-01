package com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.dataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class BuyerViewCatalogEntrypointDataLoad {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C180548eO A03;
    public final Context A04;

    public BuyerViewCatalogEntrypointDataLoad(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, c180548eO, threadKey, fbUserSession);
        this.A04 = context;
        this.A03 = c180548eO;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A01(context, 98825);
    }
}
