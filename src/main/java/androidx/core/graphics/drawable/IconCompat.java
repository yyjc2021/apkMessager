package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.ECE;

/* loaded from: classes4.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode A0A = PorterDuff.Mode.SRC_IN;
    public int A00;
    public int A01;
    public int A02;
    public ColorStateList A03;
    public PorterDuff.Mode A04;
    public Parcelable A05;
    public Object A06;
    public String A07;
    public String A08;
    public byte[] A09;

    public IconCompat(int i) {
        this.A09 = null;
        this.A05 = null;
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = null;
        this.A04 = A0A;
        this.A08 = null;
        this.A02 = i;
    }

    public static IconCompat A00(Resources resources, String str, int i) {
        if (str == null) {
            throw new NullPointerException();
        }
        if (i == 0) {
            throw AnonymousClass001.A0L("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.A00 = i;
        if (resources != null) {
            try {
                iconCompat.A06 = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                throw AnonymousClass001.A0L("Icon resource cannot be found");
            }
        } else {
            iconCompat.A06 = str;
        }
        iconCompat.A07 = str;
        return iconCompat;
    }

    public static IconCompat A01(Bitmap bitmap) {
        if (bitmap == null) {
            throw new NullPointerException();
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.A06 = bitmap;
        return iconCompat;
    }

    public static IconCompat A02(Bundle bundle) {
        Object string;
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.A00 = bundle.getInt("int1");
        iconCompat.A01 = bundle.getInt("int2");
        iconCompat.A07 = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.A03 = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.A04 = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i) {
            case -1:
            case 1:
            case 5:
                string = bundle.getParcelable("obj");
                break;
            case 0:
            default:
                Log.w("IconCompat", AbstractC10760Rg.A0V(ECE.A00(399), i));
                return null;
            case 2:
            case 4:
            case 6:
                string = bundle.getString("obj");
                break;
            case 3:
                string = bundle.getByteArray("obj");
                break;
        }
        iconCompat.A06 = string;
        return iconCompat;
    }

    public int A03() {
        int i = this.A02;
        if (i == -1) {
            return ((Icon) this.A06).getResId();
        }
        if (i == 2) {
            return this.A00;
        }
        throw C18P.A0d(this, "called getResId() on ", AnonymousClass001.A0k());
    }

    public Bitmap A04() {
        Object obj;
        int i = this.A02;
        if (i == -1) {
            obj = this.A06;
            if (!(obj instanceof Bitmap)) {
                return null;
            }
        } else {
            if (i != 1) {
                if (i != 5) {
                    throw C18P.A0d(this, "called getBitmap() on ", AnonymousClass001.A0k());
                }
                Bitmap bitmap = (Bitmap) this.A06;
                int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(3);
                float f = iMin;
                float f2 = f * 0.5f;
                float f3 = 0.9166667f * f2;
                float f4 = f * 0.010416667f;
                paint.setColor(0);
                paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
                canvas.drawCircle(f2, f2, f3, paint);
                paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
                canvas.drawCircle(f2, f2, f3, paint);
                paint.clearShadowLayer();
                paint.setColor(-16777216);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = new Matrix();
                matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(bitmapShader);
                canvas.drawCircle(f2, f2, f3, paint);
                canvas.setBitmap(null);
                return bitmapCreateBitmap;
            }
            obj = this.A06;
        }
        return (Bitmap) obj;
    }

    public Uri A05() {
        int i = this.A02;
        if (i == -1) {
            return ((Icon) this.A06).getUri();
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.A06);
        }
        throw C18P.A0d(this, "called getUri() on ", AnonymousClass001.A0k());
    }

    public InputStream A06(Context context) {
        StringBuilder sbA0k;
        String str;
        Uri uriA05 = A05();
        String scheme = uriA05.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriA05);
            } catch (Exception e) {
                e = e;
                sbA0k = AnonymousClass001.A0k();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(AnonymousClass001.A0G((String) this.A06));
            } catch (FileNotFoundException e2) {
                e = e2;
                sbA0k = AnonymousClass001.A0k();
                str = "Unable to load image from path: ";
            }
        }
        Log.w("IconCompat", AnonymousClass001.A0Z(uriA05, str, sbA0k), e);
        return null;
    }

    public String toString() {
        String str;
        int height;
        int i = this.A02;
        if (i == -1) {
            return String.valueOf(this.A06);
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("Icon(typ=");
        switch (i) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
        }
        sbA0o.append(str);
        switch (i) {
            case 1:
            case 5:
                sbA0o.append(" size=");
                sbA0o.append(((Bitmap) this.A06).getWidth());
                sbA0o.append("x");
                height = ((Bitmap) this.A06).getHeight();
                sbA0o.append(height);
                break;
            case 2:
                sbA0o.append(" pkg=");
                sbA0o.append(this.A07);
                sbA0o.append(" id=");
                sbA0o.append(String.format("0x%08x", AnonymousClass001.A1Z(A03())));
                break;
            case 3:
                sbA0o.append(" len=");
                sbA0o.append(this.A00);
                height = this.A01;
                if (height != 0) {
                    sbA0o.append(" off=");
                    sbA0o.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sbA0o.append(" uri=");
                sbA0o.append(this.A06);
                break;
        }
        ColorStateList colorStateList = this.A03;
        if (colorStateList != null) {
            sbA0o.append(" tint=");
            sbA0o.append(colorStateList);
        }
        PorterDuff.Mode mode = this.A04;
        if (mode != A0A) {
            sbA0o.append(" mode=");
            sbA0o.append(mode);
        }
        return AnonymousClass001.A0e(")", sbA0o);
    }

    public IconCompat() {
        this.A02 = -1;
        this.A09 = null;
        this.A05 = null;
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = null;
        this.A04 = A0A;
        this.A08 = null;
    }
}
