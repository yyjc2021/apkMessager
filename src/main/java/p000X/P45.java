package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import com.facebook.orca.R$dimen.C01882;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P45 extends C36585HZv implements GestureDetector.OnGestureListener, InterfaceC55617Rle, ScaleGestureDetector.OnScaleGestureListener {
    public float A00;
    public View A01;
    public boolean A02;
    public float A03;
    public float A04;
    public float A05;
    public final Set A06;
    public final float A07;
    public final float A08;
    public final GestureDetector A09;
    public final ScaleGestureDetector A0A;
    public final C52728PsM A0B;

    public P45(Context context, float f, float f2) {
        super(context);
        this.A08 = f;
        this.A07 = f2;
        this.A06 = AbstractC165607oQ.A1B();
        this.A09 = new GestureDetector(context, this);
        this.A03 = Float.NaN;
        this.A04 = Float.NaN;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, this);
        scaleGestureDetector.setQuickScaleEnabled(false);
        scaleGestureDetector.setStylusScaleEnabled(false);
        this.A0A = scaleGestureDetector;
        this.A05 = Float.NaN;
        C52728PsM c52728PsM = new C52728PsM();
        c52728PsM.A0D = context;
        c52728PsM.A0E = this;
        Resources resources = context.getResources();
        c52728PsM.A0B = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
        c52728PsM.A09 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c52728PsM;
        this.A00 = Float.NaN;
    }

    @Override // p000X.InterfaceC55617Rle
    public void CR7() {
        View view = this.A01;
        if (view != null) {
            Iterator it = this.A06.iterator();
            while (it.hasNext()) {
                D2Z.A00(view, (D2Z) it.next(), new L9C(view, 2), 44);
            }
            this.A00 = Float.NaN;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0292 A[PHI: r0
      0x0292: PHI (r0v55 boolean) = (r0v54 boolean), (r0v76 boolean) binds: [B:307:0x027f, B:311:0x028a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0356  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View childAt;
        boolean z;
        boolean z2;
        boolean z3;
        int actionIndex;
        int pointerCount;
        int i;
        int pointerCount2;
        boolean zA1S;
        int i2;
        int i3;
        float x;
        float y;
        boolean z4;
        View view;
        int iSignum;
        int i4;
        C24750yX.A0G(motionEvent, 0);
        boolean z5 = this.A02;
        int actionMasked = motionEvent.getActionMasked();
        View view2 = null;
        if (actionMasked == 0) {
            int childCount = getChildCount();
            while (true) {
                childCount--;
                if (-1 >= childCount) {
                    break;
                }
                childAt = getChildAt(childCount);
                PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
                C24750yX.A0F(childAt);
                float left = pointFA0P.x - childAt.getLeft();
                float top = pointFA0P.y - childAt.getTop();
                Rect rectA0Y = AbstractC36435HSq.A0Y();
                childAt.getDrawingRect(rectA0Y);
                RectF rectF = new RectF(rectA0Y);
                childAt.getMatrix().mapRect(rectF);
                if (left >= rectF.left && left <= rectF.right && top >= rectF.top && top <= rectF.bottom) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    if (!childAt.isLaidOut()) {
                        throw AnonymousClass001.A0P("View needs to be laid out before calling drawToBitmap()");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt.getWidth(), childAt.getHeight(), config);
                    Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
                    canvasA0S.translate(-childAt.getScrollX(), -childAt.getScrollY());
                    childAt.draw(canvasA0S);
                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                    if (!childAt.getMatrix().invert(matrixA0T)) {
                        break;
                    }
                    float[] fArr = {left, top};
                    matrixA0T.mapPoints(fArr);
                    if (bitmapCreateBitmap.getPixel(AbstractC066207a.A02((int) fArr[0], 0, bitmapCreateBitmap.getWidth() - 1), AbstractC066207a.A02((int) fArr[1], 0, bitmapCreateBitmap.getHeight() - 1)) != 0) {
                        break;
                    }
                }
            }
            bringChildToFront(childAt);
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            view2 = childAt;
            this.A01 = view2;
        } else if (actionMasked == 1 || actionMasked == 3) {
            View view3 = this.A01;
            if (view3 != null) {
                Iterator it = this.A06.iterator();
                while (it.hasNext()) {
                    D2Z.A00(view3, (D2Z) it.next(), new U27(4, motionEvent.getX(), motionEvent.getY()), 41);
                }
            }
            this.A01 = null;
            this.A02 = false;
            this.A03 = Float.NaN;
            this.A04 = Float.NaN;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
        }
        this.A09.onTouchEvent(motionEvent);
        this.A0A.onTouchEvent(motionEvent);
        C52728PsM c52728PsM = this.A0B;
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 != 1 && actionMasked2 != 3) {
            z = false;
            if (actionMasked2 != 0) {
                if (actionMasked2 == 0 || actionMasked2 == 6) {
                    z2 = true;
                    if (actionMasked2 != 6) {
                        z3 = true;
                        actionIndex = motionEvent.getActionIndex();
                    } else {
                        z3 = false;
                        actionIndex = -1;
                    }
                    pointerCount = motionEvent.getPointerCount();
                    int i5 = pointerCount;
                    if (z3) {
                        i5 = pointerCount - 1;
                    }
                    float x2 = 0.0f;
                    float y2 = 0.0f;
                    for (i = 0; i < pointerCount; i++) {
                        if (actionIndex != i) {
                            x2 += motionEvent.getX(i);
                            y2 += motionEvent.getY(i);
                        }
                    }
                    float f = i5;
                    float f2 = x2 / f;
                    float f3 = y2 / f;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    pointerCount2 = motionEvent.getPointerCount();
                    zA1S = C18O.A1S(((jUptimeMillis - c52728PsM.A0C) > 128L ? 1 : ((jUptimeMillis - c52728PsM.A0C) == 128L ? 0 : -1)));
                    float f4 = 0.0f;
                    int i6 = 0;
                    for (i2 = 0; i2 < pointerCount2; i2++) {
                        boolean zIsNaN = Float.isNaN(c52728PsM.A06);
                        int historySize = motionEvent.getHistorySize();
                        int i7 = historySize + 1;
                        int i8 = 0;
                        while (i8 < i7) {
                            float historicalTouchMajor = i8 < historySize ? motionEvent.getHistoricalTouchMajor(i2, i8) : motionEvent.getTouchMajor(i2);
                            float f5 = c52728PsM.A0B;
                            if (historicalTouchMajor < f5) {
                                historicalTouchMajor = f5;
                            }
                            f4 += historicalTouchMajor;
                            float f6 = c52728PsM.A08;
                            if (Float.isNaN(f6) || historicalTouchMajor > f6) {
                                c52728PsM.A08 = historicalTouchMajor;
                            }
                            float f7 = c52728PsM.A07;
                            if (Float.isNaN(f7) || historicalTouchMajor < f7) {
                                c52728PsM.A07 = historicalTouchMajor;
                            }
                            if (!zIsNaN && ((iSignum = (int) Math.signum(historicalTouchMajor - c52728PsM.A06)) != (i4 = c52728PsM.A0A) || (iSignum == 0 && i4 == 0))) {
                                c52728PsM.A0A = iSignum;
                                c52728PsM.A0C = i8 < historySize ? motionEvent.getHistoricalEventTime(i8) : motionEvent.getEventTime();
                                zA1S = false;
                            }
                            i8++;
                        }
                        i6 += i7;
                    }
                    float f8 = f4 / i6;
                    if (zA1S) {
                        float f9 = c52728PsM.A08;
                        float f10 = c52728PsM.A07;
                        float f11 = ((f9 + f10) + f8) / 3.0f;
                        c52728PsM.A08 = (f9 + f11) / 2.0f;
                        c52728PsM.A07 = (f10 + f11) / 2.0f;
                        c52728PsM.A06 = f11;
                        c52728PsM.A0A = 0;
                        c52728PsM.A0C = motionEvent.getEventTime();
                    }
                    float fA01 = 0.0f;
                    float fA012 = 0.0f;
                    for (i3 = 0; i3 < pointerCount; i3++) {
                        if (actionIndex != i3) {
                            float f12 = c52728PsM.A06 / 2.0f;
                            fA01 += AbstractC165607oQ.A01(motionEvent.getX(i3), f2) + f12;
                            fA012 += AbstractC165607oQ.A01(motionEvent.getY(i3), f3) + f12;
                        }
                    }
                    float f13 = fA01 / f;
                    float f14 = fA012 / f;
                    if (pointerCount <= 1) {
                        x = motionEvent.getX(1) - motionEvent.getX(0);
                        y = motionEvent.getY(1) - motionEvent.getY(0);
                    } else {
                        x = 0.0f;
                        y = 0.0f;
                    }
                    float f15 = f13 * 2.0f;
                    float f16 = f14 * 2.0f;
                    float fSqrt = (float) Math.sqrt((f15 * f15) + (f16 * f16));
                    z4 = c52728PsM.A0F;
                    boolean z6 = z4;
                    if (z4) {
                        if (fSqrt < c52728PsM.A09 || z2) {
                            c52728PsM.A0E.CR7();
                            c52728PsM.A0F = false;
                            z6 = false;
                            if (z2) {
                            }
                        }
                        if (!z6) {
                            c52728PsM.A00 = x;
                            c52728PsM.A04 = x;
                            c52728PsM.A01 = y;
                            c52728PsM.A05 = y;
                            P45 p45 = (P45) c52728PsM.A0E;
                            view = p45.A01;
                            if (view != null) {
                            }
                            c52728PsM.A0F = z6;
                        }
                        if (actionMasked2 == 2) {
                        }
                    } else {
                        if (z2) {
                            c52728PsM.A00 = x;
                            c52728PsM.A04 = x;
                            c52728PsM.A02 = x;
                            c52728PsM.A01 = y;
                            c52728PsM.A05 = y;
                            c52728PsM.A03 = y;
                        }
                        if (!z6 && fSqrt >= c52728PsM.A09 && (z4 || Math.abs(AbstractC36439HSu.A00(c52728PsM.A03, c52728PsM.A02, y, x)) > 3.0f)) {
                            c52728PsM.A00 = x;
                            c52728PsM.A04 = x;
                            c52728PsM.A01 = y;
                            c52728PsM.A05 = y;
                            P45 p452 = (P45) c52728PsM.A0E;
                            view = p452.A01;
                            if (view != null) {
                                z6 = false;
                            } else {
                                Iterator it2 = p452.A06.iterator();
                                while (it2.hasNext()) {
                                    D2Z.A00(view, (D2Z) it2.next(), new L9C(view, 1), 43);
                                }
                                z6 = true;
                            }
                            c52728PsM.A0F = z6;
                        }
                        if (actionMasked2 == 2) {
                            c52728PsM.A00 = x;
                            c52728PsM.A01 = y;
                            if (z6) {
                                P45 p453 = (P45) c52728PsM.A0E;
                                View view4 = p453.A01;
                                if (view4 != null) {
                                    p453.A02 = true;
                                    float rotation = p453.A00;
                                    if (Float.isNaN(rotation)) {
                                        rotation = view4.getRotation();
                                        p453.A00 = rotation;
                                    }
                                    float fA00 = (rotation - AbstractC36439HSu.A00(c52728PsM.A05, c52728PsM.A04, c52728PsM.A01, c52728PsM.A00)) % 360.0f;
                                    p453.A00 = fA00;
                                    view4.setRotation(fA00);
                                    Iterator it3 = p453.A06.iterator();
                                    while (it3.hasNext()) {
                                        D2Z.A00(view4, (D2Z) it3.next(), new L9C(view4, 0), 42);
                                    }
                                    c52728PsM.A04 = c52728PsM.A00;
                                    c52728PsM.A05 = c52728PsM.A01;
                                }
                            } else {
                                c52728PsM.A04 = c52728PsM.A00;
                                c52728PsM.A05 = c52728PsM.A01;
                            }
                        }
                    }
                } else {
                    z2 = false;
                    if (actionMasked2 == 5) {
                    }
                    if (actionMasked2 != 6) {
                    }
                    pointerCount = motionEvent.getPointerCount();
                    int i52 = pointerCount;
                    if (z3) {
                    }
                    float x22 = 0.0f;
                    float y22 = 0.0f;
                    while (i < pointerCount) {
                    }
                    float f17 = i52;
                    float f22 = x22 / f17;
                    float f32 = y22 / f17;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    pointerCount2 = motionEvent.getPointerCount();
                    zA1S = C18O.A1S(((jUptimeMillis2 - c52728PsM.A0C) > 128L ? 1 : ((jUptimeMillis2 - c52728PsM.A0C) == 128L ? 0 : -1)));
                    float f42 = 0.0f;
                    int i62 = 0;
                    while (i2 < pointerCount2) {
                    }
                    float f82 = f42 / i62;
                    if (zA1S) {
                    }
                    float fA013 = 0.0f;
                    float fA0122 = 0.0f;
                    while (i3 < pointerCount) {
                    }
                    float f132 = fA013 / f17;
                    float f142 = fA0122 / f17;
                    if (pointerCount <= 1) {
                    }
                    float f152 = f132 * 2.0f;
                    float f162 = f142 * 2.0f;
                    float fSqrt2 = (float) Math.sqrt((f152 * f152) + (f162 * f162));
                    z4 = c52728PsM.A0F;
                    boolean z62 = z4;
                    if (z4) {
                    }
                }
            }
            if (motionEvent.getActionMasked() == 1 || !z5) {
                boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (this.A01 != null && !zDispatchTouchEvent) {
                    return false;
                }
            }
            return true;
        }
        z = true;
        if (c52728PsM.A0F) {
            c52728PsM.A0E.CR7();
            c52728PsM.A0F = false;
        }
        if (z) {
            c52728PsM.A08 = Float.NaN;
            c52728PsM.A07 = Float.NaN;
            c52728PsM.A06 = Float.NaN;
            c52728PsM.A0A = 0;
            c52728PsM.A0C = 0L;
        }
        if (motionEvent.getActionMasked() == 1) {
            boolean zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
            if (this.A01 != null) {
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        View view = this.A01;
        if (view == null) {
            return false;
        }
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            D2Z.A00(view, (D2Z) it.next(), new U27(3, motionEvent.getX(), motionEvent.getY()), 40);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        C24750yX.A0G(scaleGestureDetector, 0);
        View view = this.A01;
        if (view == null) {
            return false;
        }
        this.A02 = true;
        float scaleX = this.A05;
        if (Float.isNaN(scaleX)) {
            scaleX = view.getScaleX();
            this.A05 = scaleX;
        }
        float scaleFactor = scaleX * scaleGestureDetector.getScaleFactor();
        this.A05 = scaleFactor;
        float fA01 = AbstractC066207a.A01(scaleFactor, this.A08, this.A07);
        this.A05 = fA01;
        view.setScaleX(fA01);
        view.setScaleY(this.A05);
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            D2Z.A00(view, (D2Z) it.next(), new L9C(view, 3), 45);
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        View view = this.A01;
        if (view == null) {
            return false;
        }
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            D2Z.A00(view, (D2Z) it.next(), new L9C(view, 4), 46);
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        View view = this.A01;
        if (view != null) {
            Iterator it = this.A06.iterator();
            while (it.hasNext()) {
                D2Z.A00(view, (D2Z) it.next(), new L9C(view, 5), 48);
            }
            this.A05 = Float.NaN;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        View view = this.A01;
        if (view == null) {
            return false;
        }
        this.A02 = true;
        if (Float.isNaN(this.A03)) {
            this.A03 = view.getTranslationX();
        }
        float translationY = this.A04;
        if (Float.isNaN(translationY)) {
            translationY = view.getTranslationY();
            this.A04 = translationY;
        }
        float f3 = this.A03 - f;
        this.A03 = f3;
        this.A04 = translationY - f2;
        view.setTranslationX(f3);
        view.setTranslationY(this.A04);
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            D2Z.A00(view, (D2Z) it.next(), new U27(2, motionEvent2.getX(), motionEvent2.getY()), 38);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
