package com.facebook.messaging.universallinks.receiver;

import android.os.ResultReceiver;
import p000X.AbstractC22359AkK;
import p000X.AbstractServiceC44822L7e;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18P;
import p000X.C47781Mo9;
import p000X.MjI;

/* loaded from: classes9.dex */
public final class InstallReferrerFetchJobIntentService extends AbstractServiceC44822L7e {
    public ResultReceiver A00;
    public C0M4 A01;
    public C47781Mo9 A02;

    public InstallReferrerFetchJobIntentService() {
        super("InstallReferrerFetchJobIntentService");
    }

    public static final void A03(InstallReferrerFetchJobIntentService installReferrerFetchJobIntentService) {
        C0M4 c0m4 = installReferrerFetchJobIntentService.A01;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC22359AkK.A1Q(C18P.A0V(c0m4), MjI.A00);
    }
}
