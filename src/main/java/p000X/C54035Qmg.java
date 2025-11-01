package p000X;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.bitmaps.Dimension;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.UndeclaredThrowableException;

@Deprecated
/* renamed from: X.Qmg */
/* loaded from: classes10.dex */
public final class C54035Qmg {
    public static final String[] A01 = {"FNumber", "ExposureTime", "ISOSpeedRatings", "GPSAltitude", "GPSAltitudeRef", "FocalLength", "GPSDateStamp", "GPSTimeStamp", "GPSProcessingMethod", "DateTime", "Flash", "Orientation", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "Make", "Model", "WhiteBalance"};
    public boolean A00 = true;

    public static int A00(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 1) {
                return 0;
            }
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt == 8 ? 270 : -1;
            }
            return 90;
        } catch (IOException e) {
            AbstractC19000nL.A04("BitmapUtils", "Failed to read EXIF orientation from file", e);
            return -1;
        }
    }

    public static Bitmap A01(Bitmap bitmap, C52584Ppr c52584Ppr) {
        float width = bitmap.getWidth();
        float f = c52584Ppr.A01;
        int iMax = Math.max(0, (int) (width * f));
        float height = bitmap.getHeight();
        float f2 = c52584Ppr.A03;
        int iMax2 = Math.max(0, (int) (height * f2));
        int iMin = Math.min(bitmap.getWidth() - iMax, (int) (bitmap.getWidth() * (c52584Ppr.A02 - f)));
        int iMin2 = Math.min(bitmap.getHeight() - iMax2, (int) (bitmap.getHeight() * (c52584Ppr.A00 - f2)));
        AbstractC11090Sv.A00(bitmap);
        return Bitmap.createBitmap(bitmap, iMax, iMax2, iMin, iMin2);
    }

    public static C52584Ppr A02(float f) {
        if (f == 1.0f) {
            return null;
        }
        if (f > 1.0f) {
            float f2 = (1.0f - (1.0f / f)) / 2.0f;
            float f3 = 1.0f - f2;
            C52584Ppr c52584Ppr = new C52584Ppr();
            if (f2 < 0.0f || f3 > 1.0f) {
                throw AnonymousClass001.A0L("Crop coordinates must be between 0.0 and 1.0");
            }
            if (f3 <= f2) {
                throw AnonymousClass001.A0L("Invalid crop region - ensure right > left and bottom > top");
            }
            c52584Ppr.A01 = f2;
            c52584Ppr.A03 = 0.0f;
            c52584Ppr.A02 = f3;
            c52584Ppr.A00 = 1.0f;
            return c52584Ppr;
        }
        float f4 = (1.0f - (f / 1.0f)) / 2.0f;
        float f5 = 1.0f - f4;
        C52584Ppr c52584Ppr2 = new C52584Ppr();
        if (f4 < 0.0f || f5 > 1.0f) {
            throw AnonymousClass001.A0L("Crop coordinates must be between 0.0 and 1.0");
        }
        if (f5 <= f4) {
            throw AnonymousClass001.A0L("Invalid crop region - ensure right > left and bottom > top");
        }
        c52584Ppr2.A01 = 0.0f;
        c52584Ppr2.A03 = f4;
        c52584Ppr2.A02 = 1.0f;
        c52584Ppr2.A00 = f5;
        return c52584Ppr2;
    }

    public static Dimension A03(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return new Dimension(options.outWidth, options.outHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap A04(Context context, Uri uri, int i, int i2, boolean z) throws C51646Owt, C51647Owu, IOException, C51644Owr {
        int iA00;
        Bitmap bitmapCreateBitmap;
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        InputStream inputStreamOpenInputStream;
        try {
            if (uri.getScheme().equals("content") && uri.getHost().equals("media") && uri.getPath().startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.getPath())) {
                Cursor cursorA01 = C09J.A01(context.getContentResolver(), uri, null, null, new String[]{"orientation"}, null, 1715716810);
                if (cursorA01 != null) {
                    try {
                        if (cursorA01.getCount() == 1) {
                            cursorA01.moveToFirst();
                            iA00 = cursorA01.getInt(0);
                            cursorA01.close();
                        }
                    } catch (Throwable th) {
                        cursorA01.close();
                        throw th;
                    }
                }
                cursorA01.close();
            } else {
                iA00 = uri.getScheme().equals("file") ? A00(uri.getPath()) : -1;
            }
            if (z || !C18N.A1X(C1CO.A03(), 72343106283972157L)) {
                try {
                    BitmapFactory.Options options3 = new BitmapFactory.Options();
                    options3.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(context.getContentResolver().openInputStream(uri), null, options3);
                    int i3 = options3.outWidth;
                    int i4 = options3.outHeight;
                    int i5 = i4;
                    if (z && (iA00 == 90 || iA00 == 270)) {
                        i5 = i3;
                        i3 = i4;
                    }
                    float fMax = (i3 > i || i5 > i2) ? Math.max(i3 / i, i5 / i2) : 1.0f;
                    OutOfMemoryError e = null;
                    int i6 = 0;
                    for (float f = 1.0f; f < 2.0f; f *= 1.19f) {
                        int i7 = (int) fMax;
                        if (i7 != i6) {
                            try {
                                BitmapFactory.Options options4 = new BitmapFactory.Options();
                                options4.inSampleSize = i7;
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getContentResolver().openInputStream(uri), null, options4);
                                    if (!z || iA00 <= 0) {
                                        return bitmapDecodeStream;
                                    }
                                    try {
                                        Matrix matrixA0T = AbstractC36435HSq.A0T();
                                        matrixA0T.postRotate(iA00);
                                        int width = bitmapDecodeStream.getWidth();
                                        int height = bitmapDecodeStream.getHeight();
                                        AbstractC11090Sv.A00(bitmapDecodeStream);
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width, height, matrixA0T, true);
                                        if (bitmapDecodeStream != bitmapCreateBitmap) {
                                            bitmapDecodeStream.recycle();
                                            return bitmapCreateBitmap;
                                        }
                                    } catch (Throwable th2) {
                                        if (bitmapDecodeStream != null) {
                                            bitmapDecodeStream.recycle();
                                        }
                                        throw th2;
                                    }
                                } finally {
                                }
                            } catch (OutOfMemoryError e2) {
                                e = e2;
                                if (!this.A00) {
                                    throw new C51647Owu("Out of memory", e);
                                }
                            }
                        }
                        i6 = i7;
                        fMax *= 1.19f;
                    }
                    C18960nH.A0E("BitmapUtils", "unable to resize image, even after additional subsampling");
                    throw new C51647Owu("Out of memory", e);
                } catch (OutOfMemoryError e3) {
                    throw new C51647Owu("Out of memory", e3);
                } catch (UndeclaredThrowableException e4) {
                    throw new C51644Owr("Image source error while loading", e4);
                }
            }
            int iMax = Math.max(i, i2);
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                inputStreamOpenInputStream2.close();
                options2 = new BitmapFactory.Options();
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (Throwable th3) {
                C18960nH.A0Q("BitmapUtils", th3, "Exact scaling failde, failling back to subsampled scaling");
                bitmapCreateBitmap = null;
            }
            try {
                bitmapCreateBitmap = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                inputStreamOpenInputStream.close();
                int i8 = options.outWidth;
                int i9 = options.outHeight;
                int iMax2 = Math.max(i8, i9);
                if (iMax2 > iMax) {
                    float f2 = iMax / iMax2;
                    AbstractC11090Sv.A00(bitmapCreateBitmap);
                    bitmapCreateBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (i8 * f2), (int) (i9 * f2), true);
                }
                if (bitmapCreateBitmap == null) {
                }
            } finally {
            }
            return bitmapCreateBitmap;
        } catch (IOException e5) {
            throw new C51646Owt(AbstractC10760Rg.A0Z("I/O error while loading: ", uri.toString()), e5);
        }
    }
}
