package com.facebook.drawingview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.facebook.drawingview.model.DrawLine;
import com.facebook.drawingview.model.DrawPoint;
import com.facebook.drawingview.model.DrawQuad;
import com.facebook.drawingview.model.Stroke;
import com.facebook.orca.R$color.C01872;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36441HSw;
import p000X.AbstractC43441vY;
import p000X.AbstractC879047q;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2D2;
import p000X.C4KU;
import p000X.ECK;
import p000X.InterfaceC44548KyU;
import p000X.KUF;
import p000X.LGT;
import p000X.RunnableC42916KQu;
import p000X.RunnableC42917KQv;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC36744HcY;

/* loaded from: classes8.dex */
public final class DrawingView extends View {
    public static final LGT A0V = new LGT(2);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public int A07;
    public Bitmap A08;
    public Canvas A09;
    public PorterDuff.Mode A0A;
    public VelocityTracker A0B;
    public C2D2 A0C;
    public C2D2 A0D;
    public InterfaceC44548KyU A0E;
    public Stroke A0F;
    public C4KU A0G;
    public LinkedList A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public int A0L;
    public int A0M;
    public Integer A0N;
    public final float A0O;
    public final Paint A0P;
    public final Runnable A0Q;
    public final Runnable A0R;
    public final Runnable A0S;
    public final Queue A0T;
    public final Paint A0U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A0P = paintA0U;
        this.A0A = PorterDuff.Mode.SRC_OVER;
        this.A0H = C18N.A11();
        this.A0T = C18N.A11();
        this.A0O = AbstractC36437HSs.A08(context);
        this.A0Q = new KUF(context, this);
        this.A0S = new RunnableC42917KQv(this);
        this.A0R = new RunnableC42916KQu(this);
        this.A0K = true;
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A0a);
        this.A02 = typedArrayA0H.getDimension(1, 12.0f);
        this.A05 = AbstractC36437HSs.A0A(context, typedArrayA0H, C01872._name_removed__res_0x7f1802a5, 0);
        typedArrayA0H.recycle();
        paintA0U.setAntiAlias(true);
        AbstractC36437HSs.A17(this.A05, paintA0U);
        paintA0U.setStrokeJoin(Paint.Join.ROUND);
        paintA0U.setStrokeWidth(this.A02);
        paintA0U.setStrokeCap(Paint.Cap.ROUND);
        AbstractC36437HSs.A1E(paintA0U, this.A0A);
        Paint paintA0V = AbstractC36435HSq.A0V(4);
        this.A0U = paintA0V;
        paintA0V.setAntiAlias(true);
        paintA0V.setFilterBitmap(true);
    }

    public static final Canvas A00(DrawingView drawingView) {
        C2D2 c2d2;
        if (drawingView.A09 == null || ((c2d2 = drawingView.A0C) != null && !c2d2.A0A())) {
            drawingView.A01();
        }
        return drawingView.A09;
    }

    private final void A01() {
        boolean z;
        int i;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.A08;
        if (bitmap != null) {
            bitmap.recycle();
            z = true;
        } else {
            z = false;
        }
        int i2 = this.A0M;
        if (i2 == 0 || (i = this.A0L) == 0) {
            return;
        }
        try {
            C4KU c4ku = this.A0G;
            if (c4ku != null) {
                C2D2 c2d2A03 = c4ku.A03(i2, i);
                this.A0C = c2d2A03;
                C24750yX.A0F(c2d2A03);
                bitmapCreateBitmap = AbstractC22357AkI.A0C(c2d2A03);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
            }
            this.A08 = bitmapCreateBitmap;
            C24750yX.A0F(bitmapCreateBitmap);
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            this.A09 = canvasA0S;
            canvasA0S.drawColor(0, PorterDuff.Mode.CLEAR);
        } catch (OutOfMemoryError unused) {
            InterfaceC44548KyU interfaceC44548KyU = this.A0E;
            if (interfaceC44548KyU != null) {
                interfaceC44548KyU.CIo(this.A0M, this.A0L, z);
            }
        }
    }

    private final void A02(float f, float f2, float f3, float f4) {
        if (A00(this) != null) {
            float f5 = this.A03;
            float f6 = this.A04;
            float f7 = this.A02;
            int i = this.A05;
            PorterDuff.Mode mode = this.A0A;
            DrawQuad drawQuad = new DrawQuad();
            drawQuad.f3521mX = f3;
            drawQuad.f3522mY = f4;
            drawQuad.mStrokeWidth = f7;
            drawQuad.mColour = i;
            drawQuad.mXfermode = mode;
            drawQuad.mPreviousX = f5;
            drawQuad.mPreviousY = f6;
            drawQuad.mControlX = f;
            drawQuad.mControlY = f2;
            Stroke stroke = this.A0F;
            if (stroke == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC36441HSw.A0Z(this, drawQuad, stroke, f3, f4);
        }
    }

    public static final void A03(DrawingView drawingView) {
        if (A00(drawingView) != null) {
            LinkedList linkedList = drawingView.A0H;
            C24750yX.A0F(linkedList);
            Iterator it = linkedList.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0C(next);
                Iterator it2 = ((Stroke) next).mDrawPoints.iterator();
                C24750yX.A0C(it2);
                while (it2.hasNext()) {
                    DrawPoint drawPoint = (DrawPoint) it2.next();
                    Paint paint = drawingView.A0P;
                    Canvas canvasA00 = A00(drawingView);
                    C24750yX.A0F(canvasA00);
                    drawPoint.A00(canvasA00, paint, drawingView);
                }
            }
        }
    }

    public static final void A04(DrawingView drawingView, Integer num) {
        Runnable runnable;
        if (num != drawingView.A0N) {
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    drawingView.removeCallbacks(drawingView.A0Q);
                    drawingView.removeCallbacks(drawingView.A0S);
                    runnable = drawingView.A0R;
                } else if (iIntValue == 2) {
                    drawingView.removeCallbacks(drawingView.A0Q);
                    drawingView.removeCallbacks(drawingView.A0R);
                    runnable = drawingView.A0S;
                } else if (iIntValue != 3) {
                    drawingView.removeCallbacks(drawingView.A0Q);
                } else {
                    drawingView.A0I = false;
                    drawingView.A0J = true;
                }
                drawingView.postDelayed(runnable, 50L);
            }
            drawingView.A0N = num;
        }
    }

    public final float getStrokeWidth() {
        return this.A02;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        C24750yX.A0G(canvas, 0);
        LinkedList linkedList = this.A0H;
        C24750yX.A0F(linkedList);
        if (linkedList.isEmpty() || (bitmap = this.A08) == null || bitmap.isRecycled()) {
            return;
        }
        Bitmap bitmap2 = this.A08;
        C24750yX.A0F(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, this.A0U);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i;
        C24750yX.A0G(motionEvent, 0);
        if (!AbstractC879047q.A00(getContext())) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked != 9) {
                i = actionMasked == 10 ? 1 : 2;
            } else {
                motionEvent.setAction(0);
            }
            return onTouchEvent(motionEvent);
        }
        motionEvent.setAction(i);
        return onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable("DrawingView_super_state_key"));
            this.A02 = bundle.getFloat("stroke_width_key");
            this.A05 = bundle.getInt("stroke_color_key");
            PorterDuff.Mode mode = (PorterDuff.Mode) A0V.get(bundle.getString("strokes_xfermode_key"));
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_OVER;
            }
            this.A0A = mode;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("strokes_key");
            if (parcelableArrayList != null) {
                LinkedList linkedList = this.A0H;
                C24750yX.A0F(linkedList);
                linkedList.addAll(parcelableArrayList);
            }
            LinkedList linkedList2 = this.A0H;
            C24750yX.A0F(linkedList2);
            if (linkedList2.isEmpty()) {
                return;
            }
            this.A0M = bundle.getInt("bitmap_width");
            this.A0L = bundle.getInt("bitmap_height");
            if (this.A08 == null) {
                A01();
            }
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(this, 4));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("DrawingView_super_state_key", parcelableOnSaveInstanceState);
        bundleA0G.putFloat("stroke_width_key", this.A02);
        bundleA0G.putInt("stroke_color_key", this.A05);
        bundleA0G.putInt("bitmap_width", this.A0M);
        bundleA0G.putInt("bitmap_height", this.A0L);
        bundleA0G.putString("strokes_xfermode_key", this.A0A.name());
        if (this.A0K) {
            bundleA0G.putParcelableArrayList("strokes_key", AnonymousClass001.A0v(this.A0H));
        }
        return bundleA0G;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = C0DX.A06(-860786481);
        if (i == 0 || i2 == 0) {
            i5 = 177898903;
        } else {
            int iA0D = AbstractC36435HSq.A0D(i, i3);
            int iA0D2 = AbstractC36435HSq.A0D(i2, i4);
            if (iA0D > 1 || iA0D2 > 1) {
                this.A0L = i2;
                this.A0M = i;
                A01();
                A03(this);
            }
            i5 = -86275804;
        }
        C0DX.A0C(i5, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015c A[LOOP:1: B:82:0x015a->B:83:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int i;
        Integer num;
        int historySize;
        int i2;
        int iA05 = C0DX.A05(-63071212);
        C24750yX.A0G(motionEvent, 0);
        if (!isEnabled()) {
            i2 = -2067785347;
        } else if (this.A0A == PorterDuff.Mode.CLEAR) {
            LinkedList linkedList = this.A0H;
            C24750yX.A0F(linkedList);
            if (!linkedList.isEmpty()) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                VelocityTracker velocityTrackerObtain = this.A0B;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.A0B = velocityTrackerObtain;
                }
                C24750yX.A0F(velocityTrackerObtain);
                velocityTrackerObtain.addMovement(motionEvent);
                AbstractC36439HSu.A19(this);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.A0I = false;
                    this.A00 = x;
                    this.A01 = y;
                    LinkedList linkedListA11 = C18N.A11();
                    Stroke stroke = new Stroke();
                    stroke.mIsCancelled = false;
                    stroke.mDrawPoints = linkedListA11;
                    this.A0F = stroke;
                    LinkedList linkedList2 = this.A0H;
                    C24750yX.A0F(linkedList2);
                    Stroke stroke2 = this.A0F;
                    C24750yX.A0F(stroke2);
                    linkedList2.add(stroke2);
                    this.A03 = x;
                    this.A04 = y;
                    if (A00(this) != null) {
                        float f = this.A02;
                        int i3 = this.A05;
                        PorterDuff.Mode mode = this.A0A;
                        DrawPoint drawPoint = new DrawPoint();
                        drawPoint.f3521mX = x;
                        drawPoint.f3522mY = y;
                        drawPoint.mStrokeWidth = f;
                        drawPoint.mColour = i3;
                        drawPoint.mXfermode = mode;
                        Stroke stroke3 = this.A0F;
                        if (stroke3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC36441HSw.A0Z(this, drawPoint, stroke3, x, y);
                    }
                    A04(this, C0RG.A00);
                    InterfaceC44548KyU interfaceC44548KyU = this.A0E;
                    if (interfaceC44548KyU != null) {
                        interfaceC44548KyU.CaV();
                    }
                } else if (actionMasked == 1) {
                    A04(this, C0RG.A0Y);
                    if (A00(this) != null) {
                        float f2 = this.A03;
                        float f3 = this.A04;
                        float f4 = this.A02;
                        int i4 = this.A05;
                        PorterDuff.Mode mode2 = this.A0A;
                        DrawLine drawLine = new DrawLine();
                        drawLine.f3521mX = x;
                        drawLine.f3522mY = y;
                        drawLine.mStrokeWidth = f4;
                        drawLine.mColour = i4;
                        drawLine.mXfermode = mode2;
                        drawLine.mPreviousX = f2;
                        drawLine.mPreviousY = f3;
                        Stroke stroke4 = this.A0F;
                        if (stroke4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC36441HSw.A0Z(this, drawLine, stroke4, x, y);
                    }
                    VelocityTracker velocityTracker2 = this.A0B;
                    C24750yX.A0F(velocityTracker2);
                    velocityTracker2.recycle();
                    this.A0B = null;
                    InterfaceC44548KyU interfaceC44548KyU2 = this.A0E;
                    if (interfaceC44548KyU2 != null) {
                        interfaceC44548KyU2.Cak();
                    }
                } else if (actionMasked == 2) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    int i5 = 1;
                    boolean z = false;
                    if (this.A0J) {
                        this.A00 = y2;
                        this.A0J = false;
                    } else {
                        if (!this.A0I) {
                            if (Math.sqrt(Math.pow(this.A00 - x2, 2.0d) + Math.pow(y2 - this.A01, 2.0d)) > this.A0O) {
                                z = true;
                            }
                        }
                        velocityTracker = this.A0B;
                        if (velocityTracker != null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        VelocityTracker velocityTracker3 = this.A0B;
                        C24750yX.A0F(velocityTracker3);
                        float xVelocity = velocityTracker3.getXVelocity();
                        VelocityTracker velocityTracker4 = this.A0B;
                        C24750yX.A0F(velocityTracker4);
                        float yVelocity = velocityTracker4.getYVelocity();
                        if (xVelocity > 0.0f) {
                            i = 1;
                        } else {
                            i = 0;
                            if (xVelocity < 0.0f) {
                                i = -1;
                            }
                        }
                        if (yVelocity <= 0.0f) {
                            i5 = 0;
                            if (yVelocity < 0.0f) {
                                i5 = -1;
                            }
                        }
                        if ((this.A0I && this.A06 != i && Math.abs(xVelocity) > 100.0f) || (this.A07 != i5 && Math.abs(yVelocity) > 100.0f)) {
                            while (true) {
                                Queue queue = this.A0T;
                                if (queue.size() < 3) {
                                    queue.offer(MotionEvent.obtain(motionEvent));
                                    break;
                                }
                                Object objPoll = queue.poll();
                                if (objPoll == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ((MotionEvent) objPoll).recycle();
                            }
                        }
                        Queue queue2 = this.A0T;
                        if (queue2.isEmpty()) {
                            if (200.0f > Math.abs(xVelocity) && 200.0f > Math.abs(yVelocity)) {
                                Runnable runnable = this.A0Q;
                                removeCallbacks(runnable);
                                postDelayed(runnable, 50L);
                            } else if (this.A0I) {
                                removeCallbacks(this.A0Q);
                                num = C0RG.A01;
                                A04(this, num);
                            }
                            this.A06 = i;
                            this.A07 = i5;
                            historySize = motionEvent.getHistorySize();
                            for (int i6 = 0; i6 < historySize; i6++) {
                                float historicalX = motionEvent.getHistoricalX(i6);
                                float historicalY = motionEvent.getHistoricalY(i6);
                                float f5 = this.A03;
                                float f6 = this.A04;
                                A02(f5, f6, (historicalX + f5) / 2.0f, (historicalY + f6) / 2.0f);
                            }
                            float f7 = this.A03;
                            float f8 = this.A04;
                            A02(f7, f8, (x + f7) / 2.0f, (y + f8) / 2.0f);
                        } else {
                            if (queue2.peek() == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (SystemClock.uptimeMillis() - ((InputEvent) r0).getEventTime() < 375.0f && queue2.size() == 3) {
                                num = C0RG.A0C;
                            }
                            A04(this, num);
                            this.A06 = i;
                            this.A07 = i5;
                            historySize = motionEvent.getHistorySize();
                            while (i6 < historySize) {
                            }
                            float f72 = this.A03;
                            float f82 = this.A04;
                            A02(f72, f82, (x + f72) / 2.0f, (y + f82) / 2.0f);
                        }
                    }
                    this.A0I = z;
                    velocityTracker = this.A0B;
                    if (velocityTracker != null) {
                    }
                } else if (actionMasked != 3) {
                    i2 = 457279799;
                } else {
                    Stroke stroke5 = this.A0F;
                    if (stroke5 != null) {
                        stroke5.mIsCancelled = true;
                    }
                    InterfaceC44548KyU interfaceC44548KyU3 = this.A0E;
                    if (interfaceC44548KyU3 != null) {
                        interfaceC44548KyU3.CaU();
                    }
                    VelocityTracker velocityTracker5 = this.A0B;
                    C24750yX.A0F(velocityTracker5);
                    velocityTracker5.recycle();
                    this.A0B = null;
                }
                C0DX.A0B(2042479859, iA05);
                return true;
            }
            i2 = -919069401;
        }
        C0DX.A0B(i2, iA05);
        return false;
    }

    public final void setStrokeWidth(float f) {
        this.A02 = f;
        this.A0P.setStrokeWidth(f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawingView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ DrawingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
