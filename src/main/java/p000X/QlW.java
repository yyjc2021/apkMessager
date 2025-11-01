package p000X;

import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import com.facebook.bitmaps.Dimension;

/* loaded from: classes10.dex */
public abstract class QlW {
    public static final void A00(Cursor cursor, QlH qlH) {
        A03(new Dimension(cursor.getInt(4), cursor.getInt(5)), qlH, cursor.getInt(13));
    }

    public static final void A01(Cursor cursor, QlH qlH, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            qlH.A03 = cursor.getInt(i);
        }
    }

    public static final void A02(Cursor cursor, QlH qlH, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            qlH.A06 = cursor.getInt(i);
        }
    }

    public static final void A03(Dimension dimension, QlH qlH, int i) {
        qlH.A07 = i;
        int i2 = dimension.A01;
        qlH.A08 = i2;
        int i3 = dimension.A00;
        qlH.A05 = i3;
        qlH.A02 = AbstractC53800QbW.A00(i2, i3, i);
    }

    public static final void A04(Dimension dimension, QlH qlH, String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                int iA07 = AbstractC50867Og2.A07(mediaMetadataRetriever, 24);
                if (dimension == null) {
                    dimension = new Dimension(AbstractC50867Og2.A07(mediaMetadataRetriever, 18), AbstractC50867Og2.A07(mediaMetadataRetriever, 19));
                }
                A03(dimension, qlH, iA07);
            } finally {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
            }
        } catch (RuntimeException e) {
            throw new C55163Rbb(e);
        }
    }
}
