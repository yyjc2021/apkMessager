package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.base.Preconditions;

/* renamed from: X.Gme, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35193Gme implements HN5 {

    /* renamed from: $t */
    public final int f1872$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C35193Gme(Message message, HN5 hn5, MontageViewerFragment montageViewerFragment, int i) {
        this.f1872$t = i;
        this.A00 = montageViewerFragment;
        this.A01 = message;
        this.A02 = hn5;
    }

    @Override // p000X.HN5
    public final void CQk(FV1 fv1) {
        MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
        Message message = (Message) this.A01;
        HN5 hn5 = (HN5) this.A02;
        ThreadKey threadKey = fv1.A00;
        Preconditions.checkNotNull(threadKey);
        FbUserSession fbUserSession = montageViewerFragment.A06;
        if (fbUserSession != null) {
            new GA7(fbUserSession, montageViewerFragment.A05).A00(threadKey);
        }
        try {
            Preconditions.checkArgument(threadKey.equals(message.A0V), "Error! Message is created with stale thread key which is not matching current montage card. Sending this message will have it delivered to wrong thread!");
            hn5.CQk(fv1);
        } catch (IllegalArgumentException e) {
            C18960nH.A0Q("MontageViewerFragment", e, "Error! Message is created with stale thread key which is not matching current montage card. Sending this message will have it delivered to wrong thread!");
            ECG.A0X(montageViewerFragment).A0F();
            ECH.A1T(ECF.A10(montageViewerFragment.A1Q), 2132034523);
        }
    }
}
