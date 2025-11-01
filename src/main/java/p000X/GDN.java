package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes7.dex */
public final class GDN {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A00 = C273518x.A00(100970);

    public final void A00(FbUserSession fbUserSession, MediaResource mediaResource) {
        C24750yX.A0I(fbUserSession, mediaResource);
        int iA06 = C18P.A06(mediaResource.A10);
        C0M4 c0m4 = this.A00.A00;
        ((MontageQuickPerformanceLogger) c0m4.get()).A02(fbUserSession, 481241037, iA06);
        ((MontageQuickPerformanceLogger) c0m4.get()).A03(mediaResource, 481241037, iA06);
    }

    public final void A01(String str) {
        C273418w.A0C(this.A01).markerEnd(481241037, C18P.A06(str), (short) 3);
    }

    public final void A02(String str) {
        C273418w.A0C(this.A01).markerEnd(481241037, C18P.A06(str), (short) 2);
    }
}
