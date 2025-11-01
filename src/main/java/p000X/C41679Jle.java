package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* renamed from: X.Jle, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41679Jle {
    public static final Random A03 = new Random();
    public Context A00;
    public C273418w A01;
    public NP2 A02;

    public static final File A00(C41679Jle c41679Jle, String str, String str2) {
        File fileAZS = ((C46H) C273418w.A0D(c41679Jle.A01)).AZS(1922394447);
        String strA0M = AbstractC10760Rg.A0M(str, '_');
        File[] fileArrListFiles = fileAZS.listFiles(new C28563Dcr(strA0M, 2));
        if (fileArrListFiles != null) {
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                ((File) c09u.next()).delete();
            }
        }
        return new File(fileAZS, AbstractC10760Rg.A0X(strA0M, A03.nextLong(), str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A01(Context context, Bitmap bitmap) {
        C0TG c0tg;
        Iterator itA10;
        Map.Entry entry;
        C24750yX.A0G(context, 1);
        File fileA00 = A00(this, "bmp2file", ".jpg");
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileA00);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                        fileOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        this.A02.A0L("screenshot_handle_generation_failure", "Exception during compressing image", e);
                        C24750yX.A0F(fileOutputStream);
                        fileOutputStream.close();
                        c0tg = (C0TG) FileProvider.A01(context, AbstractC10760Rg.A0Z(context.getPackageName(), ".quicksilver.fileprovider"), 0);
                        String canonicalPath = fileA00.getCanonicalPath();
                        itA10 = AnonymousClass001.A10(c0tg.A01);
                        entry = null;
                        while (itA10.hasNext()) {
                        }
                        if (entry != null) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        try {
                            C24750yX.A0F(fileOutputStream);
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e2) {
                            this.A02.A0L("screenshot_handle_generation_failure", "Exception during saving image to temporary stream", e2);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            this.A02.A0L("screenshot_handle_generation_failure", "Exception during saving image to temporary stream", e4);
        }
        c0tg = (C0TG) FileProvider.A01(context, AbstractC10760Rg.A0Z(context.getPackageName(), ".quicksilver.fileprovider"), 0);
        try {
            String canonicalPath2 = fileA00.getCanonicalPath();
            itA10 = AnonymousClass001.A10(c0tg.A01);
            entry = null;
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String path = ((File) entryA13.getValue()).getPath();
                if (C0TG.A00(canonicalPath2, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entryA13;
                }
            }
            if (entry != null) {
                throw AbstractC10760Rg.A04("Failed to find configured root that contains ", canonicalPath2);
            }
            String path2 = ((File) entry.getValue()).getPath();
            boolean zEndsWith = path2.endsWith("/");
            int length = path2.length();
            if (!zEndsWith) {
                length++;
            }
            return C24750yX.A03(new Uri.Builder().scheme("content").authority(c0tg.A00).encodedPath(AbstractC10760Rg.A0b(Uri.encode(AnonymousClass001.A0j(entry)), Uri.encode(canonicalPath2.substring(length), "/"), '/')).build());
        } catch (IOException unused) {
            throw AnonymousClass002.A05(fileA00, "Failed to resolve canonical path for ", AnonymousClass001.A0k());
        }
    }
}
