package p000X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import com.facebook.messaging.camerautil.CropImage;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jta */
/* loaded from: classes8.dex */
public final class C42002Jta {
    /* JADX WARN: Removed duplicated region for block: B:70:0x0019 A[Catch: OutOfMemoryError -> 0x00a3, all -> 0x00ac, TryCatch #4 {OutOfMemoryError -> 0x00a3, blocks: (B:66:0x0003, B:70:0x0019, B:71:0x0027, B:75:0x0033, B:76:0x0034, B:78:0x003b, B:80:0x0040, B:82:0x0044, B:94:0x0078, B:96:0x0080, B:97:0x008b, B:101:0x0097, B:102:0x0098, B:105:0x009f, B:95:0x007b, B:85:0x0059, B:108:0x00a2, B:68:0x000b), top: B:118:0x0003, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap A00(ContentResolver contentResolver, Uri uri, ParcelFileDescriptor parcelFileDescriptor, int i, int i2) {
        C40872JVy c40872JVy;
        int i3;
        int i4;
        int iMin;
        int i5;
        C40872JVy c40872JVy2;
        Bitmap bitmapA00 = null;
        try {
            if (parcelFileDescriptor == null) {
                try {
                    try {
                        parcelFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                    } catch (OutOfMemoryError e) {
                        C18960nH.A05(C42002Jta.class, "Got oom exception ", e);
                    }
                } catch (IOException e2) {
                    AbstractC19000nL.A01(C42002Jta.class, "Failed to open file descriptor for URI", e2);
                    parcelFileDescriptor = null;
                }
                if (parcelFileDescriptor != null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                    options.inJustDecodeBounds = true;
                    synchronized (C40872JVy.class) {
                        c40872JVy = C40872JVy.A01;
                        if (c40872JVy == null) {
                            c40872JVy = new C40872JVy();
                            C40872JVy.A01 = c40872JVy;
                        }
                    }
                    c40872JVy.A00(options, fileDescriptor);
                    if (!options.mCancel && (i3 = options.outWidth) != -1 && (i4 = options.outHeight) != -1) {
                        double d = i3;
                        double d2 = i4;
                        int iA07 = AbstractC36435HSq.A07(Math.sqrt((d * d2) / i2));
                        if (i == -1) {
                            iMin = 128;
                        } else {
                            double d3 = i;
                            iMin = (int) Math.min(Math.floor(d / d3), Math.floor(d2 / d3));
                        }
                        if (iMin < iA07 || i == -1) {
                            iMin = iA07;
                        }
                        if (iMin <= 8) {
                            i5 = 1;
                            while (i5 < iMin) {
                                i5 <<= 1;
                            }
                        } else {
                            i5 = ((iMin + 7) / 8) * 8;
                        }
                        options.inSampleSize = i5;
                        options.inJustDecodeBounds = false;
                        options.inDither = false;
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        synchronized (C40872JVy.class) {
                            c40872JVy2 = C40872JVy.A01;
                            if (c40872JVy2 == null) {
                                c40872JVy2 = new C40872JVy();
                                C40872JVy.A01 = c40872JVy2;
                            }
                        }
                        bitmapA00 = c40872JVy2.A00(options, fileDescriptor);
                    }
                }
            } else if (parcelFileDescriptor != null) {
            }
            return bitmapA00;
        } finally {
            A03(parcelFileDescriptor);
        }
    }

    public static Bitmap A01(Bitmap bitmap, int i) {
        if (i != 0) {
            Matrix matrixA0T = AbstractC36435HSq.A0T();
            matrixA0T.setRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                AbstractC11090Sv.A00(bitmap);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrixA0T, true);
                if (bitmap != bitmapCreateBitmap) {
                    bitmap.recycle();
                    return bitmapCreateBitmap;
                }
            } catch (OutOfMemoryError e) {
                AbstractC19000nL.A01(C42002Jta.class, "Out of memory when rotating bitmap", e);
                return bitmap;
            }
        }
        return bitmap;
    }

    public static void A02(Handler handler, CropImage cropImage, Runnable runnable, String str) {
        DialogC37896Hzm dialogC37896HzmA01 = DialogC37896Hzm.A01(cropImage, null, str, true, false);
        RunnableC43113KYj runnableC43113KYj = new RunnableC43113KYj();
        runnableC43113KYj.A03 = new KRM(runnableC43113KYj);
        runnableC43113KYj.A02 = cropImage;
        runnableC43113KYj.A01 = dialogC37896HzmA01;
        runnableC43113KYj.A04 = runnable;
        ArrayList arrayList = cropImage.A0I;
        if (!arrayList.contains(runnableC43113KYj)) {
            arrayList.add(runnableC43113KYj);
        }
        runnableC43113KYj.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new Thread(runnableC43113KYj).start();
    }

    public static void A03(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (Throwable th) {
                AbstractC19000nL.A01(C42002Jta.class, "Error closing ParcelFileDescriptor", th);
            }
        }
    }

    public static void A04(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                AbstractC19000nL.A01(C42002Jta.class, "Error closing Closeable", th);
            }
        }
    }
}
