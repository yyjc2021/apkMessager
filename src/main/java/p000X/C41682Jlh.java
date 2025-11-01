package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jlh */
/* loaded from: classes8.dex */
public final class C41682Jlh {
    public int A00;
    public final Paint A01;
    public final C273418w A02 = C273518x.A00(32821);
    public final Paint A03 = AbstractC36435HSq.A0U();

    @NeverInline
    public C41682Jlh() {
        Paint paintA0T = AbstractC36437HSs.A0T();
        this.A01 = paintA0T;
        this.A00 = paintA0T.getColor();
    }

    private final Bitmap A00(Context context, Bitmap bitmap) {
        float fA05 = AbstractC36438HSt.A05(context);
        int i = (int) (108.0f * fA05);
        C0M4 c0m4 = this.A02.A00;
        C2D2 c2d2A03 = ((C4KU) c0m4.get()).A03(i, i);
        int i2 = (int) (72.0f * fA05);
        if ((i - i2) % 2 != 0) {
            i2++;
        }
        C2D2 c2d2A06 = ((C4KU) c0m4.get()).A06(bitmap, i2, i2, true);
        try {
            int i3 = (i - i2) / 2;
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A03);
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapA0C);
            int iAp4 = ((MigColorScheme) AbstractC93754aD.A0l(66203)).Ap4();
            if (iAp4 != this.A00) {
                this.A00 = iAp4;
                this.A01.setColor(iAp4);
            }
            canvasA0S.drawRect(canvasA0S.getClipBounds(), this.A01);
            float f = i3;
            canvasA0S.drawBitmap(AbstractC22357AkI.A0C(c2d2A06), f, f, this.A03);
            Bitmap.Config config = bitmapA0C.getConfig();
            C24750yX.A0F(config);
            Bitmap bitmapCopy = bitmapA0C.copy(config, bitmapA0C.isMutable());
            C24750yX.A0F(bitmapCopy);
            c2d2A03.close();
            c2d2A06.close();
            return bitmapCopy;
        } catch (Throwable th) {
            C2D2.A04(c2d2A03);
            C2D2.A04(c2d2A06);
            throw th;
        }
    }

    public final IconCompat A01(Context context, Bitmap bitmap) {
        IconCompat iconCompatA00;
        if (bitmap != null) {
            Bitmap bitmapA00 = A00(context, bitmap);
            if (bitmapA00 == null) {
                throw new NullPointerException();
            }
            IconCompat iconCompat = new IconCompat(5);
            iconCompat.A06 = bitmapA00;
            return iconCompat;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), C01892.default_bubble_shortcut_avatar);
        if (bitmapDecodeResource != null) {
            Bitmap bitmapA002 = A00(context, bitmapDecodeResource);
            if (bitmapA002 == null) {
                throw new NullPointerException();
            }
            iconCompatA00 = new IconCompat(5);
            iconCompatA00.A06 = bitmapA002;
        } else {
            iconCompatA00 = IconCompat.A00(context.getResources(), context.getPackageName(), C01892.default_bubble_shortcut_avatar);
        }
        C24750yX.A0F(iconCompatA00);
        return iconCompatA00;
    }
}
