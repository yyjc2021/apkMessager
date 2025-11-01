package p000X;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.TextContent;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2KV */
/* loaded from: classes2.dex */
public final class C2KV extends Drawable implements Drawable.Callback, TextContent, C4AR {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Path A07;
    public Handler A08;
    public Layout A09;
    public ClickableSpan A0A;
    public C8B1 A0B;
    public InterfaceC44461Kx3 A0C;
    public InterfaceC44335Kuv A0D;
    public CharSequence A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public float A0J;
    public float A0K;
    public ColorStateList A0L;
    public Paint A0M;
    public Path A0N;
    public C91114Nd A0O;
    public boolean A0P;
    public ClickableSpan[] A0Q;
    public ImageSpan[] A0R;

    private final ClickableSpan A00(float f, float f2, float f3) {
        Region region = new Region();
        Region region2 = new Region();
        Path path = new Path();
        if (this.A0N == null) {
            this.A0N = path;
        }
        int iA00 = JCA.A00(this.A09);
        Layout layout = this.A09;
        region2.set(0, 0, iA00, layout == null ? 0 : layout.getHeight());
        path.reset();
        path.addCircle(f, f2, f3, Path.Direction.CW);
        region.setPath(path, region2);
        ClickableSpan[] clickableSpanArr = this.A0Q;
        if (clickableSpanArr != null) {
            C09U c09u = new C09U(clickableSpanArr);
            ClickableSpan clickableSpan = null;
            while (c09u.hasNext()) {
                ClickableSpan clickableSpan2 = (ClickableSpan) c09u.next();
                Spanned spanned = (Spanned) this.A0E;
                Layout layout2 = this.A09;
                if (layout2 != null && spanned != null) {
                    Region region3 = new Region();
                    Path path2 = new Path();
                    layout2.getSelectionPath(spanned.getSpanStart(clickableSpan2), spanned.getSpanEnd(clickableSpan2), path2);
                    region3.setPath(path2, region2);
                    if (!region3.op(region, Region.Op.INTERSECT)) {
                        continue;
                    } else if (clickableSpan == null) {
                        clickableSpan = clickableSpan2;
                    }
                }
            }
            return clickableSpan;
        }
        return null;
    }

    private final ClickableSpan A01(int i, int i2) {
        float width;
        float paragraphRight;
        Layout layout = this.A09;
        if (layout == null) {
            throw C18N.A0j();
        }
        int lineForVertical = layout.getLineForVertical(i2);
        int offsetForHorizontal = -1;
        if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
            width = layout.getLineLeft(lineForVertical);
            paragraphRight = layout.getLineRight(lineForVertical);
        } else {
            int paragraphDirection = layout.getParagraphDirection(lineForVertical);
            Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(lineForVertical);
            if (paragraphDirection != -1 ? !(paragraphDirection == 1 && paragraphAlignment == Layout.Alignment.ALIGN_OPPOSITE) : paragraphAlignment != Layout.Alignment.ALIGN_NORMAL) {
                width = layout.getParagraphLeft(lineForVertical);
                paragraphRight = layout.getLineMax(lineForVertical);
            } else {
                width = layout.getWidth() - layout.getLineMax(lineForVertical);
                paragraphRight = layout.getParagraphRight(lineForVertical);
            }
        }
        float f = i;
        if (f >= width && f <= paragraphRight) {
            try {
                offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        if (offsetForHorizontal < 0) {
            return null;
        }
        CharSequence charSequence = this.A0E;
        if (!(charSequence instanceof Spanned)) {
            return null;
        }
        C24750yX.A0K(charSequence, AbstractC36434HSp.A00(51));
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequence).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (clickableSpanArr == null || clickableSpanArr.length <= 0) {
            return null;
        }
        return clickableSpanArr[0];
    }

    private final C91114Nd A02() {
        Layout layout = this.A09;
        if (layout == null) {
            return null;
        }
        C91114Nd c91114Nd = this.A0O;
        if (c91114Nd != null) {
            return c91114Nd;
        }
        CharSequence charSequence = this.A0E;
        if (charSequence == null) {
            throw C18N.A0j();
        }
        layout.getPaint().getTextSize();
        Typeface typeface = layout.getPaint().getTypeface();
        Layout layout2 = this.A09;
        if (layout2 == null) {
            throw C18N.A0j();
        }
        layout2.getPaint().getColor();
        layout.getPaint().getFontMetricsInt(null);
        layout.getSpacingMultiplier();
        layout.getSpacingAdd();
        layout.getLineCount();
        C91114Nd c91114Nd2 = new C91114Nd(typeface, layout, this, charSequence);
        this.A0O = c91114Nd2;
        return c91114Nd2;
    }

    private final void A03() {
        Handler handler;
        C8B1 c8b1 = this.A0B;
        if (c8b1 != null && (handler = this.A08) != null) {
            handler.removeCallbacks(c8b1);
        }
        this.A0B = null;
        this.A0G = false;
    }

    private final void A04(int i, int i2) {
        if (Color.alpha(this.A02) != 0) {
            if (this.A05 == i && this.A04 == i2) {
                return;
            }
            this.A05 = i;
            this.A04 = i2;
            Paint paint = this.A0M;
            if (paint == null) {
                paint = new Paint();
            }
            if (this.A0M == null) {
                this.A0M = paint;
            }
            paint.setColor(this.A02);
            this.A0H = true;
            invalidateSelf();
        }
    }

    private final void A05(MotionEvent motionEvent) {
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        if (C18P.A1R(bounds, motionEvent)) {
            ClickableSpan clickableSpanA01 = A01(((int) motionEvent.getX()) - bounds.left, ((int) motionEvent.getY()) - bounds.top);
            C8B1 c8b1 = this.A0B;
            if ((c8b1 != null ? c8b1.A00 : null) == clickableSpanA01) {
                return;
            }
        }
        A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A06(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            z = actionMasked == 0;
        }
        if (this.A0I) {
            Rect bounds = getBounds();
            C24750yX.A0C(bounds);
            if (!C18P.A1R(bounds, motionEvent) || !z) {
                if (actionMasked != 3) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void A07() {
        this.A0O = null;
        this.A09 = null;
        this.A0K = 0.0f;
        this.A0E = null;
        this.A0Q = null;
        this.A0I = false;
        this.A02 = 0;
        this.A0C = null;
        this.A0A = null;
        this.A0L = null;
        this.A06 = 0;
        ImageSpan[] imageSpanArr = this.A0R;
        if (imageSpanArr != null) {
            for (ImageSpan imageSpan : imageSpanArr) {
                Drawable drawable = imageSpan.getDrawable();
                drawable.setCallback(null);
                drawable.setVisible(false, false);
            }
            this.A0R = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A08(ColorStateList colorStateList, Layout layout, InterfaceC44461Kx3 interfaceC44461Kx3, InterfaceC44335Kuv interfaceC44335Kuv, CharSequence charSequence, String str, ClickableSpan[] clickableSpanArr, ImageSpan[] imageSpanArr, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        this.A09 = layout;
        this.A0J = f;
        this.A0K = f2;
        this.A0P = z;
        this.A0E = charSequence;
        this.A0Q = clickableSpanArr;
        this.A0D = interfaceC44335Kuv;
        if (this.A08 == null && clickableSpanArr != null) {
            C09U c09u = new C09U(clickableSpanArr);
            while (true) {
                if (c09u.hasNext()) {
                    if (c09u.next() instanceof C66H) {
                        this.A08 = new Handler();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.A0C = interfaceC44461Kx3;
        if (clickableSpanArr != null) {
            z2 = clickableSpanArr.length == 0;
        }
        this.A0I = !z2;
        this.A02 = i2;
        if (Build.VERSION.SDK_INT >= 29) {
            this.A01 = f3;
            this.A03 = i3;
            invalidateSelf();
        }
        this.A00 = f4;
        if (i != 0) {
            this.A0L = null;
            this.A06 = i;
        } else {
            if (colorStateList == null) {
                colorStateList = C2IL.A0l;
            }
            this.A0L = colorStateList;
            this.A06 = colorStateList.getDefaultColor();
            Layout layout2 = this.A09;
            if (layout2 != null) {
                layout2.getPaint().setColor(colorStateList.getColorForState(getState(), this.A06));
            }
        }
        if (charSequence != null && i4 >= 0) {
            charSequence.length();
        }
        A04(0, 0);
        if (imageSpanArr != null) {
            for (ImageSpan imageSpan : imageSpanArr) {
                Drawable drawable = imageSpan.getDrawable();
                drawable.setCallback(this);
                drawable.setVisible(true, false);
            }
        }
        this.A0R = imageSpanArr;
        this.A0F = str;
        invalidateSelf();
    }

    @Override // com.facebook.litho.TextContent
    public List BIb() {
        C91114Nd c91114NdA02 = A02();
        if (c91114NdA02 == null) {
            return C17700kr.A00;
        }
        List listSingletonList = Collections.singletonList(c91114NdA02.A03);
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    @Override // p000X.C4AR
    public boolean Cad(View view, MotionEvent motionEvent) {
        Spanned spanned;
        Spanned spanned2;
        if (A06(motionEvent) || (this.A0I && this.A08 != null && motionEvent.getAction() != 0)) {
            boolean z = AnonymousClass050.enableNewHandleTouchForSpansMethod;
            int actionMasked = motionEvent.getActionMasked();
            if (z) {
                if (actionMasked == 2 && !this.A0G && this.A0B != null) {
                    A05(motionEvent);
                }
                boolean z2 = this.A0G;
                if (actionMasked == 1) {
                    A03();
                }
                Rect bounds = getBounds();
                C24750yX.A0C(bounds);
                if (!C18P.A1R(bounds, motionEvent)) {
                    if (actionMasked == 3) {
                        ClickableSpan clickableSpan = this.A0A;
                        A04(0, 0);
                        A03();
                        InterfaceC44335Kuv interfaceC44335Kuv = this.A0D;
                        if (interfaceC44335Kuv != null) {
                            interfaceC44335Kuv.CaT(clickableSpan, motionEvent, view);
                        }
                    }
                    this.A0A = null;
                    return false;
                }
                ClickableSpan clickableSpanA01 = this.A0A;
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        A04(0, 0);
                        InterfaceC44461Kx3 interfaceC44461Kx3 = this.A0C;
                        if (!z2 && clickableSpanA01 != null && (interfaceC44461Kx3 == null || !interfaceC44461Kx3.Bup(clickableSpanA01, view))) {
                            clickableSpanA01.onClick(view);
                        }
                    } else if (actionMasked == 3) {
                        A04(0, 0);
                        A03();
                    }
                    this.A0A = null;
                } else {
                    int x = ((int) motionEvent.getX()) - bounds.left;
                    int y = ((int) motionEvent.getY()) - bounds.top;
                    clickableSpanA01 = A01(x, y);
                    if (clickableSpanA01 == null) {
                        float f = this.A00;
                        if (f > 0.0f) {
                            clickableSpanA01 = A00(x, y, f);
                        }
                    }
                    if (clickableSpanA01 instanceof C66H) {
                        C8B1 c8b1 = new C8B1(view, this, (C66H) clickableSpanA01);
                        this.A0B = c8b1;
                        Handler handler = this.A08;
                        if (handler != null) {
                            handler.postDelayed(c8b1, ViewConfiguration.getLongPressTimeout());
                        }
                    }
                    CharSequence charSequence = this.A0E;
                    if ((charSequence instanceof Spanned) && (spanned = (Spanned) charSequence) != null) {
                        A04(spanned.getSpanStart(clickableSpanA01), spanned.getSpanEnd(clickableSpanA01));
                    }
                    this.A0A = clickableSpanA01;
                }
                InterfaceC44335Kuv interfaceC44335Kuv2 = this.A0D;
                if (interfaceC44335Kuv2 != null) {
                    interfaceC44335Kuv2.CaT(clickableSpanA01, motionEvent, view);
                }
                if (clickableSpanA01 == null) {
                    return false;
                }
            } else if (actionMasked == 3) {
                A04(0, 0);
                A03();
                InterfaceC44335Kuv interfaceC44335Kuv3 = this.A0D;
                if (interfaceC44335Kuv3 != null) {
                    interfaceC44335Kuv3.CaT(null, motionEvent, view);
                }
            } else {
                if (actionMasked == 2 && !this.A0G && this.A0B != null) {
                    A05(motionEvent);
                }
                boolean z3 = this.A0G;
                if (actionMasked == 1) {
                    A03();
                }
                Rect bounds2 = getBounds();
                C24750yX.A0C(bounds2);
                if (C18P.A1R(bounds2, motionEvent)) {
                    int x2 = ((int) motionEvent.getX()) - bounds2.left;
                    int y2 = ((int) motionEvent.getY()) - bounds2.top;
                    ClickableSpan clickableSpanA012 = A01(x2, y2);
                    if (clickableSpanA012 == null) {
                        float f2 = this.A00;
                        if (f2 <= 0.0f || (clickableSpanA012 = A00(x2, y2, f2)) == null) {
                            A04(0, 0);
                            return false;
                        }
                    }
                    if (actionMasked == 0) {
                        if (clickableSpanA012 instanceof C66H) {
                            C8B1 c8b12 = new C8B1(view, this, (C66H) clickableSpanA012);
                            this.A0B = c8b12;
                            Handler handler2 = this.A08;
                            if (handler2 != null) {
                                handler2.postDelayed(c8b12, ViewConfiguration.getLongPressTimeout());
                            }
                        }
                        CharSequence charSequence2 = this.A0E;
                        if ((charSequence2 instanceof Spanned) && (spanned2 = (Spanned) charSequence2) != null) {
                            A04(spanned2.getSpanStart(clickableSpanA012), spanned2.getSpanEnd(clickableSpanA012));
                        }
                    } else if (actionMasked == 1) {
                        A04(0, 0);
                        InterfaceC44461Kx3 interfaceC44461Kx32 = this.A0C;
                        if (!z3 && (interfaceC44461Kx32 == null || !interfaceC44461Kx32.Bup(clickableSpanA012, view))) {
                            clickableSpanA012.onClick(view);
                        }
                    }
                    InterfaceC44335Kuv interfaceC44335Kuv4 = this.A0D;
                    if (interfaceC44335Kuv4 != null) {
                        interfaceC44335Kuv4.CaT(clickableSpanA012, motionEvent, view);
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.C4AR
    public boolean D7t(MotionEvent motionEvent) {
        if (A06(motionEvent)) {
            return true;
        }
        return (!this.A0I || this.A08 == null || motionEvent.getAction() == 0) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Layout layout = this.A09;
        if (layout != null) {
            int iSave = canvas.save();
            try {
                Rect bounds = getBounds();
                C24750yX.A0C(bounds);
                if (this.A0P) {
                    canvas.clipRect(bounds);
                }
                canvas.translate(bounds.left + this.A0J, bounds.top + this.A0K);
                try {
                    Layout layout2 = this.A09;
                    if (layout2 != null) {
                        boolean zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                            ComponentsSystrace.A01("TextDrawable.maybeDrawOutline");
                        }
                        if (this.A01 > 0.0f && this.A03 != 0) {
                            TextPaint paint = layout2.getPaint();
                            C24750yX.A0C(paint);
                            int color = paint.getColor();
                            Paint.Style style = paint.getStyle();
                            float strokeWidth = paint.getStrokeWidth();
                            Paint.Join strokeJoin = paint.getStrokeJoin();
                            paint.setStrokeJoin(Paint.Join.ROUND);
                            paint.setColor(this.A03);
                            paint.setStyle(Paint.Style.STROKE);
                            paint.setStrokeWidth(this.A01);
                            layout2.draw(canvas);
                            paint.setStrokeWidth(strokeWidth);
                            paint.setStyle(style);
                            paint.setColor(color);
                            paint.setStrokeJoin(strokeJoin);
                        }
                        if (zBc3) {
                            ComponentsSystrace.A00();
                        }
                    }
                    Path path = null;
                    if (this.A05 != this.A04 && Color.alpha(this.A02) != 0) {
                        if (this.A0H) {
                            Path path2 = this.A07;
                            if (path2 == null) {
                                path2 = new Path();
                                this.A07 = path2;
                            }
                            Layout layout3 = this.A09;
                            if (layout3 != null) {
                                layout3.getSelectionPath(this.A05, this.A04, path2);
                            }
                            this.A0H = false;
                        }
                        path = this.A07;
                    }
                    layout.draw(canvas, path, this.A0M, 0);
                } catch (IndexOutOfBoundsException e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(" [");
                    sbA0k.append(this.A0F);
                    sbA0k.append("] ");
                    CharSequence charSequence = this.A0E;
                    if (charSequence instanceof SpannableStringBuilder) {
                        Object[] spans = ((SpannableStringBuilder) charSequence).getSpans(0, charSequence.length(), Object.class);
                        sbA0k.append("spans: ");
                        C24750yX.A0F(spans);
                        for (Object obj : spans) {
                            sbA0k.append(AnonymousClass001.A0X(obj));
                            AnonymousClass001.A1G(sbA0k);
                        }
                    }
                    sbA0k.append("ellipsizedWidth: ");
                    Layout layout4 = this.A09;
                    sbA0k.append(layout4 != null ? Integer.valueOf(layout4.getEllipsizedWidth()) : null);
                    sbA0k.append(", lineCount: ");
                    Layout layout5 = this.A09;
                    RuntimeException runtimeExceptionA0r = C18N.A0r(AbstractC10760Rg.A0Z("Debug info for IOOB: ", AnonymousClass001.A0b(layout5 != null ? Integer.valueOf(layout5.getLineCount()) : null, sbA0k)), e);
                    runtimeExceptionA0r.setStackTrace(new StackTraceElement[0]);
                    throw runtimeExceptionA0r;
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.facebook.litho.TextContent
    public List getItems() {
        C91114Nd c91114NdA02 = A02();
        if (c91114NdA02 == null) {
            return C17700kr.A00;
        }
        List listSingletonList = Collections.singletonList(c91114NdA02);
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.A0L != null;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        ColorStateList colorStateList = this.A0L;
        Layout layout = this.A09;
        if (colorStateList != null && layout != null) {
            int color = layout.getPaint().getColor();
            int colorForState = colorStateList.getColorForState(iArr, this.A06);
            if (colorForState != color) {
                layout.getPaint().setColor(colorForState);
                invalidateSelf();
            }
        }
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        unscheduleSelf(runnable);
    }
}
