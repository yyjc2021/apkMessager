package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;

/* renamed from: X.9wH */
/* loaded from: classes5.dex */
public final class C9wH {
    public final C273418w A00 = C273318u.A00(68007);
    public final C273418w A01 = C273318u.A00(66055);

    public final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, MediaMessageItem mediaMessageItem) {
        Message messageAzZ;
        C5VO c5vo;
        if (!((C81553qT) C273418w.A0D(this.A01)).A00(fbUserSession) || !C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72340937326401722L) || (messageAzZ = mediaMessageItem.AzZ()) == null) {
            return false;
        }
        C2A9 c2a9A04 = messageAzZ.A04();
        C24750yX.A0C(c2a9A04);
        if (c2a9A04 == C2A9.A0M || c2a9A04 == C2A9.A0A || c2a9A04 == C2A9.A0V || messageAzZ.A2H || messageAzZ.A29) {
            return false;
        }
        if ((mediaMessageItem.BZv() && !mediaMessageItem.Ayd().A03()) || (c5vo = mediaMessageItem.Ayd().A0R) == C5VO.A0I || c5vo == C5VO.A07) {
            return ThreadKey.A0q(threadKey) || threadKey.A1L() || threadKey.A12() || threadKey.A11();
        }
        return false;
    }
}
