package p000X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.media.FaceDetector;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Size;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Jab */
/* loaded from: classes8.dex */
public final class C41004Jab {
    public static final boolean A00(ContentResolver contentResolver, Uri uri) throws IOException {
        Bitmap.Config config;
        Bitmap bitmapCopy;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Bitmap bitmapLoadThumbnail = contentResolver.loadThumbnail(uri, new Size(480, 480), null);
                config = Bitmap.Config.RGB_565;
                bitmapCopy = bitmapLoadThumbnail.copy(config, false);
            } else {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment == null) {
                    return false;
                }
                Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, Long.parseLong(lastPathSegment), 1, null);
                config = Bitmap.Config.RGB_565;
                bitmapCopy = thumbnail.copy(config, false);
            }
            if (bitmapCopy == null) {
                return false;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), config);
            C24750yX.A0C(bitmapCreateBitmap);
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            Paint paintA0U = AbstractC36435HSq.A0U();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paintA0U.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            canvasA0S.drawBitmap(bitmapCopy, 0.0f, 0.0f, paintA0U);
            int width = bitmapCreateBitmap.getWidth();
            int height = bitmapCreateBitmap.getHeight();
            long jRound = Math.round(width / 100.0d) * 100;
            int iRound = (int) (Math.round(height / 100.0d) * 100);
            AbstractC11090Sv.A00(bitmapCreateBitmap);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) jRound, iRound, true);
            C24750yX.A0C(bitmapCreateScaledBitmap);
            FaceDetector.Face[] faceArr = new FaceDetector.Face[5];
            new FaceDetector(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), 5).findFaces(bitmapCreateScaledBitmap, faceArr);
            List listA0D = AbstractC061004r.A0D(faceArr);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA0D) {
                if (((FaceDetector.Face) obj) != null && r0.confidence() >= 0.5d) {
                    arrayListA0t.add(obj);
                }
            }
            return arrayListA0t.size() == 1;
        } catch (Exception e) {
            C18960nH.A0H("MediaRepository", "Error loading optimized thumbnail", e);
            return false;
        }
    }
}
