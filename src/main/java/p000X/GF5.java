package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GF5 {
    public static final SentShareAttachment A00(Bundle bundle, Share share, SendTamXMAMessageParams sendTamXMAMessageParams) {
        FLS fls = FLS.A03;
        SentShareAttachment sentShareAttachment = new SentShareAttachment();
        sentShareAttachment.A01 = fls;
        sentShareAttachment.A04 = sendTamXMAMessageParams;
        sentShareAttachment.A00 = bundle;
        sentShareAttachment.A02 = share;
        sentShareAttachment.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sentShareAttachment;
    }

    public static final SentShareAttachment A01(Share share) {
        FLS fls = FLS.A05;
        SentShareAttachment sentShareAttachment = new SentShareAttachment();
        sentShareAttachment.A01 = fls;
        sentShareAttachment.A02 = share;
        sentShareAttachment.A03 = null;
        sentShareAttachment.A04 = null;
        sentShareAttachment.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sentShareAttachment;
    }
}
