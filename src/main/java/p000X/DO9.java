package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes6.dex */
public final class DO9 implements EAD {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ CKB A01;

    public DO9(ThreadKey threadKey, CKB ckb) {
        this.A01 = ckb;
        this.A00 = threadKey;
    }

    @Override // p000X.EAD
    public void CEW(String str) {
        if (this.A01 == CKB.A05) {
            new AnonymousClass873(C18O.A0g(this.A00)).A00(0, 26, str);
        }
    }

    @Override // p000X.EAD
    public void CEX() {
        if (this.A01 == CKB.A05) {
            new AnonymousClass873(C18O.A0g(this.A00)).A00(1, 26, null);
        }
    }

    @Override // p000X.EAD
    public void CRA(Message message, MediaResource mediaResource) {
    }
}
