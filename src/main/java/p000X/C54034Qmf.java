package p000X;

import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.local.MediaCursorUtil$getMediaItems$1;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import java.util.Map;

/* renamed from: X.Qmf */
/* loaded from: classes10.dex */
public final class C54034Qmf {
    public final C273418w A00 = C273318u.A00(148455);

    public static final String A00(List list) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s in (%s)", "_id", AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    private final void A01(Cursor cursor, Map map, boolean z, boolean z2) {
        if (cursor != null) {
            try {
                cursor.moveToPosition(-1);
                C0PY c0pyA0E = C0KN.A0E(new MediaCursorUtil$getMediaItems$1(cursor, this, null, z, z2));
                while (c0pyA0E.hasNext()) {
                    MediaItem mediaItem = (MediaItem) c0pyA0E.next();
                    if (Thread.currentThread().isInterrupted()) {
                        break;
                    } else if (mediaItem != null) {
                        map.put(Long.valueOf(mediaItem.A00.mediaStoreId), mediaItem);
                    }
                }
                cursor.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(cursor, th);
                    throw th2;
                }
            }
        }
    }

    public static final void A02(C54034Qmf c54034Qmf, String str, Map map, boolean z) {
        C54074Qnm c54074Qnm = (C54074Qnm) C273418w.A0D(c54034Qmf.A00);
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        C24750yX.A0D(uri);
        c54034Qmf.A01(c54074Qnm.A07(uri, str, null), map, z, false);
    }

    public static final void A03(C54034Qmf c54034Qmf, String str, Map map, boolean z, boolean z2) {
        C54074Qnm c54074Qnm = (C54074Qnm) C273418w.A0D(c54034Qmf.A00);
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        C24750yX.A0D(uri);
        c54034Qmf.A01(c54074Qnm.A08(uri, str, null), map, z, z2);
    }

    public static final boolean A04(Cursor cursor, MediaItem mediaItem) {
        MediaData mediaData;
        int columnIndex = cursor.getColumnIndex("generation_modified");
        if (columnIndex != -1) {
            int i = cursor.getInt(columnIndex);
            if (mediaItem == null || (mediaData = mediaItem.A00) == null || mediaData.generationModified != i) {
                return false;
            }
        }
        return true;
    }

    public final void A05(Cursor cursor, Map map) {
        C54074Qnm c54074Qnm = (C54074Qnm) C273418w.A0D(this.A00);
        String[] strArr = C54074Qnm.A06;
        MediaItem mediaItemA09 = c54074Qnm.A09(cursor, true, true);
        if (mediaItemA09 != null) {
            map.put(Long.valueOf(mediaItemA09.A00.mediaStoreId), mediaItemA09);
        }
    }
}
