package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.As1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22807As1 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MMCTMComposerDefaultOptInSecondaryDataLoader A01;
    public final /* synthetic */ ThreadKey A02;

    public C22807As1(FbUserSession fbUserSession, MMCTMComposerDefaultOptInSecondaryDataLoader mMCTMComposerDefaultOptInSecondaryDataLoader, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A01 = mMCTMComposerDefaultOptInSecondaryDataLoader;
        this.A00 = fbUserSession;
    }
}
