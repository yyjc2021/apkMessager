package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes8.dex */
public final class JVV {
    public final /* synthetic */ C42349K4c A00;

    public JVV(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    public void A00(MediaResource mediaResource) {
        C41999JtV c41999JtV;
        JXS jxs;
        C37520HsF c37520HsF;
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C37791HxX c37791HxX = c42349K4c.A13;
        if (c37791HxX == null || (c41999JtV = c37791HxX.A03) == null || (jxs = c41999JtV.A0S) == null || (c37520HsF = jxs.A0G) == null) {
            return;
        }
        c37520HsF.A0K.remove(mediaResource);
        c37520HsF.A07();
    }
}
