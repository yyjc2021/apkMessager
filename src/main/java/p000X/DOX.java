package p000X;

import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DOX implements InterfaceC30079E7q {

    /* renamed from: $t */
    public final int f1263$t;
    public final Object A00;

    public DOX(Object obj, int i) {
        this.f1263$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC30079E7q
    public void CTR(Message message, String str) throws NumberFormatException {
        String str2;
        if (this.f1263$t != 0) {
            B51.A03((B51) this.A00, message, str);
            return;
        }
        MetaAiDigestComposerLayout metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) this.A00;
        C43961wV c43961wV = metaAiDigestComposerLayout.A09;
        if (c43961wV == null) {
            str2 = "replyStatusViewStubHolder";
        } else {
            MontageViewerReplyStatusView montageViewerReplyStatusView = (MontageViewerReplyStatusView) c43961wV.A01();
            String str3 = metaAiDigestComposerLayout.A0C;
            if (str3 == null) {
                str2 = "userId";
            } else {
                montageViewerReplyStatusView.A0G((User) ((C30299EHe) AbstractC272018e.A07(AbstractC93734aB.A0B(metaAiDigestComposerLayout), 66697)).A01(C18N.A0a(str3)).get(), 3000L);
                CYX cyx = metaAiDigestComposerLayout.A01;
                if (cyx != null) {
                    cyx.A01(message);
                    metaAiDigestComposerLayout.A03();
                    return;
                }
                str2 = "metaAiDigestMessageHandler";
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
