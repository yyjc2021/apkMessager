package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.attachment.image.ThreadViewImageAttachmentView;

/* loaded from: classes7.dex */
public final class EZA extends AbstractC36459HTy {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G1B A01;
    public final /* synthetic */ ThreadViewImageAttachmentView A02;

    public EZA(FbUserSession fbUserSession, G1B g1b, ThreadViewImageAttachmentView threadViewImageAttachmentView) {
        this.A02 = threadViewImageAttachmentView;
        this.A00 = fbUserSession;
        this.A01 = g1b;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        C2CD c2cd;
        Uri uri;
        ThreadViewImageAttachmentView threadViewImageAttachmentView = this.A02;
        CallerContext callerContext = ThreadViewImageAttachmentView.A0Q;
        C2A6 c2a6 = threadViewImageAttachmentView.A0O;
        FbUserSession fbUserSession = this.A00;
        Message message = threadViewImageAttachmentView.A0C;
        if (!c2a6.A03(C0RG.A00) || (message != null && C2A7.A0B(fbUserSession, message))) {
            G1B g1b = this.A01;
            if (g1b.A01.isEmpty() || (c2cd = (C2CD) C18N.A0p(g1b.A01)) == null || (uri = c2cd.A05) == null) {
                return;
            }
            uri.toString();
        }
    }
}
