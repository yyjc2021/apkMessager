package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LHX extends AsyncTask {
    public Context A00;
    public Bitmap A01;
    public Uri A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0130 A[Catch: IOException -> 0x014b, TryCatch #9 {IOException -> 0x014b, blocks: (B:2:0x0000, B:4:0x0018, B:8:0x0024, B:10:0x002e, B:17:0x0061, B:18:0x0064, B:19:0x0067, B:64:0x00eb, B:32:0x0079, B:35:0x0081, B:34:0x007e, B:37:0x0084, B:38:0x0088, B:40:0x008e, B:42:0x0094, B:43:0x0099, B:44:0x009e, B:61:0x00e3, B:63:0x00e8, B:56:0x00be, B:68:0x00f1, B:70:0x00fb, B:72:0x0109, B:78:0x0117, B:80:0x0130, B:77:0x0113, B:82:0x013c, B:83:0x013e, B:85:0x0142, B:59:0x00c5), top: B:113:0x0000, inners: #4, #6 }] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) throws Throwable {
        boolean z;
        Uri uriFromFile;
        int i;
        int i2;
        OutputStream outputStreamOpenOutputStream;
        BufferedInputStream bufferedInputStream;
        try {
            NLT nlt = NLT.A06;
            Context context = this.A00;
            Uri uri = this.A02;
            boolean z2 = this.A04;
            boolean z3 = this.A05;
            String scheme = uri.getScheme();
            if (!"http".equals(scheme)) {
                z = "https".equals(scheme);
            }
            if (z) {
                Map map = nlt.A02;
                File fileA0T = (File) map.get(uri);
                if (fileA0T == null) {
                    fileA0T = AbstractC44815L6u.A0T(context, uri);
                    BufferedOutputStream bufferedOutputStream = null;
                    try {
                        byte[] bArr = new byte[1024];
                        bufferedInputStream = new BufferedInputStream(new URL(uri.toString()).openStream());
                        try {
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(AbstractC44810L6p.A0b(fileA0T));
                            while (true) {
                                try {
                                    int i3 = bufferedInputStream.read(bArr);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    bufferedOutputStream2.write(bArr, 0, i3);
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (Exception unused) {
                                        }
                                        if (bufferedInputStream != null) {
                                            try {
                                                bufferedInputStream.close();
                                            } catch (Exception unused2) {
                                            }
                                        }
                                    }
                                    throw th;
                                }
                            }
                            bufferedOutputStream2.flush();
                            try {
                                bufferedOutputStream2.close();
                            } catch (Exception unused3) {
                            }
                            try {
                                bufferedInputStream.close();
                            } catch (Exception unused4) {
                            }
                            synchronized (map) {
                                try {
                                    map.put(uri, fileA0T);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedInputStream = null;
                    }
                }
                uriFromFile = Uri.fromFile(fileA0T);
            } else {
                uriFromFile = uri;
            }
            Bitmap bitmapA00 = NLT.A00(context, uriFromFile);
            if (bitmapA00 != null && uri.getPath() != null) {
                String path = uri.getPath();
                int i4 = -1;
                try {
                    int attributeInt = new ExifInterface(path).getAttributeInt(AbstractC36434HSp.A00(2), 1);
                    if (attributeInt == 1) {
                        i4 = 0;
                    } else if (attributeInt == 3) {
                        i4 = 180;
                    } else if (attributeInt == 6) {
                        i4 = 90;
                    } else if (attributeInt == 8) {
                        i4 = 270;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (i4 > 0) {
                    try {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i4);
                        int width = bitmapA00.getWidth();
                        int height = bitmapA00.getHeight();
                        AbstractC11090Sv.A00(bitmapA00);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapA00, 0, 0, width, height, matrix, true);
                        if (bitmapA00 != bitmapCreateBitmap) {
                            bitmapA00.recycle();
                        }
                        bitmapA00 = bitmapCreateBitmap;
                    } catch (Throwable th5) {
                        bitmapA00.recycle();
                        throw th5;
                    }
                }
            }
            if (z2 && bitmapA00 != null && bitmapA00.getWidth() != bitmapA00.getHeight()) {
                int width2 = bitmapA00.getWidth();
                int height2 = bitmapA00.getHeight();
                int iMin = Math.min(width2, height2);
                if (width2 > height2) {
                    i = (width2 - height2) / 2;
                } else if (width2 < height2) {
                    i2 = (height2 - width2) / 2;
                    i = 0;
                    AbstractC11090Sv.A00(bitmapA00);
                    bitmapA00 = Bitmap.createBitmap(bitmapA00, i, i2, iMin, iMin);
                    uriFromFile = Uri.fromFile(AbstractC44815L6u.A0T(context, uriFromFile));
                    outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriFromFile);
                    if (outputStreamOpenOutputStream != null) {
                        bitmapA00.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                        outputStreamOpenOutputStream.close();
                    }
                } else {
                    i = 0;
                }
                i2 = 0;
                AbstractC11090Sv.A00(bitmapA00);
                bitmapA00 = Bitmap.createBitmap(bitmapA00, i, i2, iMin, iMin);
                uriFromFile = Uri.fromFile(AbstractC44815L6u.A0T(context, uriFromFile));
                outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriFromFile);
                if (outputStreamOpenOutputStream != null) {
                }
            }
            if (z3) {
                nlt.A00 = uriFromFile;
            }
            this.A01 = bitmapA00;
            if (bitmapA00 == null) {
                return AnonymousClass001.A0R("Failed to load bitmap");
            }
            return null;
        } catch (IOException e2) {
            return e2;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        OWH owh;
        Throwable thA1I = (Throwable) obj;
        NLT nlt = NLT.A06;
        Context context = this.A00;
        Uri uri = this.A02;
        String str = this.A03;
        Bitmap bitmap = this.A01;
        synchronized (nlt.A05) {
            owh = (OWH) nlt.A03.remove(uri);
        }
        if (owh == null) {
            File file = (File) nlt.A02.remove(uri);
            if (file != null) {
                file.delete();
                return;
            }
            return;
        }
        if (thA1I == null) {
            if (bitmap != null) {
                owh.Brw(context, bitmap, str);
                return;
            }
            thA1I = ECF.A1I(AbstractC50862Ofx.A00(143));
        }
        owh.CCN(str, thA1I);
    }
}
