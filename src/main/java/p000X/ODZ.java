package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes9.dex */
public final class ODZ implements Runnable {
    public static final String __redex_internal_original_name = "MediaUploadVideoTranscodeHandler$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ C49334NmJ A01;
    public final /* synthetic */ MediaResource A02;

    public ODZ(Uri uri, C49334NmJ c49334NmJ, MediaResource mediaResource) {
        this.A01 = c49334NmJ;
        this.A02 = mediaResource;
        this.A00 = uri;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((C117295fK) this.A01.A07.get()).A05(this.A00, this.A02);
    }
}
