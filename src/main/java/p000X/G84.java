package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Platform;

/* loaded from: classes7.dex */
public final class G84 {
    public final C117365fR A00 = (C117365fR) C272118f.A01(49526);

    public boolean A00(MediaResource mediaResource) {
        if (mediaResource.A0D == null || mediaResource.A0R != C5VO.A0G) {
            return false;
        }
        return mediaResource.A1A || !Platform.stringIsNullOrEmpty(C117365fR.A00(this.A00, GLD.A01(mediaResource)));
    }
}
