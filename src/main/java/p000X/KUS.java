package p000X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.messaging.camerautil.CropImage;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public final class KUS implements Runnable {
    public static final String __redex_internal_original_name = "CropImage$4";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ CropImage A01;

    public KUS(Bitmap bitmap, CropImage cropImage) {
        this.A01 = cropImage;
        this.A00 = bitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x017a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x017b, code lost:
    
        r14 = "/";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0180, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0181, code lost:
    
        p000X.C18960nH.A05(com.facebook.messaging.camerautil.CropImage.class, "store image fail, continue anyway", r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        StringBuilder sbA0k;
        FileOutputStream fileOutputStream;
        int i;
        int attributeInt;
        CropImage cropImage = this.A01;
        Bitmap bitmap = this.A00;
        Uri uri = cropImage.A07;
        int i2 = 0;
        if (uri != null) {
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = cropImage.A04.openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(cropImage.A05, 75, outputStreamOpenOutputStream);
                    }
                } catch (Throwable th) {
                    C42002Jta.A04(outputStreamOpenOutputStream);
                    throw th;
                }
            } catch (IOException e) {
                C18960nH.A08(CropImage.class, "Cannot open file: %s", e, cropImage.A07);
            }
            C42002Jta.A04(outputStreamOpenOutputStream);
            cropImage.setResult(-1, new Intent(cropImage.A07.toString()).putExtras(C18N.A0G()));
        } else {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("rect", cropImage.A09.A02().toString());
            File fileA0G = AnonymousClass001.A0G(cropImage.A0A.AiZ());
            File fileA0G2 = AnonymousClass001.A0G(fileA0G.getParent());
            String name = fileA0G.getName();
            String strSubstring = name.substring(0, name.lastIndexOf("."));
            do {
                i2++;
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(fileA0G2.toString());
                sbA0k.append("/");
                sbA0k.append(strSubstring);
                sbA0k.append("-");
                sbA0k.append(i2);
            } while (AnonymousClass001.A0G(AnonymousClass001.A0e(".jpg", sbA0k)).exists());
            int[] iArr = new int[1];
            cropImage.A2g();
            ContentResolver contentResolver = cropImage.A04;
            String strBJz = cropImage.A0A.BJz();
            long jAij = cropImage.A0A.Aij();
            String string = fileA0G2.toString();
            String strA0G = AbstractC10760Rg.A0G(i2, strSubstring, "-", ".jpg");
            Uri uriInsert = null;
            Uri uri2 = C41553JjV.A00;
            String strA0k = AbstractC10760Rg.A0k(string, "/", strA0G);
            C00V c00v = 0;
            try {
                File fileA0G3 = AnonymousClass001.A0G(string);
                if (!fileA0G3.exists()) {
                    fileA0G3.mkdirs();
                }
                fileOutputStream = new FileOutputStream(new File(string, strA0G));
            } catch (FileNotFoundException e2) {
                e = e2;
                fileOutputStream = null;
            } catch (IOException e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                C42002Jta.A04(c00v);
                throw th;
            }
            try {
                if (bitmap != null) {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 75, fileOutputStream);
                    iArr[0] = 0;
                } else {
                    fileOutputStream.write((byte[]) null);
                    try {
                        attributeInt = new ExifInterface(strA0k).getAttributeInt("Orientation", -1);
                    } catch (IOException e4) {
                        C18960nH.A05(C41553JjV.class, "cannot read exif", e4);
                    }
                    if (attributeInt == -1) {
                        i = 0;
                        iArr[0] = i;
                    } else {
                        if (attributeInt == 3) {
                            i = 180;
                        } else if (attributeInt != 6) {
                            i = 270;
                            if (attributeInt != 8) {
                            }
                        } else {
                            i = 90;
                        }
                        iArr[0] = i;
                    }
                }
                C42002Jta.A04(fileOutputStream);
                ContentValues contentValues = new ContentValues(7);
                contentValues.put("title", strBJz);
                contentValues.put("_display_name", strA0G);
                contentValues.put("datetaken", Long.valueOf(jAij));
                contentValues.put("mime_type", "image/jpeg");
                contentValues.put("orientation", Integer.valueOf(iArr[0]));
                contentValues.put("_data", strA0k);
                uriInsert = contentResolver.insert(C41553JjV.A00, contentValues);
            } catch (FileNotFoundException e5) {
                e = e5;
                C18960nH.A06(C41553JjV.class, "", e);
                C42002Jta.A04(fileOutputStream);
                Intent intent = new Intent();
                Preconditions.checkNotNull(uriInsert);
                cropImage.setResult(-1, intent.setAction(uriInsert.toString()).putExtras(bundleA0G));
                cropImage.A0H.post(new KUT(bitmap, cropImage));
                cropImage.finish();
            } catch (IOException e6) {
                e = e6;
                C18960nH.A06(C41553JjV.class, "", e);
                C42002Jta.A04(fileOutputStream);
                Intent intent2 = new Intent();
                Preconditions.checkNotNull(uriInsert);
                cropImage.setResult(-1, intent2.setAction(uriInsert.toString()).putExtras(bundleA0G));
                cropImage.A0H.post(new KUT(bitmap, cropImage));
                cropImage.finish();
            }
            Intent intent22 = new Intent();
            Preconditions.checkNotNull(uriInsert);
            cropImage.setResult(-1, intent22.setAction(uriInsert.toString()).putExtras(bundleA0G));
        }
        cropImage.A0H.post(new KUT(bitmap, cropImage));
        cropImage.finish();
    }
}
