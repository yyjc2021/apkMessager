package p000X;

import android.database.SQLException;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes5.dex */
public final class A4k {
    public static final Sticker A00(Uri uri, String str, boolean z) {
        C143476nB c143476nB = new C143476nB();
        c143476nB.A0D = str;
        c143476nB.A0F = z ? "1107390527603029" : "930215145186465";
        c143476nB.A0A = EnumC143496nE.CUSTOM;
        c143476nB.A07 = uri;
        c143476nB.A08 = uri;
        c143476nB.A03(AbstractC1718680i.A00());
        return c143476nB.A00();
    }

    public static final void A01(FbUserSession fbUserSession, Sticker sticker) throws SQLException {
        String path;
        C24750yX.A0G(fbUserSession, 2);
        Uri uri = sticker.A07;
        if (uri == null || (path = uri.getPath()) == null) {
            return;
        }
        File file = new File(path);
        C139266fc c139266fc = (C139266fc) C1C7.A05(fbUserSession, 66663);
        C142846m9 c142846m9 = (C142846m9) C1C7.A05(fbUserSession, 66705);
        c139266fc.A0B(AbstractC93734aB.A0y(sticker));
        c142846m9.A0D(EnumC142866mB.A05, file, sticker.A0D);
    }

    public final Uri A02(Bitmap bitmap) {
        int i;
        C78303kQ c78303kQA01;
        C24750yX.A0G(bitmap, 0);
        C143116mb c143116mb = (C143116mb) C272118f.A01(66701);
        UUID uuidA00 = AbstractC066106z.A00();
        C24750yX.A0C(uuidA00);
        try {
            String strA03 = C24750yX.A03(uuidA00);
            File file = new File(C143116mb.A01(c143116mb), "custom_stickers");
            file.mkdirs();
            if (!file.exists()) {
                throw new FileNotFoundException(AnonymousClass001.A0Z(file, AbstractC93724aA.A00(1082), AnonymousClass001.A0k()));
            }
            File file2 = new File(file, AbstractC10760Rg.A0Z(strA03, ".webp"));
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i2 = 512;
            if (width > 512 || height > 512) {
                float f = width / height;
                if (f > 1.0f) {
                    i = (int) (512.0f / f);
                } else {
                    i2 = (int) (512.0f * f);
                    i = 512;
                }
                c78303kQA01 = C8AF.A01(i2, i);
            } else {
                c78303kQA01 = null;
            }
            if (c78303kQA01 != null) {
                int i3 = c78303kQA01.A03;
                int i4 = c78303kQA01.A02;
                AbstractC11090Sv.A00(bitmap);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i4, false);
                C24750yX.A0C(bitmapCreateScaledBitmap);
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
                bitmapCreateScaledBitmap.recycle();
            } else {
                bitmap.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
            }
            fileOutputStream.flush();
            return Uri.fromFile(file2);
        } catch (IOException e) {
            C18960nH.A0H(AbstractC93724aA.A00(117), "Error creating sticker uri", e);
            return null;
        }
    }
}
