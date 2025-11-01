package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;

/* renamed from: X.GAr */
/* loaded from: classes7.dex */
public final class C34173GAr {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C34173GAr() {
        Context contextA0D = C18N.A0D();
        this.A00 = contextA0D;
        this.A04 = C27791Ba.A00(contextA0D, 69572);
        this.A01 = C273318u.A00(82889);
        this.A03 = AbstractC165607oQ.A0O();
        this.A02 = AbstractC93734aB.A0d();
    }

    public final Message A00(Bitmap bitmap, FbUserSession fbUserSession, Address address, ThreadKey threadKey, String str) {
        C24750yX.A0H(fbUserSession, 0, address);
        Location location = address.A00;
        SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", StringFormatUtil.formatStrLocaleSafe("messenger://location_share?lat=%f&long=%f", Double.valueOf(location.A00), Double.valueOf(location.A01)), null, null, null, null, AbstractC93744aC.A0k(this.A00.getResources(), 2132030543), address.A01, null, null, null, null, null, null, null, null, null, 0, 3003, false);
        A6P a6p = (A6P) C273418w.A0D(this.A04);
        SentShareAttachment sentShareAttachmentA00 = GF5.A00(AbstractC071909t.A00(AbstractC93754aD.A1b("tam_xma_preview_bitmap", bitmap)), null, sendTamXMAMessageParams);
        C5QF c5qfA0L = ECH.A0L(fbUserSession, threadKey, a6p, str);
        c5qfA0L.A0S = sentShareAttachmentA00;
        return AbstractC93734aB.A0g(c5qfA0L);
    }
}
