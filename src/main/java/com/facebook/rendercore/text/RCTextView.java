package com.facebook.rendercore.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36661HbA;
import p000X.AbstractC36740HcS;
import p000X.AbstractC37168Hjm;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0U5;
import p000X.C18M;
import p000X.C18P;
import p000X.C36662HbB;
import p000X.C36670HbJ;
import p000X.C66H;
import p000X.InterfaceC44132Krc;
import p000X.InterfaceC44133Krd;
import p000X.InterfaceC44334Kuu;
import p000X.InterfaceC44335Kuv;
import p000X.InterfaceC44461Kx3;
import p000X.JUF;
import p000X.KGO;
import p000X.KGP;
import p000X.RunnableC43073KWv;

/* loaded from: classes8.dex */
public class RCTextView extends View {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Path A08;
    public Path A09;
    public Handler A0A;
    public Layout A0B;
    public InterfaceC44461Kx3 A0C;
    public RunnableC43073KWv A0D;
    public InterfaceC44335Kuv A0E;
    public CharSequence A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public ClickableSpan[] A0K;
    public float A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public ColorStateList A0P;
    public Paint A0Q;
    public ClickableSpan A0R;
    public Integer A0S;
    public boolean A0T;
    public boolean A0U;
    public ImageSpan[] A0V;
    public final Path A0W;
    public final Rect A0X;
    public final Region A0Y;
    public final AccessibilityManager A0Z;
    public final C36670HbJ A0a;

    public RCTextView(Context context) {
        AccessibilityManager accessibilityManager;
        super(context);
        this.A0Y = new Region();
        this.A0W = AbstractC36435HSq.A0W();
        this.A0H = false;
        this.A0X = AbstractC36435HSq.A0Y();
        if (getImportantForAccessibility() == 0) {
            C36670HbJ c36670HbJ = new C36670HbJ(this);
            this.A0a = c36670HbJ;
            this.A0H = true;
            C0AH.A0B(this, c36670HbJ);
            this.A0H = false;
            accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        } else {
            accessibilityManager = null;
            this.A0a = null;
        }
        this.A0Z = accessibilityManager;
    }

    private int A00() {
        ClickableSpan[] clickableSpanArr = this.A0K;
        if (clickableSpanArr != null && clickableSpanArr.length != 0 && (this.A07 != 0 || this.A06 != 0)) {
            CharSequence charSequence = this.A0F;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                int i = 0;
                while (true) {
                    ClickableSpan[] clickableSpanArr2 = this.A0K;
                    if (i >= clickableSpanArr2.length) {
                        break;
                    }
                    ClickableSpan clickableSpan = clickableSpanArr2[i];
                    int spanStart = spanned.getSpanStart(clickableSpan);
                    int spanEnd = spanned.getSpanEnd(clickableSpan);
                    if (spanStart == this.A07 && spanEnd == this.A06) {
                        return i;
                    }
                    i++;
                }
            }
        }
        return -1;
    }

    public static int A01(RCTextView rCTextView, int i, int i2) {
        float paragraphLeft;
        float lineMax;
        int i3 = (int) (i2 - rCTextView.A02);
        int i4 = (int) (i - rCTextView.A01);
        int lineForVertical = rCTextView.A0B.getLineForVertical(i3);
        Layout.Alignment alignment = rCTextView.A0B.getAlignment();
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        Layout layout = rCTextView.A0B;
        if (alignment == alignment2) {
            paragraphLeft = layout.getLineLeft(lineForVertical);
            lineMax = rCTextView.A0B.getLineRight(lineForVertical);
        } else {
            boolean zA1P = AnonymousClass001.A1P(layout.getParagraphDirection(lineForVertical), -1);
            Layout layout2 = rCTextView.A0B;
            if (zA1P) {
                paragraphLeft = layout2.getWidth() - rCTextView.A0B.getLineMax(lineForVertical);
                lineMax = rCTextView.A0B.getParagraphRight(lineForVertical);
            } else {
                paragraphLeft = layout2.getParagraphLeft(lineForVertical);
                lineMax = rCTextView.A0B.getLineMax(lineForVertical);
            }
        }
        float f = i4;
        if (f >= paragraphLeft && f <= lineMax) {
            try {
                return rCTextView.A0B.getOffsetForHorizontal(lineForVertical, f);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return -1;
    }

    private ClickableSpan A02(int i, int i2) {
        int iMax;
        int iA01 = A01(this, i, i2);
        CharSequence charSequence = this.A0F;
        if ((charSequence instanceof Spanned) && iA01 >= 0) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequence).getSpans(iA01, iA01, ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                return clickableSpanArr[0];
            }
            if (this.A00 > 0.0f) {
                float f = i;
                float f2 = i2;
                Region region = new Region();
                Region region2 = new Region();
                if (this.A09 == null) {
                    this.A09 = AbstractC36435HSq.A0W();
                }
                Layout layout = this.A0B;
                SparseIntArray sparseIntArray = AbstractC36661HbA.A00;
                if (layout == null) {
                    iMax = 0;
                } else {
                    int lineCount = layout.getLineCount();
                    iMax = 0;
                    for (int i3 = 0; i3 < lineCount; i3++) {
                        iMax = Math.max(iMax, (int) layout.getLineRight(i3));
                    }
                }
                region2.set(0, 0, iMax, AbstractC36438HSt.A0B(this.A0B));
                this.A09.reset();
                this.A09.addCircle(f, f2, this.A00, Path.Direction.CW);
                region.setPath(this.A09, region2);
                ClickableSpan clickableSpan = null;
                for (ClickableSpan clickableSpan2 : this.A0K) {
                    Spanned spanned = (Spanned) this.A0F;
                    Layout layout2 = this.A0B;
                    Region region3 = this.A0Y;
                    region3.setEmpty();
                    Path path = this.A0W;
                    path.reset();
                    layout2.getSelectionPath(spanned.getSpanStart(clickableSpan2), spanned.getSpanEnd(clickableSpan2), path);
                    region3.setPath(path, region2);
                    if (region3.op(region, Region.Op.INTERSECT)) {
                        if (clickableSpan == null) {
                            clickableSpan = clickableSpan2;
                        }
                    }
                }
                return clickableSpan;
            }
        }
        return null;
    }

    public static CharSequence A03(RCTextView rCTextView) {
        CharSequence charSequence = rCTextView.A0F;
        return (charSequence == null || charSequence.length() < 1000000) ? rCTextView.A0F : (Character.isHighSurrogate(rCTextView.A0F.charAt(999999)) && Character.isLowSurrogate(rCTextView.A0F.charAt(1000000))) ? rCTextView.A0F.subSequence(0, 999999) : rCTextView.A0F.subSequence(0, 1000000);
    }

    private void A04() {
        RunnableC43073KWv runnableC43073KWv;
        Handler handler = this.A0A;
        if (handler != null && (runnableC43073KWv = this.A0D) != null) {
            handler.removeCallbacks(runnableC43073KWv);
            this.A0D = null;
        }
        this.A0I = false;
    }

    private void A05(int i, int i2, int i3) {
        if (Color.alpha(i3) != 0) {
            if (this.A07 == i && this.A06 == i2) {
                return;
            }
            this.A07 = i;
            this.A06 = i2;
            this.A05 = i3;
            Paint paintA0U = this.A0Q;
            if (paintA0U == null) {
                paintA0U = AbstractC36435HSq.A0U();
                this.A0Q = paintA0U;
            }
            paintA0U.setColor(this.A05);
            int i4 = this.A0M;
            this.A0Q.setPathEffect(i4 != 0 ? new CornerPathEffect(i4) : null);
            this.A0J = true;
            invalidate();
        }
    }

    private void A06(Canvas canvas) {
        if (this.A0L > 0.0f) {
            TextPaint paint = this.A0B.getPaint();
            int color = paint.getColor();
            Paint.Style style = paint.getStyle();
            float strokeWidth = paint.getStrokeWidth();
            Paint.Join strokeJoin = paint.getStrokeJoin();
            paint.setStrokeJoin(Paint.Join.ROUND);
            int shadowLayerColor = this.A0O;
            if (shadowLayerColor == 0) {
                shadowLayerColor = paint.getShadowLayerColor();
            }
            AbstractC36437HSs.A17(shadowLayerColor, paint);
            paint.setStrokeWidth(this.A0L);
            this.A0B.draw(canvas);
            paint.setStrokeWidth(strokeWidth);
            paint.setStyle(style);
            paint.setColor(color);
            paint.setStrokeJoin(strokeJoin);
        }
    }

    public static void A07(Canvas canvas, RCTextView rCTextView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            rCTextView.A06(canvas);
        }
        Layout layout = rCTextView.A0B;
        Path path = null;
        if (rCTextView.A07 != rCTextView.A06 && Color.alpha(rCTextView.A05) != 0) {
            if (rCTextView.A0J) {
                Path pathA0W = rCTextView.A08;
                if (pathA0W == null) {
                    pathA0W = AbstractC36435HSq.A0W();
                    rCTextView.A08 = pathA0W;
                }
                rCTextView.A0B.getSelectionPath(rCTextView.A07, rCTextView.A06, pathA0W);
                rCTextView.A0J = false;
            }
            path = rCTextView.A08;
        }
        Paint paint = rCTextView.A0Q;
        if (i >= 34) {
            AbstractC36740HcS.A00(canvas, paint, path, layout);
        } else {
            layout.draw(canvas, path, paint, 0);
        }
    }

    public void A08() {
        CharSequence charSequence = this.A0F;
        if (0 < (!(charSequence instanceof Spanned) ? new InterfaceC44132Krc[0] : (InterfaceC44132Krc[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), InterfaceC44132Krc.class)).length) {
            throw AnonymousClass001.A0R("view");
        }
        this.A0F = null;
        this.A0B = null;
        this.A01 = 0.0f;
        this.A02 = 0.0f;
        this.A03 = 0;
        this.A04 = 0;
        this.A0M = 0;
        this.A0P = null;
        this.A0N = 0;
        ImageSpan[] imageSpanArr = this.A0V;
        if (imageSpanArr != null) {
            int length = imageSpanArr.length;
            for (int i = 0; i < length; i++) {
                Drawable drawable = this.A0V[i].getDrawable();
                drawable.setCallback(null);
                drawable.setVisible(false, false);
            }
            this.A0V = null;
        }
        this.A0K = null;
        this.A0U = false;
        this.A0T = false;
        this.A0R = null;
        this.A0X.setEmpty();
        this.A0Y.setEmpty();
        this.A0W.reset();
        A04();
        Integer num = this.A0S;
        if (num != null) {
            setFocusable(num.intValue());
            this.A0S = null;
        }
        setContentDescription("");
        C36670HbJ c36670HbJ = this.A0a;
        if (c36670HbJ != null) {
            c36670HbJ.A0d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(JUF juf) {
        boolean z;
        boolean z2;
        ClickableSpan[] clickableSpanArr;
        C36662HbB c36662HbB = juf.A03;
        ColorStateList colorStateList = c36662HbB.A0Y;
        this.A0F = juf.A04;
        this.A0B = juf.A02;
        this.A01 = juf.A00;
        this.A02 = juf.A01;
        this.A03 = c36662HbB.A0D;
        this.A04 = c36662HbB.A0J;
        this.A0M = c36662HbB.A0E;
        this.A0G = juf.A05;
        this.A00 = c36662HbB.A00;
        int i = c36662HbB.A0B;
        if (i != 0) {
            this.A0P = null;
            this.A0N = i;
        } else {
            this.A0P = colorStateList;
            this.A0N = colorStateList.getDefaultColor();
            Layout layout = this.A0B;
            if (layout != null) {
                layout.getPaint().setColor(this.A0P.getColorForState(getDrawableState(), this.A0N));
            }
        }
        CharSequence charSequence = this.A0F;
        if (juf.A03.A0G >= 0) {
            charSequence.length();
        }
        A05(0, 0, this.A05);
        C36662HbB c36662HbB2 = juf.A03;
        float f = c36662HbB2.A07;
        if (f > 0.0f) {
            this.A0L = f;
            this.A0O = c36662HbB2.A0U;
        }
        ImageSpan[] imageSpanArr = juf.A07;
        if (imageSpanArr != null) {
            this.A0V = imageSpanArr;
            int length = imageSpanArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                Drawable drawable = this.A0V[i2].getDrawable();
                drawable.setCallback(this);
                drawable.setVisible(true, false);
            }
        }
        ClickableSpan[] clickableSpanArr2 = juf.A06;
        this.A0K = clickableSpanArr2;
        if (clickableSpanArr2 != null) {
            z = clickableSpanArr2.length > 0;
        }
        this.A0U = z;
        if (clickableSpanArr2 == null || clickableSpanArr2.length <= 0) {
            z2 = false;
        } else {
            z2 = true;
            if (Color.alpha(this.A04) == 0) {
            }
        }
        this.A0T = z2;
        if (z2) {
            this.A0S = Integer.valueOf(getFocusable());
            setFocusable(true);
        }
        String str = juf.A03.A0h;
        if (str != null) {
            setContentDescription(str);
        }
        if (this.A0A == null && (clickableSpanArr = this.A0K) != null) {
            int length2 = clickableSpanArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                if (clickableSpanArr[i3] instanceof C66H) {
                    this.A0A = AnonymousClass001.A09();
                    break;
                }
                i3++;
            }
        }
        CharSequence charSequence2 = this.A0F;
        if (0 < (!(charSequence2 instanceof Spanned) ? new InterfaceC44132Krc[0] : (InterfaceC44132Krc[]) ((Spanned) charSequence2).getSpans(0, charSequence2.length(), InterfaceC44132Krc.class)).length) {
            throw AnonymousClass001.A0R("startAnimationOnFirstDraw");
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        C36670HbJ c36670HbJ = this.A0a;
        return (c36670HbJ != null && c36670HbJ.A0o(motionEvent)) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AccessibilityManager accessibilityManager;
        C36670HbJ c36670HbJ = this.A0a;
        return (c36670HbJ != null && this.A0K.length > 0 && ((Boolean.getBoolean(C18M.A00(461)) || ((accessibilityManager = this.A0Z) != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled())) && c36670HbJ.A0n(keyEvent))) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int iSave;
        boolean z;
        super.draw(canvas);
        if (this.A0B != null) {
            if (this.A01 == 0.0f && this.A02 == 0.0f && getPaddingTop() == 0 && getPaddingLeft() == 0) {
                z = false;
                iSave = 0;
            } else {
                iSave = canvas.save();
                canvas.translate(this.A01, this.A02);
                canvas.translate(getPaddingLeft(), getPaddingTop());
                z = true;
            }
            CharSequence charSequence = this.A0F;
            InterfaceC44133Krd[] interfaceC44133KrdArr = !(charSequence instanceof Spanned) ? new InterfaceC44133Krd[0] : (InterfaceC44133Krd[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), InterfaceC44133Krd.class);
            int length = interfaceC44133KrdArr.length;
            if (length == 0) {
                A07(canvas, this);
            } else {
                InterfaceC44334Kuu kgo = new KGO(this);
                CharSequence charSequence2 = this.A0F;
                if (charSequence2 instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence2;
                    while (true) {
                        length--;
                        InterfaceC44334Kuu interfaceC44334Kuu = kgo;
                        if (length < 0) {
                            break;
                        }
                        InterfaceC44133Krd interfaceC44133Krd = interfaceC44133KrdArr[length];
                        spanned.getSpanStart(interfaceC44133Krd);
                        spanned.getSpanEnd(interfaceC44133Krd);
                        kgo = new KGP(interfaceC44334Kuu, interfaceC44133Krd, this);
                    }
                    kgo.APO(canvas);
                }
            }
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        int colorForState;
        super.drawableStateChanged();
        ColorStateList colorStateList = this.A0P;
        if (colorStateList == null || !colorStateList.isStateful() || this.A0B == null || this.A0B.getPaint().getColor() == (colorForState = this.A0P.getColorForState(getDrawableState(), this.A0P.getDefaultColor()))) {
            return;
        }
        this.A0B.getPaint().setColor(colorForState);
        invalidate();
    }

    public CharSequence getText() {
        return this.A0F;
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        int iA00;
        int iA06 = C0DX.A06(-510871704);
        if (this.A0T && !z && (iA00 = A00()) != -1) {
            ClickableSpan clickableSpan = this.A0K[iA00];
            if (clickableSpan instanceof AbstractC37168Hjm) {
                ((AbstractC37168Hjm) clickableSpan).A02 = false;
            }
            A05(0, 0, this.A05);
        }
        super.onFocusChanged(z, i, rect);
        C36670HbJ c36670HbJ = this.A0a;
        if (c36670HbJ != null && this.A0K.length > 0) {
            c36670HbJ.A0l(z, i, rect);
        }
        C0DX.A0C(1223856925, iA06);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        if (this.A0T) {
            if (i == 21 || i == 22 || i == 19 || i == 20) {
                z = true;
            } else {
                z = false;
                if (i == 23 || i == 66 || i == 62 || i == 160) {
                }
            }
            if (keyEvent.hasNoModifiers()) {
                int iA00 = A00();
                if (iA00 == -1) {
                    return super.onKeyDown(i, keyEvent);
                }
                ClickableSpan clickableSpan = this.A0K[iA00];
                if (z) {
                    int repeatCount = iA00 + (((i == 22 || i == 20) ? 1 : -1) * (keyEvent.getRepeatCount() + 1));
                    if (repeatCount >= 0) {
                        ClickableSpan[] clickableSpanArr = this.A0K;
                        if (repeatCount < clickableSpanArr.length) {
                            ClickableSpan clickableSpan2 = clickableSpanArr[repeatCount];
                            if (clickableSpan instanceof AbstractC37168Hjm) {
                                ((AbstractC37168Hjm) clickableSpan).A02 = false;
                            }
                            if (clickableSpan2 instanceof AbstractC37168Hjm) {
                                ((AbstractC37168Hjm) clickableSpan2).A02 = true;
                            }
                            Spanned spanned = (Spanned) this.A0F;
                            A05(spanned.getSpanStart(clickableSpan2), spanned.getSpanEnd(clickableSpan2), this.A04);
                            return true;
                        }
                    }
                }
                if ((i == 23 || i == 66 || i == 62 || i == 160) && keyEvent.getRepeatCount() == 0) {
                    if (clickableSpan instanceof AbstractC37168Hjm) {
                        ((AbstractC37168Hjm) clickableSpan).A02 = false;
                    }
                    A05(0, 0, this.A05);
                    clickableSpan.onClick(this);
                    return true;
                }
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x006d, code lost:
    
        if (r6.hasModifiers(1) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0063  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean z;
        ClickableSpan clickableSpan;
        if (this.A0T && this.A07 == 0 && this.A06 == 0) {
            if (i == 21 || i == 22 || i == 19) {
                z = true;
                if (!z || i == 61) {
                    if (!z && keyEvent.hasNoModifiers()) {
                        if (i != 22 && i != 20) {
                            if (i != 21 && i != 19) {
                            }
                            ClickableSpan[] clickableSpanArr = this.A0K;
                            clickableSpan = clickableSpanArr[clickableSpanArr.length - 1];
                            if (clickableSpan != null) {
                            }
                        }
                        clickableSpan = this.A0K[0];
                        if (clickableSpan != null) {
                        }
                    } else if (i == 61) {
                        if (!keyEvent.hasNoModifiers()) {
                        }
                        clickableSpan = this.A0K[0];
                        if (clickableSpan != null) {
                            if (clickableSpan instanceof AbstractC37168Hjm) {
                                ((AbstractC37168Hjm) clickableSpan).A02 = true;
                            }
                            Spanned spanned = (Spanned) this.A0F;
                            A05(spanned.getSpanStart(clickableSpan), spanned.getSpanEnd(clickableSpan), this.A04);
                            return true;
                        }
                    }
                }
            } else {
                z = false;
                if (i == 20) {
                }
                if (!z) {
                    if (!z) {
                        if (i == 61) {
                        }
                    }
                }
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C66H c66h;
        Handler handler;
        int i;
        InterfaceC44335Kuv interfaceC44335Kuv;
        int iA05 = C0DX.A05(-1766223610);
        if (this.A0U) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 2 && !this.A0I && this.A0D != null) {
                Rect rect = this.A0X;
                rect.setEmpty();
                getHitRect(rect);
                if (C18P.A1R(rect, motionEvent)) {
                    ClickableSpan clickableSpanA02 = A02(AbstractC36435HSq.A0K(motionEvent) - rect.left, AbstractC36435HSq.A0L(motionEvent) - rect.top);
                    RunnableC43073KWv runnableC43073KWv = this.A0D;
                    if (runnableC43073KWv != null && runnableC43073KWv.A00 != clickableSpanA02) {
                        A04();
                    }
                }
            }
            boolean z = this.A0I;
            ClickableSpan clickableSpan = this.A0R;
            zOnTouchEvent = true;
            if (actionMasked == 1) {
                A04();
                A05(0, 0, this.A05);
                if (!z && clickableSpan != null) {
                    sendAccessibilityEvent(1);
                    InterfaceC44461Kx3 interfaceC44461Kx3 = this.A0C;
                    if (interfaceC44461Kx3 == null || !interfaceC44461Kx3.Bup(clickableSpan, this)) {
                        clickableSpan.onClick(this);
                    }
                }
            } else {
                if (actionMasked == 0) {
                    ClickableSpan clickableSpanA022 = A02(AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
                    this.A0R = clickableSpanA022;
                    if (clickableSpanA022 == null) {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                        i = 1041940516;
                    } else {
                        if ((clickableSpanA022 instanceof C66H) && (c66h = (C66H) clickableSpanA022) != null && (handler = this.A0A) != null) {
                            RunnableC43073KWv runnableC43073KWv2 = new RunnableC43073KWv(this, c66h, this);
                            this.A0D = runnableC43073KWv2;
                            handler.postDelayed(runnableC43073KWv2, ViewConfiguration.getLongPressTimeout());
                        }
                        ClickableSpan clickableSpan2 = this.A0R;
                        Spanned spanned = (Spanned) this.A0F;
                        A05(spanned.getSpanStart(clickableSpan2), spanned.getSpanEnd(clickableSpan2), this.A03);
                        clickableSpan = this.A0R;
                    }
                } else if (actionMasked == 3) {
                    A05(0, 0, this.A05);
                    A04();
                }
                interfaceC44335Kuv = this.A0E;
                if (interfaceC44335Kuv != null) {
                    interfaceC44335Kuv.CaT(clickableSpan, motionEvent, this);
                }
                if (clickableSpan != null) {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                    i = -418670402;
                } else {
                    i = -1360532451;
                }
            }
            this.A0R = null;
            interfaceC44335Kuv = this.A0E;
            if (interfaceC44335Kuv != null) {
            }
            if (clickableSpan != null) {
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = -819567802;
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public void setAccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
        C0U5 c0u5A01;
        super.setAccessibilityDelegate(accessibilityDelegate);
        C36670HbJ c36670HbJ = this.A0a;
        if (c36670HbJ == null || this.A0H || (c0u5A01 = C0AH.A01(this)) == c36670HbJ) {
            return;
        }
        c36670HbJ.A00 = c0u5A01;
        this.A0H = true;
        C0AH.A0B(this, c36670HbJ);
        this.A0H = false;
    }
}
