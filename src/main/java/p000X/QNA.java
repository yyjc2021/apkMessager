package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Platform;

/* loaded from: classes10.dex */
public final class QNA {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ AbstractC51642Owp A01;

    public QNA(FbUserSession fbUserSession, AbstractC51642Owp abstractC51642Owp) {
        this.A01 = abstractC51642Owp;
        this.A00 = fbUserSession;
    }

    public void A00(String str) {
        AbstractC51642Owp abstractC51642Owp = this.A01;
        AbstractC50867Og2.A0q(abstractC51642Owp, abstractC51642Owp.A06, Platform.stringIsNullOrEmpty(str) ? 2132021073 : 2132021072);
    }
}
