package p000X;

import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Pair;
import com.facebook.ipc.media.data.MediaData;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.QbW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53800QbW {
    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float A00(int i, int i2, int i3) {
        float f;
        float f2;
        if (i3 != 90) {
            f = i;
            f2 = i2;
            if (i3 == 270) {
                f = i2;
                f2 = i;
            }
        }
        return f / f2;
    }

    @Deprecated(message = "Use getVideoAspectRatioFuture instead")
    public static final float A01(Uri uri, MediaData mediaData) throws Throwable {
        Integer numA0e;
        Integer numA0e2;
        String path;
        float f = mediaData != null ? mediaData.aspectRatio : 0.0f;
        if (!Float.isNaN(f) && f > 0.0f) {
            return f;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Integer numA0e3 = null;
        try {
            try {
                path = uri.getPath();
            } catch (IllegalArgumentException e) {
                e = e;
                numA0e = null;
                numA0e2 = null;
            } catch (Throwable th) {
                th = th;
                numA0e = null;
            }
        } catch (Throwable th2) {
            th = th2;
            numA0e3 = numA0e2;
        }
        if (path == null) {
            throw AnonymousClass001.A0O();
        }
        mediaMetadataRetriever.setDataSource(path);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(19);
        numA0e = strExtractMetadata != null ? AbstractC18180ln.A0e(strExtractMetadata) : null;
        try {
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
            numA0e2 = strExtractMetadata2 != null ? AbstractC18180ln.A0e(strExtractMetadata2) : null;
        } catch (IllegalArgumentException e2) {
            e = e2;
            numA0e2 = null;
        } catch (Throwable th3) {
            th = th3;
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
            if (numA0e3 != null && numA0e != null && numA0e3.intValue() != 0 && numA0e.intValue() != 0) {
                throw th;
            }
            return 1.3333334f;
        }
        try {
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (strExtractMetadata3 != null) {
                numA0e3 = AbstractC18180ln.A0e(strExtractMetadata3);
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            C18960nH.A0H("MediaAspectRatioUtil", "Illegal uri", e);
            mediaMetadataRetriever.release();
            if (numA0e2 != null) {
                return A00(numA0e2.intValue(), numA0e.intValue(), C18P.A03(numA0e3));
            }
            return 1.3333334f;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Exception unused2) {
        }
        if (numA0e2 != null && numA0e != null && numA0e2.intValue() != 0 && numA0e.intValue() != 0) {
            return A00(numA0e2.intValue(), numA0e.intValue(), C18P.A03(numA0e3));
        }
        return 1.3333334f;
    }

    @Deprecated(message = "Use getMediaAspectRatioFuture instead", replaceWith = @ReplaceWith(expression = "getMediaAspectRatioFuture(mediaData)", imports = {"com.facebook.photos.base.media.MediaAspectRatioUtil.getMediaAspectRatio"}))
    public static final float A02(MediaData mediaData) {
        Number number;
        Uri uriA03 = mediaData.A03();
        PeB peB = mediaData.type;
        int iOrdinal = peB.ordinal();
        if (iOrdinal == 1) {
            return A01(uriA03, mediaData);
        }
        if (iOrdinal != 0) {
            throw AnonymousClass002.A05(peB, "MediaAspectRatioUtil.getMediaAspectRatio: unknown media type ", AnonymousClass001.A0k());
        }
        float f = mediaData.aspectRatio;
        if (!Float.isNaN(f) && f > 0.0f) {
            return f;
        }
        Pair pairA02 = C2CG.A02(uriA03);
        if (pairA02 == null) {
            return 0.0f;
        }
        Number number2 = (Number) pairA02.first;
        if (number2 != null && number2.intValue() == 0 && (number = (Number) pairA02.second) != null && number.intValue() == 0) {
            return 1.0f;
        }
        int iA00 = mediaData.orientation;
        if (iA00 == -1) {
            String path = uriA03.getPath();
            if (path == null) {
                throw AnonymousClass001.A0O();
            }
            iA00 = C54035Qmg.A00(path);
        }
        return A00(AbstractC50864Ofz.A0B(pairA02.first), AbstractC50864Ofz.A0B(pairA02.second), iA00);
    }
}
