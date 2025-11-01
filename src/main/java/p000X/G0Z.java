package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes7.dex */
public final class G0Z {
    public C273418w A00;
    public String A01;

    public static final String A00(MediaResource mediaResource) {
        Uri uri;
        if (mediaResource == null) {
            return null;
        }
        Uri uri2 = mediaResource.A0F;
        if (uri2 != null) {
            return String.valueOf(uri2);
        }
        if (mediaResource.A0R != C5VO.A0G || (uri = mediaResource.A0G) == null) {
            return null;
        }
        return uri.toString();
    }
}
