package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;

/* loaded from: classes7.dex */
public final class EH4 implements HN7 {
    public final FbUserSession A00;
    public final /* synthetic */ EH2 A01;

    public EH4(FbUserSession fbUserSession, EH2 eh2) {
        this.A01 = eh2;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HN7
    public void CFr(MontageBucket montageBucket, String str, long j) {
        boolean zContains;
        EH2 eh2 = this.A01;
        synchronized (eh2) {
            zContains = eh2.A0H.contains(Long.valueOf(j));
        }
        if (zContains) {
            EH2.A01(this.A00, montageBucket, eh2);
        }
    }
}
