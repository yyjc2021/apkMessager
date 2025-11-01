package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.JtI */
/* loaded from: classes8.dex */
public abstract class AbstractC41987JtI {
    public static final Bitmap A00(Context context, Uri uri) {
        C24750yX.A0G(context, 0);
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri));
        } catch (FileNotFoundException unused) {
            C18960nH.A0G("BitmapUtil", "Failed to load bitmap from content URI");
            return null;
        }
    }

    public static final Bitmap A01(Bitmap bitmap, int i) {
        float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight()) / i;
        if (fMin <= 1.0f) {
            return bitmap;
        }
        Bitmap bitmapA02 = AbstractC36441HSw.A02(bitmap, fMin);
        C24750yX.A0F(bitmapA02);
        return bitmapA02;
    }

    public static final Object A02(Context context, String str, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C1076553s c1076553sA03 = C1075053c.A03();
        C1075753k c1075753kA05 = c1076553sA03.A05(C18N.A0F(context), C5LL.A02(str, C05A.A0D(C18N.A17("meta_ai_max_width", AbstractC22352AkD.A0k(i)), C18N.A17("meta_ai_max_height", AbstractC22352AkD.A0k(i)))));
        C42811uK c42811uKA0w = AbstractC22360AkL.A0w(interfaceC09350Kg);
        c1076553sA03.A01(null, c1075753kA05, null, CallerContext.A0B("ImagineNetworkService"), j).DDv(new IE7(c42811uKA0w, i), C1E5.A01);
        return c42811uKA0w.A0F();
    }

    public static Object A03(Context context, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        return A02(context, str, interfaceC09350Kg, context.getResources().getDisplayMetrics().heightPixels, j);
    }

    public static final String A04(Context context, Bitmap bitmap, String str) throws IOException {
        C24750yX.A0G(context, 1);
        File fileAZT = AbstractC28831Gk.A00(context).AZT(null, 1990889414);
        if (!fileAZT.exists()) {
            fileAZT.mkdir();
        }
        File file = new File(fileAZT, AbstractC10760Rg.A0k("meta_ai_imagine_", str, ".jpg"));
        if (bitmap.isRecycled()) {
            return null;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        return Uri.fromFile(file).toString();
    }
}
