package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public abstract class NBU {
    public static Bitmap A00;
    public static C37319HnP A01;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0085 A[Catch: IOException -> 0x0090, all -> 0x0098, TRY_LEAVE, TryCatch #1 {IOException -> 0x0090, blocks: (B:14:0x0079, B:16:0x0085), top: B:29:0x0079, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, Bitmap bitmap) {
        Bitmap bitmapA00;
        OutputStream outputStreamOpenOutputStream;
        NLT nlt = NLT.A06;
        Uri uri = nlt.A00;
        Uri uri2 = null;
        if (uri != null && (bitmapA00 = NLT.A00(context, uri)) != null) {
            int iMin = Math.min(bitmapA00.getWidth(), bitmapA00.getHeight());
            int height = 0;
            AbstractC11090Sv.A00(bitmap);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iMin, iMin, false);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapA00.getWidth(), bitmapA00.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawARGB(0, 0, 0, 0);
            canvas.drawBitmap(bitmapA00, 0.0f, 0.0f, (Paint) null);
            bitmapA00.recycle();
            int width = bitmapA00.getWidth();
            int height2 = bitmapA00.getHeight();
            int width2 = bitmapA00.getWidth();
            try {
                try {
                    if (width > height2) {
                        height = (width2 - bitmapA00.getHeight()) / 2;
                    } else {
                        int height3 = width2 < bitmapA00.getHeight() ? (bitmapA00.getHeight() - bitmapA00.getWidth()) / 2 : 0;
                        canvas.drawBitmap(bitmapCreateScaledBitmap, height, height3, (Paint) null);
                        bitmapCreateScaledBitmap.recycle();
                        nlt.A01 = Uri.fromFile(AbstractC44815L6u.A0T(context, null));
                        outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(nlt.A01);
                        if (outputStreamOpenOutputStream != null) {
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                            outputStreamOpenOutputStream.close();
                        }
                        bitmapCreateBitmap.recycle();
                        uri2 = nlt.A01;
                    }
                    outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(nlt.A01);
                    if (outputStreamOpenOutputStream != null) {
                    }
                    bitmapCreateBitmap.recycle();
                    uri2 = nlt.A01;
                } catch (IOException e) {
                    e.printStackTrace();
                    bitmapCreateBitmap.recycle();
                }
            } catch (Throwable th) {
                bitmapCreateBitmap.recycle();
                throw th;
            }
            canvas.drawBitmap(bitmapCreateScaledBitmap, height, height3, (Paint) null);
            bitmapCreateScaledBitmap.recycle();
            nlt.A01 = Uri.fromFile(AbstractC44815L6u.A0T(context, null));
        }
        C37319HnP c37319HnP = A01;
        if (c37319HnP == null || uri2 == null) {
            return;
        }
        c37319HnP.setImageURI(uri2);
        A01.invalidate();
    }

    public static void A01(Context context, String str) {
        String strA00;
        boolean z;
        if ("LOAD_PROPIC_FOR_PREVIEW".equals(str)) {
            AbstractC48586NBb.A01("ON_LOCAL_MEDIA_FETCH_INITIATED");
            strA00 = AbstractC48607NBz.A00(35);
            z = true;
        } else {
            if (!"LOAD_FRAME".equals(str)) {
                return;
            }
            strA00 = AbstractC48607NBz.A00(49);
            if (strA00 == null || strA00.isEmpty()) {
                A00 = null;
                NLT nlt = NLT.A06;
                nlt.A01 = null;
                Uri uri = nlt.A00;
                C37319HnP c37319HnP = A01;
                if (c37319HnP != null && uri != null) {
                    c37319HnP.setImageURI(uri);
                    A01.invalidate();
                }
            }
            z = false;
        }
        if (strA00 == null || strA00.isEmpty()) {
            return;
        }
        NLT.A06.A01(context, C0C4.A04(strA00), new C49354Nme(), str, true, z);
    }
}
