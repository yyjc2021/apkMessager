package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.HVc */
/* loaded from: classes8.dex */
public final class C36485HVc extends Drawable {
    public Context A00;
    public Integer A01;
    public final C4KU A02;
    public final Paint A04 = AbstractC36435HSq.A0U();
    public final C40691qE A03 = (C40691qE) C272118f.A01(16691);

    public C36485HVc(Context context, Integer num) {
        C271918d c271918dA00 = C271918d.A00(16760);
        this.A00 = context;
        this.A01 = num;
        if (!C2CI.A04()) {
            c271918dA00.get();
            if (C18N.A1X(C1CO.A08(), 36322688746409253L)) {
                C2CI.A02(context.getApplicationContext());
            }
        }
        this.A02 = C2CI.A00().A05();
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00f6  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) throws Resources.NotFoundException {
        int i;
        int i2;
        String string;
        Rect bounds = getBounds();
        Context context = this.A00;
        int iA00 = C0CS.A00(context, 48.0f);
        if (bounds.height() < C0CS.A00(context, 48.0f) || bounds.width() < iA00) {
            return;
        }
        Paint paint = this.A04;
        AbstractC36435HSq.A1R(paint);
        AbstractC36439HSu.A13(canvas, paint, bounds, Color.argb(102, 0, 0, 0));
        paint.setColor(Color.argb(255, 255, 255, 255));
        float f = (bounds.left + bounds.right) / 2.0f;
        float f2 = (bounds.top + bounds.bottom) / 2.0f;
        TextView textView = (TextView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0797, (ViewGroup) null, false);
        Resources resources = context.getResources();
        Integer num = this.A01;
        switch (num.intValue()) {
            case 0:
            case 5:
                i = C01892.down_arrow;
                Resources resources2 = context.getResources();
                Drawable drawable = resources2.getDrawable(i);
                drawable.setBounds(0, 0, AbstractC36436HSr.A08(resources2), resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190162));
                textView.setCompoundDrawablePadding(resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
                textView.setCompoundDrawables(null, drawable, null, null);
                break;
            case 1:
                textView.setBackgroundDrawable(resources.getDrawable(C01892.down_arrow));
                break;
            case 2:
            case 4:
            case 6:
                i = C01892.zero_video_play;
                Resources resources22 = context.getResources();
                Drawable drawable2 = resources22.getDrawable(i);
                drawable2.setBounds(0, 0, AbstractC36436HSr.A08(resources22), resources22.getDimensionPixelSize(C01882._name_removed__res_0x7f190162));
                textView.setCompoundDrawablePadding(resources22.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
                textView.setCompoundDrawables(null, drawable2, null, null);
                break;
            case 3:
                i = C01892.external_link;
                Resources resources222 = context.getResources();
                Drawable drawable22 = resources222.getDrawable(i);
                drawable22.setBounds(0, 0, AbstractC36436HSr.A08(resources222), resources222.getDimensionPixelSize(C01882._name_removed__res_0x7f190162));
                textView.setCompoundDrawablePadding(resources222.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
                textView.setCompoundDrawables(null, drawable22, null, null);
                break;
        }
        Resources resources3 = context.getResources();
        boolean zA05 = this.A03.A05("auto_messenger_placeholders_texts");
        int iIntValue = num.intValue();
        if (zA05) {
            if (iIntValue == 0) {
                i2 = 2132018901;
            } else if (iIntValue == 5) {
                i2 = 2132018902;
            } else if (iIntValue == 4) {
                i2 = 2132018899;
            } else if (iIntValue == 2) {
                i2 = 2132018903;
            } else if (iIntValue != 6) {
                if (iIntValue == 3) {
                    i2 = 2132018900;
                }
                string = null;
            } else {
                i2 = 2132032829;
            }
            string = resources3.getString(i2);
        } else {
            if (iIntValue == 0) {
                i2 = 2132032834;
            } else if (iIntValue == 5) {
                i2 = 2132032835;
            } else if (iIntValue == 4) {
                i2 = 2132032832;
            } else if (iIntValue == 2) {
                i2 = 2132032836;
            } else if (iIntValue != 6) {
                if (iIntValue == 3) {
                    i2 = 2132032833;
                }
                string = null;
            }
            string = resources3.getString(i2);
        }
        textView.setText(string);
        AbstractC36436HSr.A19(textView, bounds.width(), Integer.MIN_VALUE, View.MeasureSpec.makeMeasureSpec(bounds.height(), Integer.MIN_VALUE));
        int measuredWidth = textView.getMeasuredWidth();
        int measuredHeight = textView.getMeasuredHeight();
        textView.layout(0, 0, measuredWidth, measuredHeight);
        C2D2 c2d2A03 = this.A02.A03(measuredWidth, measuredHeight);
        textView.draw(AbstractC22360AkL.A0D(c2d2A03));
        Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A03);
        canvas.drawBitmap(bitmapA0D, f - (bitmapA0D.getWidth() / 2.0f), f2 - (bitmapA0D.getHeight() / 2.0f), paint);
        bitmapA0D.recycle();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
