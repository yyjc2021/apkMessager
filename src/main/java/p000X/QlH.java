package p000X;

import android.net.Uri;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.ipc.media.data.OriginalMediaData;
import com.facebook.ipc.media.data.metaverse.MetaGalleryMetadata;
import com.facebook.spherical.photo.metadata.SphericalPhotoData;
import com.facebook.videocodec.base.SphericalMetadata;

/* loaded from: classes10.dex */
public final class QlH {
    public double A00;
    public double A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public PeB A0E;
    public MimeType A0F;
    public OriginalMediaData A0G;
    public MetaGalleryMetadata A0H;
    public SphericalPhotoData A0I;
    public SphericalMetadata A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;

    public QlH(MediaData mediaData) {
        C24750yX.A0G(mediaData, 1);
        A01(this);
        this.A0O = mediaData.f3526id;
        this.A0E = mediaData.type;
        this.A0T = mediaData._uri;
        this.A0R = mediaData._thumbnailUri;
        this.A0Q = mediaData._remoteThumbnailPath;
        this.A0V = mediaData._videoOverlayImageUri;
        this.A0F = mediaData.mimeType;
        this.A0I = mediaData.sphericalPhotoData;
        this.A0J = mediaData.sphericalVideoMetadata;
        this.A07 = mediaData.orientation;
        this.A08 = mediaData.width;
        this.A05 = mediaData.height;
        this.A02 = mediaData.aspectRatio;
        this.A00 = mediaData.latitude;
        this.A01 = mediaData.longitude;
        this.A0S = mediaData.unifiedStoriesMediaSource;
        this.A0L = mediaData.creationMediaSource;
        this.A0K = mediaData.creationMediaEntryPoint;
        this.A04 = mediaData._hasDepthMap;
        this.A0D = mediaData.videoDurationMs;
        this.A0B = mediaData.mediaSizeBytes;
        this.A0N = mediaData.displayName;
        this.A0A = mediaData.dateTakenMs;
        this.A09 = mediaData.dateAddedSecond;
        this.A0G = mediaData.originalMediaData;
        this.A0C = mediaData.mediaStoreId;
        this.A0U = mediaData.videoDescription;
        this.A0P = mediaData.photoMakerNote;
        this.A06 = mediaData.isFavorite;
        this.A03 = mediaData.generationModified;
        this.A0H = mediaData.metaGalleryMetadata;
        this.A0M = mediaData.deviceSerialNumber;
    }

    public static MediaData A00() {
        QlH qlH = new QlH();
        qlH.A06("");
        qlH.A0E = PeB.A04;
        Uri uri = Uri.EMPTY;
        C24750yX.A0D(uri);
        qlH.A04(uri);
        return new MediaData(qlH);
    }

    public static void A01(QlH qlH) {
        qlH.A0F = MimeType.A02;
        qlH.A02 = Float.NaN;
        qlH.A00 = Double.NaN;
        qlH.A01 = Double.NaN;
        qlH.A04 = -1;
        qlH.A0D = -1L;
        qlH.A0B = -1L;
        qlH.A0N = "";
        qlH.A0C = -1L;
    }

    public final void A02(double d) {
        if ((d >= -90.0d && d <= 90.0d) || Double.isNaN(d)) {
            this.A00 = d;
        } else {
            StringBuilder sbA0n = AnonymousClass001.A0n("Latitude value: ");
            sbA0n.append(d);
            throw AnonymousClass001.A0P(sbA0n.toString());
        }
    }

    public final void A03(double d) {
        if ((d >= -180.0d && d <= 180.0d) || Double.isNaN(d)) {
            this.A01 = d;
        } else {
            StringBuilder sbA0n = AnonymousClass001.A0n("Longitude value: ");
            sbA0n.append(d);
            throw AnonymousClass001.A0P(sbA0n.toString());
        }
    }

    public final void A04(Uri uri) {
        C24750yX.A0G(uri, 0);
        if (!uri.isHierarchical()) {
            throw C18N.A0k();
        }
        this.A0T = uri.toString();
    }

    public final void A05(MimeType mimeType) {
        this.A0F = mimeType;
    }

    public final void A06(String str) {
        C24750yX.A0G(str, 0);
        this.A0O = str;
    }

    public QlH() {
        A01(this);
    }
}
