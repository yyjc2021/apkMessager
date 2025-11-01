package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes7.dex */
public final class GDL {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A00 = C273518x.A00(100970);

    public final void A00() {
        C273418w.A0C(this.A01).markerEnd(481241022, (short) 2);
    }

    public final void A01(FbUserSession fbUserSession, C6HV c6hv, MediaResource mediaResource) {
        C24750yX.A0H(fbUserSession, 0, c6hv);
        C273418w.A0C(this.A01).markerStart(481241022, 0);
        C0M4 c0m4 = this.A00.A00;
        ((MontageQuickPerformanceLogger) c0m4.get()).A03(mediaResource, 481241022, 0);
        C273418w.A0C(((MontageQuickPerformanceLogger) c0m4.get()).A01).markerAnnotate(481241022, 0, "entry_point", c6hv.name());
    }

    public final void A02(String str) {
        C0M4 c0m4 = this.A01.A00;
        C18N.A0W(c0m4).markerPoint(481241022, "error", str);
        C18N.A0W(c0m4).markerEnd(481241022, (short) 3);
    }
}
