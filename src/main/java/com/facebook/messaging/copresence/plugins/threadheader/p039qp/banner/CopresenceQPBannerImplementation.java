package com.facebook.messaging.copresence.plugins.threadheader.p039qp.banner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC90674Kz;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class CopresenceQPBannerImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final AbstractC90674Kz A02;
    public final ThreadKey A03;

    public CopresenceQPBannerImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        C24750yX.A0J(abstractC90674Kz, threadKey);
        this.A00 = context;
        this.A02 = abstractC90674Kz;
        this.A03 = threadKey;
        this.A01 = fbUserSession;
    }
}
