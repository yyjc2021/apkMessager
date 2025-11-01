package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Size;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.orca.R$color.C01872;
import java.io.IOException;

/* renamed from: X.Hu9 */
/* loaded from: classes8.dex */
public final class C37634Hu9 extends AbstractC37595HtU {
    public FrameLayout A00;
    public FrameLayout A01;
    public AppCompatImageView A02;
    public InterfaceC44596KzG A03;

    @Override // p000X.AbstractC37595HtU
    public /* bridge */ /* synthetic */ void A0A(J0E j0e) throws IOException {
        Bitmap bitmap;
        C37635HuA c37635HuA = (C37635HuA) j0e;
        C24750yX.A0G(c37635HuA, 0);
        Bitmap thumbnail = null;
        if (Build.VERSION.SDK_INT >= 29) {
            thumbnail = this.A02.getContext().getContentResolver().loadThumbnail(c37635HuA.A00, new Size(320, 240), null);
        } else {
            String lastPathSegment = c37635HuA.A00.getLastPathSegment();
            if (lastPathSegment != null) {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(this.A02.getContext().getContentResolver(), Long.parseLong(lastPathSegment), 1, null);
            }
        }
        AppCompatImageView appCompatImageView = this.A02;
        appCompatImageView.setImageBitmap(thumbnail);
        int iA04 = AbstractC36437HSs.A04(c37635HuA.A04 ? 1 : 0);
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(iA04, iA04, iA04, iA04);
        if (c37635HuA.A02) {
            Drawable drawable = appCompatImageView.getDrawable();
            if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                Context contextA0B = AbstractC93734aB.A0B(appCompatImageView);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
                Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
                Paint paintA0U = AbstractC36435HSq.A0U();
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(0.0f);
                paintA0U.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                canvasA0S.drawBitmap(bitmap, 0.0f, 0.0f, paintA0U);
                AbstractC36436HSr.A0w(contextA0B, paintA0U, C01872._name_removed__res_0x7f180102);
                canvasA0S.drawRect(0.0f, 0.0f, width, height, paintA0U);
                appCompatImageView.setImageBitmap(bitmapCreateBitmap);
            }
        }
        this.A01.setVisibility(AbstractC165627oS.A01(c37635HuA.A04 ? 1 : 0));
        this.A00.setVisibility(c37635HuA.A03 ? 0 : 8);
        K0A.A02(appCompatImageView, this, c37635HuA, 2);
    }
}
