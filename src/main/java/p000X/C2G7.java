package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2G7 */
/* loaded from: classes2.dex */
public final class C2G7 {
    public static final C2G7 A00 = new C2G7();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0087 A[PHI: r7
      0x0087: PHI (r7v1 int) = (r7v0 int), (r7v10 int) binds: [B:126:0x0084, B:116:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x035a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Drawable A00(final Context context, C45901zy c45901zy, C42271tO c42271tO, MigColorScheme migColorScheme) {
        int i;
        int i2;
        int iB97;
        int iBOd;
        String string;
        int iB972;
        Rect rect;
        final Drawable drawable;
        Rect rect2;
        Rect rect3;
        Point point;
        int i3;
        int i4;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(migColorScheme, 3);
        int i5 = c42271tO.A00;
        if (i5 > 0) {
            String str = c42271tO.A01;
            C24750yX.A0B(str);
            if (str.equals("RED_DOT") || str.equals("ACTIVE_NOW_DOT")) {
                i3 = Integer.MIN_VALUE;
                if (c45901zy.A00 == Integer.MIN_VALUE) {
                    i4 = c45901zy.A01;
                    if (i4 == i3) {
                        throw AnonymousClass001.A0P("Trying to badge an icon but the badge position is not specified");
                    }
                }
            } else {
                i3 = Integer.MIN_VALUE;
                if (c45901zy.A02 == Integer.MIN_VALUE) {
                    i4 = c45901zy.A03;
                    if (i4 == i3) {
                    }
                }
            }
        }
        Drawable drawable2 = c45901zy.A04;
        String str2 = c42271tO.A01;
        C24750yX.A0B(str2);
        boolean zEquals = str2.equals("RED_DOT");
        if (zEquals || str2.equals("ACTIVE_NOW_DOT")) {
            i = c45901zy.A00;
            if (zEquals) {
                i2 = c45901zy.A01;
            }
            if (drawable2 instanceof BitmapDrawable) {
                throw C18N.A0k();
            }
            final Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
            if (bitmap != null) {
                if (i5 <= 0) {
                    return new BitmapDrawable(context.getResources(), bitmap);
                }
                float density = bitmap.getDensity() == 0 ? 1.0f : context.getResources().getDisplayMetrics().densityDpi / bitmap.getDensity();
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                switch (str2.hashCode()) {
                    case -1961101640:
                        if (str2.equals("RED_WITH_TEXT")) {
                            iB97 = migColorScheme.B97();
                            iBOd = migColorScheme.BOd();
                            string = AbstractC139756gQ.A00(context, i5);
                            C24750yX.A0G(string, 1);
                            Drawable c5g6 = new C5G6(AbstractC49822Hj.A04(C67E.A00).A00(context), string, C0CS.A02(context, AbstractC49822Hj.A03(r9).textSizeSp), iBOd, iB97, C0CS.A00(context, 16.0f), C0CS.A00(context, 4.0f), 0);
                            int iA00 = C0CS.A00(context, i);
                            int iA002 = C0CS.A00(context, i2);
                            rect = new Rect(iA00, iA002, c5g6.getIntrinsicWidth() + iA00, c5g6.getIntrinsicHeight() + iA002);
                            drawable = c5g6;
                            drawable.setBounds(rect);
                            Rect rect4 = new Rect((int) (rect.left / density), (int) (rect.top / density), (int) (rect.right / density), (int) (rect.bottom / density));
                            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            int iA003 = (int) (C0CS.A00(context, 3.0f) / density);
                            rect3 = new Rect(rect4.left - iA003, rect4.top - iA003, rect4.right + iA003, rect4.bottom + iA003);
                            if (rect3.width() < rect3.height() && rect3.left > rect2.left && rect3.bottom < rect2.bottom) {
                                final Path path = new Path();
                                int i6 = rect3.left;
                                int i7 = rect2.right;
                                if (i6 > i7 || rect3.bottom < rect2.top) {
                                    path.addRect(new RectF(rect2.left, rect2.top, i7, rect2.bottom), Path.Direction.CW);
                                } else {
                                    Point point2 = new Point(rect3.left + (rect3.height() / 2), rect3.centerY());
                                    if (rect2.top < rect3.centerY()) {
                                        point = new Point(rect3.left, rect3.centerY());
                                    } else {
                                        Point point3 = new Point(rect3.left + (rect3.height() / 2), (int) rect3.exactCenterY());
                                        point = new Point(point3.x - ((int) Math.sqrt(((float) Math.pow(r2, 2.0d)) - ((float) Math.pow(r13 - point3.y, 2.0d)))), rect2.top);
                                    }
                                    int iHeight = rect3.height() / 2;
                                    Point point4 = new Point(rect3.left + iHeight, rect3.centerY());
                                    int i8 = rect2.right;
                                    int i9 = rect3.left + iHeight;
                                    Point point5 = i8 > i9 ? new Point(i9, rect3.bottom) : new Point(i8, point4.y + ((int) Math.sqrt(((float) Math.pow(iHeight, 2.0d)) - ((float) Math.pow(point4.x - i8, 2.0d)))));
                                    float fA00 = AnonymousClass678.A00(point, point2);
                                    float fA002 = AnonymousClass678.A00(point5, point2);
                                    path.moveTo(rect2.left, rect2.top);
                                    path.lineTo(rect3.left, rect2.top);
                                    path.lineTo(point.x, point.y);
                                    int i10 = point2.x;
                                    int i11 = point2.y;
                                    path.arcTo(new RectF(i10 - r9, i11 - r9, i10 + r9, i11 + r9), fA00, fA002 - fA00);
                                    path.lineTo(point5.x, point5.y);
                                    path.lineTo(rect2.right, rect3.bottom);
                                    path.lineTo(rect2.right, rect2.bottom);
                                    path.lineTo(rect2.left, rect2.bottom);
                                    path.lineTo(rect2.left, rect2.top);
                                }
                                return new Drawable(context, bitmap, path, drawable) { // from class: X.679
                                    public final float A00;
                                    public final int A01;
                                    public final int A02;
                                    public final Paint A03;
                                    public final Path A04;
                                    public final Drawable A05;

                                    {
                                        this.A02 = bitmap.getWidth();
                                        this.A01 = bitmap.getHeight();
                                        this.A00 = bitmap.getDensity() == 0 ? 1.0f : context.getResources().getDisplayMetrics().densityDpi / bitmap.getDensity();
                                        Paint paint = new Paint();
                                        this.A03 = paint;
                                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                                        paint.setStyle(Paint.Style.FILL);
                                        paint.setStrokeWidth(0.0f);
                                        paint.setAntiAlias(true);
                                        this.A04 = path;
                                        this.A05 = drawable;
                                    }

                                    @Override // android.graphics.drawable.Drawable
                                    public void draw(Canvas canvas) {
                                        C24750yX.A0G(canvas, 0);
                                        C24750yX.A0C(getBounds());
                                        canvas.save();
                                        canvas.translate(r2.left, r2.top);
                                        canvas.save();
                                        float f = this.A00;
                                        canvas.scale(f, f);
                                        canvas.drawPath(this.A04, this.A03);
                                        canvas.restore();
                                        this.A05.draw(canvas);
                                        canvas.restore();
                                    }

                                    @Override // android.graphics.drawable.Drawable
                                    public int getIntrinsicHeight() {
                                        return (int) (this.A01 * this.A00);
                                    }

                                    @Override // android.graphics.drawable.Drawable
                                    public int getIntrinsicWidth() {
                                        return (int) (this.A02 * this.A00);
                                    }

                                    @Override // android.graphics.drawable.Drawable
                                    public int getOpacity() {
                                        return 0;
                                    }

                                    @Override // android.graphics.drawable.Drawable
                                    public void setAlpha(int i12) {
                                        this.A03.setAlpha(i12);
                                        this.A05.setAlpha(i12);
                                    }

                                    @Override // android.graphics.drawable.Drawable
                                    public void setColorFilter(ColorFilter colorFilter) {
                                        this.A03.setColorFilter(colorFilter);
                                    }
                                };
                            }
                            C18960nH.A0P("BadgeCutoutPathFactory", "Invalid cutout! debug info: %s, count: %d, type: %s", AbstractC10760Rg.A0b(rect2.toShortString(), rect3.toShortString(), ' '), Integer.valueOf(i5), str2);
                            break;
                        }
                        throw new IllegalStateException();
                    case -1764631043:
                        if (str2.equals("ACTIVE_NOW")) {
                            AbstractC272018e.A05(67736);
                            iB97 = migColorScheme.AXM();
                            iBOd = migColorScheme.AXW();
                            string = AbstractC139756gQ.A00(context, i5);
                            C24750yX.A0G(string, 1);
                            Drawable c5g62 = new C5G6(AbstractC49822Hj.A04(C67E.A00).A00(context), string, C0CS.A02(context, AbstractC49822Hj.A03(r9).textSizeSp), iBOd, iB97, C0CS.A00(context, 16.0f), C0CS.A00(context, 4.0f), 0);
                            int iA004 = C0CS.A00(context, i);
                            int iA0022 = C0CS.A00(context, i2);
                            rect = new Rect(iA004, iA0022, c5g62.getIntrinsicWidth() + iA004, c5g62.getIntrinsicHeight() + iA0022);
                            drawable = c5g62;
                            drawable.setBounds(rect);
                            Rect rect42 = new Rect((int) (rect.left / density), (int) (rect.top / density), (int) (rect.right / density), (int) (rect.bottom / density));
                            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            int iA0032 = (int) (C0CS.A00(context, 3.0f) / density);
                            rect3 = new Rect(rect42.left - iA0032, rect42.top - iA0032, rect42.right + iA0032, rect42.bottom + iA0032);
                            if (rect3.width() < rect3.height()) {
                                break;
                            }
                            C18960nH.A0P("BadgeCutoutPathFactory", "Invalid cutout! debug info: %s, count: %d, type: %s", AbstractC10760Rg.A0b(rect2.toShortString(), rect3.toShortString(), ' '), Integer.valueOf(i5), str2);
                            break;
                        }
                        throw new IllegalStateException();
                    case -672754843:
                        if (str2.equals("ACTIVE_NOW_GRAY")) {
                            iB97 = migColorScheme.AbE();
                            iBOd = migColorScheme.BCT();
                            string = AbstractC139756gQ.A00(context, i5);
                            C24750yX.A0G(string, 1);
                            Drawable c5g622 = new C5G6(AbstractC49822Hj.A04(C67E.A00).A00(context), string, C0CS.A02(context, AbstractC49822Hj.A03(r9).textSizeSp), iBOd, iB97, C0CS.A00(context, 16.0f), C0CS.A00(context, 4.0f), 0);
                            int iA0042 = C0CS.A00(context, i);
                            int iA00222 = C0CS.A00(context, i2);
                            rect = new Rect(iA0042, iA00222, c5g622.getIntrinsicWidth() + iA0042, c5g622.getIntrinsicHeight() + iA00222);
                            drawable = c5g622;
                            drawable.setBounds(rect);
                            Rect rect422 = new Rect((int) (rect.left / density), (int) (rect.top / density), (int) (rect.right / density), (int) (rect.bottom / density));
                            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            int iA00322 = (int) (C0CS.A00(context, 3.0f) / density);
                            rect3 = new Rect(rect422.left - iA00322, rect422.top - iA00322, rect422.right + iA00322, rect422.bottom + iA00322);
                            if (rect3.width() < rect3.height()) {
                            }
                            C18960nH.A0P("BadgeCutoutPathFactory", "Invalid cutout! debug info: %s, count: %d, type: %s", AbstractC10760Rg.A0b(rect2.toShortString(), rect3.toShortString(), ' '), Integer.valueOf(i5), str2);
                            break;
                        }
                        throw new IllegalStateException();
                    case -21704729:
                        if (str2.equals("ACTIVE_NOW_DOT")) {
                            iB972 = migColorScheme.AqZ();
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(1);
                            gradientDrawable.setColor(iB972);
                            int iA005 = C0CS.A00(context, 10.0f);
                            int iA006 = C0CS.A00(context, i);
                            int iA007 = C0CS.A00(context, i2);
                            rect = new Rect(iA006, iA007, iA006 + iA005, iA005 + iA007);
                            drawable = gradientDrawable;
                            drawable.setBounds(rect);
                            Rect rect4222 = new Rect((int) (rect.left / density), (int) (rect.top / density), (int) (rect.right / density), (int) (rect.bottom / density));
                            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            int iA003222 = (int) (C0CS.A00(context, 3.0f) / density);
                            rect3 = new Rect(rect4222.left - iA003222, rect4222.top - iA003222, rect4222.right + iA003222, rect4222.bottom + iA003222);
                            if (rect3.width() < rect3.height()) {
                            }
                            C18960nH.A0P("BadgeCutoutPathFactory", "Invalid cutout! debug info: %s, count: %d, type: %s", AbstractC10760Rg.A0b(rect2.toShortString(), rect3.toShortString(), ' '), Integer.valueOf(i5), str2);
                            break;
                        }
                        throw new IllegalStateException();
                    case 1801966683:
                        if (zEquals) {
                            iB972 = migColorScheme.B97();
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(1);
                            gradientDrawable2.setColor(iB972);
                            int iA0052 = C0CS.A00(context, 10.0f);
                            int iA0062 = C0CS.A00(context, i);
                            int iA0072 = C0CS.A00(context, i2);
                            rect = new Rect(iA0062, iA0072, iA0062 + iA0052, iA0052 + iA0072);
                            drawable = gradientDrawable2;
                            drawable.setBounds(rect);
                            Rect rect42222 = new Rect((int) (rect.left / density), (int) (rect.top / density), (int) (rect.right / density), (int) (rect.bottom / density));
                            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            int iA0032222 = (int) (C0CS.A00(context, 3.0f) / density);
                            rect3 = new Rect(rect42222.left - iA0032222, rect42222.top - iA0032222, rect42222.right + iA0032222, rect42222.bottom + iA0032222);
                            if (rect3.width() < rect3.height()) {
                            }
                            C18960nH.A0P("BadgeCutoutPathFactory", "Invalid cutout! debug info: %s, count: %d, type: %s", AbstractC10760Rg.A0b(rect2.toShortString(), rect3.toShortString(), ' '), Integer.valueOf(i5), str2);
                            break;
                        }
                        throw new IllegalStateException();
                    case 1947733152:
                        if (str2.equals("RED_WITH_TEXT_SMALL")) {
                            iB97 = migColorScheme.B97();
                            iBOd = migColorScheme.BOd();
                            if (i5 <= 9) {
                                string = String.valueOf(i5);
                            } else {
                                string = context.getString(2132019064, AnonymousClass001.A1Z(9));
                                C24750yX.A0C(string);
                            }
                            C24750yX.A0G(string, 1);
                            Drawable c5g6222 = new C5G6(AbstractC49822Hj.A04(C67E.A00).A00(context), string, C0CS.A02(context, AbstractC49822Hj.A03(r9).textSizeSp), iBOd, iB97, C0CS.A00(context, 16.0f), C0CS.A00(context, 4.0f), 0);
                            int iA00422 = C0CS.A00(context, i);
                            int iA002222 = C0CS.A00(context, i2);
                            rect = new Rect(iA00422, iA002222, c5g6222.getIntrinsicWidth() + iA00422, c5g6222.getIntrinsicHeight() + iA002222);
                            drawable = c5g6222;
                            drawable.setBounds(rect);
                            Rect rect422222 = new Rect((int) (rect.left / density), (int) (rect.top / density), (int) (rect.right / density), (int) (rect.bottom / density));
                            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            int iA00322222 = (int) (C0CS.A00(context, 3.0f) / density);
                            rect3 = new Rect(rect422222.left - iA00322222, rect422222.top - iA00322222, rect422222.right + iA00322222, rect422222.bottom + iA00322222);
                            if (rect3.width() < rect3.height()) {
                            }
                            C18960nH.A0P("BadgeCutoutPathFactory", "Invalid cutout! debug info: %s, count: %d, type: %s", AbstractC10760Rg.A0b(rect2.toShortString(), rect3.toShortString(), ' '), Integer.valueOf(i5), str2);
                            break;
                        }
                        throw new IllegalStateException();
                    default:
                        throw new IllegalStateException();
                }
            }
            return drawable2;
        }
        i = c45901zy.A02;
        if (!str2.equals("ACTIVE_NOW_DOT")) {
            i2 = c45901zy.A03;
        }
        if (drawable2 instanceof BitmapDrawable) {
        }
    }
}
