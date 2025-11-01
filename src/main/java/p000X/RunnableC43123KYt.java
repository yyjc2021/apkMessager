package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* renamed from: X.KYt */
/* loaded from: classes8.dex */
public final class RunnableC43123KYt implements Runnable {
    public static final String __redex_internal_original_name = "VideoSizeGalleryItemSelectionEligibilityDecider$checkItemEligibility$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C71D A02;
    public final /* synthetic */ InterfaceC30137E9x A03;
    public final /* synthetic */ GalleryMediaItem A04;

    public RunnableC43123KYt(Context context, FbUserSession fbUserSession, C71D c71d, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem) {
        this.A04 = galleryMediaItem;
        this.A02 = c71d;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = interfaceC30137E9x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GalleryMediaItem galleryMediaItem = this.A04;
        MediaResource mediaResourceA00 = C7VJ.A00(galleryMediaItem, false);
        C71D c71d = this.A02;
        C131626Ho c131626Ho = (C131626Ho) C273418w.A0D(c71d.A00);
        FbUserSession fbUserSession = this.A01;
        ((JYD) c71d.A03.getValue()).A01(fbUserSession, new KCD(this.A00, fbUserSession, c71d, this.A03, galleryMediaItem), mediaResourceA00, c131626Ho.A02(fbUserSession, c71d.A02));
    }
}
