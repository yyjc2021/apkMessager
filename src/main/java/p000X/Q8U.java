package p000X;

import android.media.MediaFormat;
import android.os.Build;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes10.dex */
public abstract class Q8U {
    public static MediaFormat A00(Pfp pfp, C52550PpJ c52550PpJ, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(pfp.value, i8, i2);
        C24750yX.A0C(mediaFormatCreateVideoFormat);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        if (i6 > 0) {
            mediaFormatCreateVideoFormat.setInteger(TraceFieldType.Bitrate, i6);
        }
        if (i7 > 0) {
            mediaFormatCreateVideoFormat.setInteger("frame-rate", i7);
        }
        if (i3 > -1) {
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i3);
        }
        if (z) {
            mediaFormatCreateVideoFormat.setInteger("profile", i5);
            mediaFormatCreateVideoFormat.setInteger("level", i4);
        }
        if (c52550PpJ != null) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", c52550PpJ.A02);
            mediaFormatCreateVideoFormat.setInteger("color-standard", c52550PpJ.A01);
            mediaFormatCreateVideoFormat.setInteger("color-range", c52550PpJ.A00);
            if (Build.VERSION.SDK_INT >= 33) {
                mediaFormatCreateVideoFormat.setFeatureEnabled("hdr-editing", true);
            }
        }
        if (i != -1) {
            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", i);
        }
        return mediaFormatCreateVideoFormat;
    }
}
