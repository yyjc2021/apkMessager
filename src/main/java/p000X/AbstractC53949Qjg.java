package p000X;

import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.Qjg */
/* loaded from: classes10.dex */
public abstract class AbstractC53949Qjg {
    public static final int A00(MediaMetadataRetriever mediaMetadataRetriever, int i, int i2) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (strExtractMetadata == null || strExtractMetadata.length() == 0) {
            return i2;
        }
        try {
            i2 = Integer.parseInt(strExtractMetadata);
            return i2;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Failed to parse integer metadata", e);
            return i2;
        }
    }

    public static final long A01(MediaMetadataRetriever mediaMetadataRetriever, int i, long j) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (strExtractMetadata == null || strExtractMetadata.length() == 0) {
            return j;
        }
        try {
            j = Long.parseLong(strExtractMetadata);
            return j;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Failed to parse long metadata", e);
            return j;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0109, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x010a, code lost:
    
        if (java.lang.Long.valueOf(r4) != null) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e8 A[EDGE_INSN: B:136:0x00e8->B:101:0x00e8 BREAK  A[LOOP:0: B:88:0x008b->B:106:0x00f7], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C53733QZw A02(MediaMetadataRetriever mediaMetadataRetriever, Uri uri, long j) throws NumberFormatException, IOException {
        int iA00;
        Set setSingleton;
        RandomAccessFile randomAccessFile;
        long jMin;
        int iA002 = A00(mediaMetadataRetriever, 18, -1);
        int iA003 = A00(mediaMetadataRetriever, 19, -1);
        int iA004 = A00(mediaMetadataRetriever, 24, 0);
        int i = 3;
        if (Build.VERSION.SDK_INT >= 30) {
            int iA005 = A00(mediaMetadataRetriever, 36, 3);
            if (iA005 == 6) {
                i = 6;
            } else if (iA005 == 7) {
                i = 7;
            }
            iA00 = A00(mediaMetadataRetriever, 35, 1);
        } else {
            iA00 = 1;
        }
        long jA01 = A01(mediaMetadataRetriever, 9, 0L);
        long jA012 = A01(mediaMetadataRetriever, 20, -1L);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(23);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(5);
        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(16);
        String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(4);
        try {
            String strValueOf = String.valueOf(uri.getPath());
            C24750yX.A0G(strValueOf, 0);
            try {
                randomAccessFile = new RandomAccessFile(strValueOf, "r");
            } catch (Exception e) {
                AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Exception in isFragmentedMp4 - returning false", e);
            }
        } catch (Exception e2) {
            AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Exception in extractContainerFeatures", e2);
            setSingleton = C18170lm.A00;
        }
        try {
            Set setA07 = AbstractC23750vr.A07("moof", "mvex");
            try {
                randomAccessFile.seek(0L);
                jMin = Math.min(OdexSchemeArtXdex.STATE_PGO_NEEDED, randomAccessFile.length());
            } catch (Exception e3) {
                AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Exception in findBox", e3);
            }
            while (true) {
                if (randomAccessFile.getFilePointer() >= jMin) {
                    break;
                }
                long filePointer = randomAccessFile.getFilePointer();
                byte[] bArr = new byte[4];
                if (randomAccessFile.read(bArr) != 4) {
                    break;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                long j2 = byteBufferWrap.order(byteOrder).getInt() & KeyPairVersion.UINT32MAX;
                byte[] bArr2 = new byte[4];
                if (randomAccessFile.read(bArr2) != 4) {
                    break;
                }
                Charset charset = StandardCharsets.US_ASCII;
                C24750yX.A0D(charset);
                String str = new String(bArr2, charset);
                if (j2 == 1) {
                    byte[] bArr3 = new byte[8];
                    if (randomAccessFile.read(bArr3) != 8) {
                        break;
                    }
                    j2 = ByteBuffer.wrap(bArr3).order(byteOrder).getLong();
                    if (!setA07.contains(str)) {
                        break;
                    }
                    if (j2 == 0 || j2 < 8) {
                        break;
                    }
                    randomAccessFile.seek(filePointer + j2);
                } else if (!setA07.contains(str)) {
                }
                return new C53733QZw(null, null, null, null, strExtractMetadata, strExtractMetadata2, null, null, strExtractMetadata4, null, "VIDEO", null, setSingleton, iA002, iA003, iA004, i, iA00, -1, jA01, jA012, j, AnonymousClass001.A1S(strExtractMetadata3));
            }
            boolean z = false;
            randomAccessFile.close();
            if (z) {
                setSingleton = Collections.singleton(EnumC52152Pdc.A02);
                C24750yX.A0C(setSingleton);
            } else {
                setSingleton = C18170lm.A00;
            }
            return new C53733QZw(null, null, null, null, strExtractMetadata, strExtractMetadata2, null, null, strExtractMetadata4, null, "VIDEO", null, setSingleton, iA002, iA003, iA004, i, iA00, -1, jA01, jA012, j, AnonymousClass001.A1S(strExtractMetadata3));
        } finally {
        }
    }

    public static final void A03(MediaMetadataRetriever mediaMetadataRetriever) {
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            AbstractC19000nL.A04("SystemVideoMetadataExtractor", "Failed to release media metadata retriever", th);
        }
    }
}
