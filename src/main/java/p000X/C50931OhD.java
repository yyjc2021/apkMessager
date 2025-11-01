package p000X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.io.File;

/* renamed from: X.OhD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50931OhD implements InterfaceC55713RnE {
    public final Context A01 = C18N.A0D();
    public final C273418w A00 = C273518x.A00(131281);

    public static final int A00(MediaMetadataRetriever mediaMetadataRetriever, int i, int i2) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (strExtractMetadata == null || strExtractMetadata.length() == 0) {
            return i2;
        }
        try {
            i2 = Integer.parseInt(strExtractMetadata);
            return i2;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("SystemVideoMetadataExtractor", AbstractC10760Rg.A0V("Failed to parse int metadata for key ", i), e);
            return i2;
        }
    }

    @Override // p000X.InterfaceC55713RnE
    public EFY AT6(Uri uri) {
        C24750yX.A0G(uri, 0);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(this.A01, uri);
            int iA00 = A00(mediaMetadataRetriever, 18, -1);
            int iA002 = A00(mediaMetadataRetriever, 19, -1);
            int iA003 = A00(mediaMetadataRetriever, 20, -1);
            int iA004 = A00(mediaMetadataRetriever, 24, 0);
            long j = 0;
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (strExtractMetadata != null && strExtractMetadata.length() != 0) {
                try {
                    j = Long.parseLong(strExtractMetadata);
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("SystemVideoMetadataExtractor", AbstractC10760Rg.A0V("Failed to parse long metadata for key ", 9), e);
                }
            }
            File fileA03 = ((L9O) C273418w.A0D(this.A00)).A03(uri);
            EFY efy = new EFY(null, null, null, mediaMetadataRetriever.extractMetadata(23), mediaMetadataRetriever.extractMetadata(5), null, null, mediaMetadataRetriever.extractMetadata(4), null, iA00, iA002, iA004, iA003, -1, j, fileA03 != null ? fileA03.length() : -1L);
            try {
                mediaMetadataRetriever.release();
                return efy;
            } catch (Exception e2) {
                AbstractC50863Ofy.A1P(e2, "SystemVideoMetadataExtractor", "Failed to release MediaMetadataRetriever");
                return efy;
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (Exception e3) {
                AbstractC50863Ofy.A1P(e3, "SystemVideoMetadataExtractor", "Failed to release MediaMetadataRetriever");
                throw th;
            }
        }
    }
}
