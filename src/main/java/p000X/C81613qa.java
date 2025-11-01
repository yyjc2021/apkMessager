package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3qa */
/* loaded from: classes3.dex */
public final class C81613qa extends C1H4 {
    public static final C29X A0C;
    public final FbUserSession A00;
    public final P1N A01;
    public final C29X A02;
    public final MigColorScheme A03;
    public final NoteBubbleStyle A04;
    public final C28u A05;
    public final EnumC49622Gn A06;
    public final Boolean A07;
    public final Integer A08;
    public final String A09;
    public final Function1 A0A;
    public final Function2 A0B;

    static {
        C29Y c29y = C29X.A02;
        A0C = new C29X(null, new C61682qx(C0RG.A08, 0, Double.doubleToRawLongBits(4.0d)));
    }

    public C81613qa(FbUserSession fbUserSession, P1N p1n, C29X c29x, MigColorScheme migColorScheme, NoteBubbleStyle noteBubbleStyle, C28u c28u, EnumC49622Gn enumC49622Gn, Boolean bool, Integer num, String str, Function1 function1, Function2 function2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(num, 5);
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A01 = p1n;
        this.A04 = noteBubbleStyle;
        this.A08 = num;
        this.A0B = function2;
        this.A05 = c28u;
        this.A06 = enumC49622Gn;
        this.A02 = c29x;
        this.A07 = bool;
        this.A09 = str;
        this.A0A = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        final FbUserSession fbUserSession = this.A00;
        final C41681s6 c41681s62 = c2h4.A00;
        final MigColorScheme migColorScheme = this.A03;
        final P1N p1n = this.A01;
        final NoteBubbleStyle noteBubbleStyle = this.A04;
        final Integer num = this.A08;
        final Function2 function2 = this.A0B;
        final Boolean bool = this.A07;
        final String str = this.A09;
        Drawable drawable = new Drawable(fbUserSession, p1n, c41681s62, migColorScheme, noteBubbleStyle, bool, num, str, function2) { // from class: X.3qb
            public StaticLayout A00;
            public float A01;
            public float A02;
            public final Paint A03;
            public final Paint A04;
            public final P1N A05;
            public final C41681s6 A06;
            public final MigColorScheme A07;
            public final NoteBubbleStyle A08;
            public final Boolean A09;
            public final String A0A;
            public final C0K4 A0B;
            public final float A0C;
            public final float A0D;
            public final float A0E;
            public final float A0F;
            public final float A0G;
            public final int A0H;
            public final Path A0I;
            public final Path A0J;
            public final FbUserSession A0K;
            public final Function2 A0L;

            {
                double d;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorScheme, 3);
                C24750yX.A0G(num, 6);
                C24750yX.A0G(function2, 7);
                this.A0K = fbUserSession;
                this.A06 = c41681s62;
                this.A07 = migColorScheme;
                this.A05 = p1n;
                this.A08 = noteBubbleStyle;
                this.A0L = function2;
                this.A09 = bool;
                this.A0A = str;
                this.A03 = new Paint();
                this.A04 = new Paint();
                this.A0B = AnonymousClass016.A00(C0RG.A0C, C81633qc.A00);
                this.A0I = new Path();
                this.A0J = new Path();
                this.A0F = AbstractC81643qd.A00(c41681s62, num);
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    d = 9.0d;
                } else if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        throw new C0zg();
                    }
                    d = 9.0d;
                } else {
                    d = 5.0d;
                }
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
                C41731sB c41731sB = c41681s62.A0E;
                C24750yX.A0C(c41731sB);
                this.A0C = C2H6.A00(c41731sB, jDoubleToRawLongBits);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(iIntValue != 0 ? iIntValue != 1 ? 12.0d : 14.0d : 24.0d);
                C24750yX.A0C(c41731sB);
                this.A0E = C2H6.A00(c41731sB, jDoubleToRawLongBits2);
                this.A0G = AbstractC81643qd.A01(c41681s62, num);
                this.A0D = C2H6.A00(c41731sB, Double.doubleToRawLongBits((iIntValue == 0 || iIntValue != 1) ? 7.0d : 3.0d));
                this.A0H = (int) ((AbstractC81643qd.A00(c41681s62, num) * 2.0f) + AbstractC81643qd.A01(c41681s62, num));
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                C24750yX.A0G(canvas, 0);
                boolean zAreEqual = C24750yX.areEqual(this.A09, true);
                if (zAreEqual) {
                    canvas.drawPath(this.A0I, this.A04);
                }
                Path path = this.A0I;
                Paint paint = this.A03;
                canvas.drawPath(path, paint);
                if (zAreEqual) {
                    canvas.drawCircle(this.A01, this.A02, this.A0F, this.A04);
                }
                canvas.drawCircle(this.A01, this.A02, this.A0F, paint);
                String str2 = this.A0A;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(EnumC45451zD.A05.A00());
                C41731sB c41731sB = this.A06.A0E;
                C24750yX.A0C(c41731sB);
                float fA00 = C2H6.A00(c41731sB, jDoubleToRawLongBits);
                int iSave = canvas.save();
                canvas.translate(0.0f, fA00);
                try {
                    StaticLayout staticLayout = this.A00;
                    if (staticLayout == null) {
                        C24750yX.A0O("textStaticLayout");
                        throw C0RU.createAndThrow();
                    }
                    staticLayout.draw(canvas);
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public boolean getPadding(Rect rect) {
                C24750yX.A0G(rect, 0);
                rect.set(0, 0, 0, this.A0H);
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x01c1  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x01e1  */
            @Override // android.graphics.drawable.Drawable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onBoundsChange(Rect rect) {
                int iAeB;
                int[] iArrA18;
                Number number;
                Integer num2;
                int length;
                float f;
                float f2;
                float f3;
                int i;
                LinearGradient linearGradient;
                List list;
                C24750yX.A0G(rect, 0);
                super.onBoundsChange(rect);
                Paint paint = this.A03;
                paint.setStyle(Paint.Style.FILL);
                NoteBubbleStyle noteBubbleStyle2 = this.A08;
                List list2 = noteBubbleStyle2 != null ? noteBubbleStyle2.A02 : null;
                if (list2 == null || list2.isEmpty()) {
                    P1N p1n2 = this.A05;
                    if (p1n2 == null) {
                        iAeB = this.A07.AeB();
                        iArrA18 = new int[]{iAeB};
                    } else {
                        Number number2 = (Number) p1n2.A02;
                        if (number2 == null || (number = (Number) p1n2.A01) == null) {
                            Number number3 = (Number) p1n2.A00;
                            if (number3 != null) {
                                iAeB = number3.intValue();
                            }
                            iArrA18 = new int[]{iAeB};
                        } else {
                            iArrA18 = new int[]{number2.intValue(), number.intValue()};
                        }
                    }
                    length = iArrA18.length;
                    if (length == 0) {
                        throw AnonymousClass001.A0L("Bg color array must have at least one element");
                    }
                    if (length != 1) {
                        int iIntValue = num2.intValue();
                        if (iIntValue == 1) {
                            f = getBounds().left;
                            f2 = getBounds().top;
                            f3 = getBounds().right;
                            i = getBounds().bottom;
                        } else if (iIntValue != 2) {
                            if (iIntValue == 0) {
                                linearGradient = new LinearGradient(0.0f, getBounds().top, 0.0f, getBounds().bottom, iArrA18, (float[]) null, Shader.TileMode.CLAMP);
                            } else {
                                if (iIntValue != 3) {
                                    throw new C0zg();
                                }
                                linearGradient = new LinearGradient(getBounds().left, 0.0f, getBounds().right, 0.0f, iArrA18, (float[]) null, Shader.TileMode.CLAMP);
                            }
                            paint.setShader(linearGradient);
                        } else {
                            f = getBounds().left;
                            f2 = getBounds().bottom;
                            f3 = getBounds().right;
                            i = getBounds().top;
                        }
                        linearGradient = new LinearGradient(f, f2, f3, i, iArrA18, (float[]) null, Shader.TileMode.CLAMP);
                        paint.setShader(linearGradient);
                    } else {
                        paint.setColor(iArrA18[0]);
                    }
                    C41681s6 c41681s63 = this.A06;
                    Context context = c41681s63.A0C;
                    C24750yX.A0C(context);
                    MigColorScheme migColorScheme2 = this.A07;
                    AbstractC81663qf.A00(context, paint, migColorScheme2);
                    if (C24750yX.areEqual(this.A09, true)) {
                        AbstractC81663qf.A00(context, this.A04, migColorScheme2);
                    }
                    String str2 = this.A0A;
                    if (str2 != null && str2.length() != 0) {
                        C0K4 c0k4 = this.A0B;
                        Paint paint2 = (Paint) c0k4.getValue();
                        paint2.setColor(migColorScheme2.B5o());
                        paint2.setAntiAlias(true);
                        paint2.setSubpixelText(true);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(AbstractC49822Hj.A03(C29T.A0A).textSizeSp) | 9221683186994511872L;
                        C24750yX.A0C(c41681s63.A0E);
                        paint2.setTextSize(C2H6.A00(r2, jFloatToRawIntBits));
                        this.A00 = new StaticLayout(str2, (TextPaint) c0k4.getValue(), rect.width(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    }
                    float f4 = rect.bottom;
                    float f5 = this.A0F;
                    float f6 = (f4 - (2.0f * f5)) - this.A0G;
                    float f7 = this.A0E;
                    Path path = this.A0I;
                    path.reset();
                    Path path2 = this.A0J;
                    path2.reset();
                    path.addRoundRect(new RectF(rect.left, rect.top, rect.right, f6), f7, f7, Path.Direction.CW);
                    int i2 = rect.right;
                    int i3 = rect.left;
                    float fFloatValue = i3 + ((Number) this.A0L.invoke(Integer.valueOf(i2 - i3), Integer.valueOf(i3))).floatValue();
                    float f8 = 2.0f * this.A0C;
                    float f9 = f8 + fFloatValue;
                    float f10 = f6 + this.A0D;
                    RectF rectF = new RectF(fFloatValue, f10 - f8, f9, f10);
                    float fAsin = (float) Math.asin((r2 - r1) / r2);
                    path2.addArc(rectF, fAsin, 180.0f - (2.0f * fAsin));
                    path.op(path2, Path.Op.UNION);
                    this.A01 = f9;
                    this.A02 = rect.bottom - f5;
                    return;
                }
                if (noteBubbleStyle2 == null || (list = noteBubbleStyle2.A02) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                iArrA18 = AbstractC12100Xa.A18(list);
                num2 = noteBubbleStyle2.A00;
                if (num2 == null) {
                }
                length = iArrA18.length;
                if (length == 0) {
                }
                num2 = C0RG.A0C;
                length = iArrA18.length;
                if (length == 0) {
                }
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i) {
                this.A03.setAlpha(i);
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }
        };
        C29Y c29y = C29X.A02;
        C29X c29x2 = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(C0RG.A01, 1, Double.doubleToRawLongBits(0.0d))), new C61692qy(C0RG.A0J, new C03R(-1, null), 2));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A2T(scaleType);
        c49312FhA05.A2P();
        AbstractC49322Fi.A00(c49312FhA05, c29x2);
        c2h4.A00(c49312FhA05.A2N());
        C28u c28u = this.A05;
        EnumC49622Gn enumC49622Gn = this.A06;
        C24750yX.A0G(num, 1);
        C29X c29x3 = new C29X(null, new C61682qx(C0RG.A03, 0, ((int) ((AbstractC81643qd.A00(c41681s62, num) * 2.0f) + AbstractC81643qd.A01(c41681s62, num))) | 9221401712017801216L));
        Function1 function1 = this.A0A;
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        function1.invoke(c2h42);
        c2h4.A00(C2H5.A0H(c41681s62, c2h42, c29x3, null, null, c28u, enumC49622Gn, null, false));
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
