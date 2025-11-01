package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.BitSet;

/* renamed from: X.8W7 */
/* loaded from: classes5.dex */
public final class C8W7 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8W6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C8W7(C41681s6 c41681s6, C8W6 c8w6) {
        super(c8w6, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "imageAttachmentData", "item", "theme", "threadKey"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c8w6;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C8W6 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 5);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(ImageAttachmentData imageAttachmentData) {
        this.A01.A07 = imageAttachmentData;
        this.A02.set(1);
    }

    public void A2R(InterfaceC187048r6 interfaceC187048r6) {
        this.A01.A08 = interfaceC187048r6;
        this.A02.set(3);
    }

    public void A2S(ThreadKey threadKey) {
        this.A01.A09 = threadKey;
        this.A02.set(4);
    }

    public void A2T(C181488gO c181488gO) {
        this.A01.A0E = c181488gO;
        this.A02.set(2);
    }
}
