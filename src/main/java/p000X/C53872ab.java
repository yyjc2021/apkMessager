package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Patterns;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import java.util.List;

@Deprecated
/* renamed from: X.2ab */
/* loaded from: classes2.dex */
public final class C53872ab extends Drawable implements Drawable.Callback {
    public int A00;
    public Path A01;
    public EnumC53562a6 A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final Paint A07;
    public final RectF A08;
    public final Rect A09;

    public C53872ab(Context context, AttributeSet attributeSet, int i) {
        this();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2Y, i, 0);
        this.A02 = EnumC53562a6.values()[typedArrayObtainStyledAttributes.getInt(2, 0)];
        int color = typedArrayObtainStyledAttributes.getColor(1, context.getColor(C01872._name_removed__res_0x7f1800e6));
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, C0CS.A05(context.getResources(), C01882._name_removed__res_0x7f1900c6));
        typedArrayObtainStyledAttributes.recycle();
        this.A07.setColor(color);
        this.A07.setTextSize(dimensionPixelSize);
        A00(this);
    }

    public static void A00(C53872ab c53872ab) {
        String str = c53872ab.A03;
        if (Platform.stringIsNullOrEmpty(str)) {
            c53872ab.A09.setEmpty();
        } else {
            c53872ab.A07.getTextBounds(str, 0, str.length(), c53872ab.A09);
        }
    }

    public void A01() {
        this.A04 = null;
        this.A05 = false;
        if (null != this.A03) {
            this.A03 = null;
            A00(this);
            invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0097 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(String str) {
        String strTrim;
        StringBuilder sbA0l;
        int iCharCount;
        int iCodePointAt;
        int iCodePointAt2;
        if (!Objects.equal(this.A04, str)) {
            this.A04 = str;
            EnumC53562a6 enumC53562a6 = this.A02;
            EnumC53562a6 enumC53562a62 = EnumC53562a6.TWO_LETTER;
            String str2 = C2NL.A01;
            boolean zA0A = AbstractC29281Ij.A0A(str);
            String string = null;
            if (enumC53562a6 == enumC53562a62) {
                if (!zA0A) {
                    String strTrim2 = str.trim();
                    if (!AbstractC29281Ij.A0A(strTrim2) && !C18O.A1V(strTrim2, Patterns.PHONE)) {
                        List listA07 = AbstractC29281Ij.A07(strTrim2, ' ');
                        int size = listA07.size();
                        sbA0l = AnonymousClass001.A0l(2);
                        String strA0w = C18N.A0w(listA07, 0);
                        int iCharCount2 = 0;
                        while (true) {
                            if (iCharCount2 >= strA0w.length()) {
                                iCodePointAt2 = strA0w.codePointAt(0);
                                break;
                            }
                            iCodePointAt2 = strA0w.codePointAt(iCharCount2);
                            if (Character.isLetterOrDigit(iCodePointAt2)) {
                                break;
                            }
                            iCharCount2 += Character.charCount(iCodePointAt2);
                        }
                        sbA0l.appendCodePoint(iCodePointAt2);
                        if (size > 1) {
                            strTrim = C18N.A0w(listA07, size - 1);
                            iCharCount = 0;
                            while (true) {
                                if (iCharCount < strTrim.length()) {
                                    iCodePointAt = strTrim.codePointAt(0);
                                    break;
                                }
                                iCodePointAt = strTrim.codePointAt(iCharCount);
                                if (Character.isLetterOrDigit(iCodePointAt)) {
                                    break;
                                }
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                            sbA0l.appendCodePoint(iCodePointAt);
                        }
                        string = sbA0l.toString();
                    }
                }
            } else if (!zA0A) {
                strTrim = str.trim();
                if (!AbstractC29281Ij.A0A(strTrim) && !C18O.A1V(strTrim, Patterns.PHONE)) {
                    sbA0l = AnonymousClass001.A0l(1);
                    iCharCount = 0;
                    while (true) {
                        if (iCharCount < strTrim.length()) {
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                    sbA0l.appendCodePoint(iCodePointAt);
                    string = sbA0l.toString();
                }
            }
            String upperCaseLocaleSafe = StringLocaleUtil.toUpperCaseLocaleSafe(string);
            if (!Objects.equal(upperCaseLocaleSafe, this.A03)) {
                this.A03 = upperCaseLocaleSafe;
                A00(this);
                invalidateSelf();
            }
        }
        return this.A03 != null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        String str = this.A03;
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(str);
        boolean z = !zStringIsNullOrEmpty;
        Rect bounds = getBounds();
        canvas.save();
        Path path = this.A01;
        if (path != null) {
            canvas.clipPath(path);
        }
        if (this.A05 && (z || this.A06)) {
            Paint paint = this.A07;
            int color = paint.getColor();
            paint.setColor(this.A00);
            RectF rectF = this.A08;
            rectF.set(bounds);
            canvas.drawOval(rectF, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(0.0f);
            paint.setColor(0);
            canvas.drawOval(rectF, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(color);
        }
        if (!zStringIsNullOrEmpty) {
            if (str == null) {
                C0OO.A00(str);
                throw C0RU.createAndThrow();
            }
            canvas.drawText(str, bounds.exactCenterX(), bounds.exactCenterY() + (this.A09.height() / 2), this.A07);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        A00(this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A07.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A07.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public C53872ab() {
        this.A02 = EnumC53562a6.ONE_LETTER;
        Paint paint = new Paint();
        this.A07 = paint;
        paint.setFlags(1);
        paint.setTextAlign(Paint.Align.CENTER);
        this.A09 = new Rect();
        this.A08 = new RectF();
    }
}
