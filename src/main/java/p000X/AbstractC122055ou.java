package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;

/* renamed from: X.5ou */
/* loaded from: classes4.dex */
public abstract class AbstractC122055ou {
    public static Icon A00(Context context, IconCompat iconCompat) {
        Icon iconCreateWithAdaptiveBitmap;
        switch (iconCompat.A02) {
            case -1:
                return (Icon) iconCompat.A06;
            case 0:
            default:
                throw AnonymousClass001.A0L(AbstractC44809L6o.A00(287));
            case 1:
                iconCreateWithAdaptiveBitmap = Icon.createWithBitmap((Bitmap) iconCompat.A06);
                break;
            case 2:
                String str = iconCompat.A07;
                iconCreateWithAdaptiveBitmap = Icon.createWithResource((str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.A06).split(":", -1)[0] : iconCompat.A07, iconCompat.A00);
                break;
            case 3:
                iconCreateWithAdaptiveBitmap = Icon.createWithData((byte[]) iconCompat.A06, iconCompat.A00, iconCompat.A01);
                break;
            case 4:
                iconCreateWithAdaptiveBitmap = Icon.createWithContentUri((String) iconCompat.A06);
                break;
            case 5:
                iconCreateWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.A06);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithAdaptiveBitmap = AbstractC155887Ta.A00(iconCompat.A05());
                    break;
                } else {
                    if (context == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Context is required to resolve the file uri of the icon: ");
                        throw AnonymousClass001.A0L(AnonymousClass001.A0b(iconCompat.A05(), sbA0k));
                    }
                    InputStream inputStreamA06 = iconCompat.A06(context);
                    if (inputStreamA06 == null) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("Cannot load adaptive icon from uri: ");
                        throw AnonymousClass001.A0P(AnonymousClass001.A0b(iconCompat.A05(), sbA0k2));
                    }
                    iconCreateWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamA06));
                    break;
                }
        }
        ColorStateList colorStateList = iconCompat.A03;
        if (colorStateList != null) {
            iconCreateWithAdaptiveBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.A04;
        if (mode != IconCompat.A0A) {
            iconCreateWithAdaptiveBitmap.setTintMode(mode);
        }
        return iconCreateWithAdaptiveBitmap;
    }

    public static IconCompat A01(Object obj) {
        String string;
        C06D.A02(obj);
        Icon icon = (Icon) obj;
        int type = icon.getType();
        if (type == 2) {
            return IconCompat.A00(null, icon.getResPackage(), icon.getResId());
        }
        int i = 4;
        if (type != 4) {
            i = 6;
            if (type != 6) {
                IconCompat iconCompat = new IconCompat(-1);
                iconCompat.A06 = obj;
                return iconCompat;
            }
            Uri uri = icon.getUri();
            if (uri == null) {
                throw new NullPointerException();
            }
            string = uri.toString();
            if (string == null) {
                throw new NullPointerException();
            }
        } else {
            Uri uri2 = icon.getUri();
            if (uri2 == null) {
                throw new NullPointerException();
            }
            string = uri2.toString();
            if (string == null) {
                throw new NullPointerException();
            }
        }
        IconCompat iconCompat2 = new IconCompat(i);
        iconCompat2.A06 = string;
        return iconCompat2;
    }
}
