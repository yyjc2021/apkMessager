package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.upload.base.NoOpMediaUploadManagerImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6Hq */
/* loaded from: classes4.dex */
public final class C131646Hq {
    public final C273418w A00 = C273518x.A00(67425);

    public HRG A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        return ThreadKey.A0v(threadKey) ? (NoOpMediaUploadManagerImpl) C1C7.A05(fbUserSession, 100419) : ThreadKey.A0Y(threadKey) ? (C30263EFq) C1C7.A02(null, fbUserSession, 83237) : ((C54182bI) this.A00.A00.get()).A00(threadKey) ? (C179908d1) C1C7.A02(null, fbUserSession, 67995) : (C117235fD) C1C7.A02(null, fbUserSession, 132620);
    }
}
