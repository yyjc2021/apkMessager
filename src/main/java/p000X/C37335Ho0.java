package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.orca.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ho0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37335Ho0 extends ListView {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C37360Hoj A05;
    public KQN A06;
    public boolean A07;
    public boolean A08;
    public ViewOnTouchListenerC42256K0n A09;
    public boolean A0A;
    public final Rect A0B;

    public C37335Ho0(Context context, boolean z) {
        super(context, null, R.attr._name_removed__res_0x7f040334);
        this.A0B = AbstractC36435HSq.A0Y();
        this.A02 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A01 = 0;
        this.A0A = z;
        setCacheColorHint(0);
    }

    public int A00(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter != null) {
            if (dividerHeight <= 0 || divider == null) {
                dividerHeight = 0;
            }
            int count = adapter.getCount();
            View view = null;
            int i3 = 0;
            for (int i4 = 0; i4 < count; i4++) {
                int itemViewType = adapter.getItemViewType(i4);
                if (itemViewType != i3) {
                    view = null;
                    i3 = itemViewType;
                }
                view = adapter.getView(i4, view, this);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = generateDefaultLayoutParams();
                    view.setLayoutParams(layoutParams);
                }
                int i5 = layoutParams.height;
                view.measure(i, i5 > 0 ? AbstractC22355AkG.A00(i5) : View.MeasureSpec.makeMeasureSpec(0, 0));
                view.forceLayout();
                if (i4 > 0) {
                    measuredHeight += dividerHeight;
                }
                measuredHeight += view.getMeasuredHeight();
                if (measuredHeight >= i2) {
                    return i2;
                }
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r14 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(MotionEvent motionEvent, int i) {
        boolean z;
        boolean zA01;
        View viewA0F;
        ViewOnTouchListenerC42256K0n viewOnTouchListenerC42256K0n;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z = false;
        } else if (actionMasked == 2) {
            z = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex >= 0) {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View viewA0F2 = AbstractC36440HSv.A0F(this, iPointToPosition);
                float f = x;
                float f2 = y;
                this.A07 = true;
                drawableHotspotChanged(f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.A00;
                if (i2 != -1 && (viewA0F = AbstractC36440HSv.A0F(this, i2)) != null && viewA0F != viewA0F2 && viewA0F.isPressed()) {
                    viewA0F.setPressed(false);
                }
                this.A00 = iPointToPosition;
                viewA0F2.drawableHotspotChanged(f - viewA0F2.getLeft(), f2 - viewA0F2.getTop());
                if (!viewA0F2.isPressed()) {
                    viewA0F2.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z2 = false;
                if (selector != null) {
                    z2 = true;
                    selector.setVisible(false, false);
                }
                Rect rect = this.A0B;
                rect.set(viewA0F2.getLeft(), viewA0F2.getTop(), viewA0F2.getRight(), viewA0F2.getBottom());
                rect.left -= this.A02;
                rect.top -= this.A04;
                rect.right += this.A03;
                rect.bottom += this.A01;
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 33) {
                    Field field = JI7.A00;
                    if (field != null) {
                        try {
                            zA01 = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                    } else {
                        zA01 = false;
                    }
                    return z;
                }
                zA01 = AbstractC40997JaU.A01(this);
                if (viewA0F2.isEnabled() != zA01) {
                    boolean z3 = !zA01;
                    if (i3 >= 33) {
                        AbstractC40997JaU.A00(this, z3);
                    } else {
                        Field field2 = JI7.A00;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z3));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    refreshDrawableState();
                }
                if (z2) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null) {
                    selector2.setHotspot(f, f2);
                }
                C37360Hoj c37360Hoj = this.A05;
                if (c37360Hoj != null) {
                    c37360Hoj.A00 = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(viewA0F2, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z = true;
                viewOnTouchListenerC42256K0n = this.A09;
                if (viewOnTouchListenerC42256K0n == null) {
                    viewOnTouchListenerC42256K0n = new ViewOnTouchListenerC42256K0n();
                    viewOnTouchListenerC42256K0n.A05 = new C41628Jkj();
                    viewOnTouchListenerC42256K0n.A03 = new AccelerateInterpolator();
                    viewOnTouchListenerC42256K0n.A0F = new float[]{0.0f, 0.0f};
                    viewOnTouchListenerC42256K0n.A0C = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
                    viewOnTouchListenerC42256K0n.A0G = new float[]{0.0f, 0.0f};
                    viewOnTouchListenerC42256K0n.A0E = new float[]{0.0f, 0.0f};
                    viewOnTouchListenerC42256K0n.A0D = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
                    viewOnTouchListenerC42256K0n.A02 = this;
                    float f3 = AbstractC22356AkH.A0D().density;
                    float[] fArr = viewOnTouchListenerC42256K0n.A0D;
                    float f4 = ((int) ((1575.0f * f3) + 0.5f)) / 1000.0f;
                    fArr[0] = f4;
                    fArr[1] = f4;
                    float[] fArr2 = viewOnTouchListenerC42256K0n.A0E;
                    float f5 = ((int) ((f3 * 315.0f) + 0.5f)) / 1000.0f;
                    fArr2[0] = f5;
                    fArr2[1] = f5;
                    viewOnTouchListenerC42256K0n.A01 = 1;
                    float[] fArr3 = viewOnTouchListenerC42256K0n.A0C;
                    fArr3[0] = Float.MAX_VALUE;
                    fArr3[1] = Float.MAX_VALUE;
                    float[] fArr4 = viewOnTouchListenerC42256K0n.A0F;
                    fArr4[0] = 0.2f;
                    fArr4[1] = 0.2f;
                    float[] fArr5 = viewOnTouchListenerC42256K0n.A0G;
                    float f6 = 1.0f / 1000.0f;
                    fArr5[0] = f6;
                    fArr5[1] = f6;
                    viewOnTouchListenerC42256K0n.A00 = ViewOnTouchListenerC42256K0n.A0H;
                    C41628Jkj c41628Jkj = viewOnTouchListenerC42256K0n.A05;
                    c41628Jkj.A04 = 500;
                    c41628Jkj.A03 = 500;
                    viewOnTouchListenerC42256K0n.A04 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A09 = viewOnTouchListenerC42256K0n;
                }
                viewOnTouchListenerC42256K0n.A09 = true;
                viewOnTouchListenerC42256K0n.onTouch(this, motionEvent);
                return z;
            }
        } else {
            z = false;
        }
        this.A07 = false;
        setPressed(false);
        drawableStateChanged();
        View viewA0F3 = AbstractC36440HSv.A0F(this, this.A00);
        if (viewA0F3 != null) {
            viewA0F3.setPressed(false);
        }
        if (z) {
            viewOnTouchListenerC42256K0n = this.A09;
            if (viewOnTouchListenerC42256K0n == null) {
            }
            viewOnTouchListenerC42256K0n.A09 = true;
            viewOnTouchListenerC42256K0n.onTouch(this, motionEvent);
        } else {
            ViewOnTouchListenerC42256K0n viewOnTouchListenerC42256K0n2 = this.A09;
            if (viewOnTouchListenerC42256K0n2 != null) {
                if (viewOnTouchListenerC42256K0n2.A09) {
                    ViewOnTouchListenerC42256K0n.A01(viewOnTouchListenerC42256K0n2);
                }
                viewOnTouchListenerC42256K0n2.A09 = false;
                return z;
            }
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.A0B;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.A06 == null) {
            super.drawableStateChanged();
            C37360Hoj c37360Hoj = this.A05;
            if (c37360Hoj != null) {
                c37360Hoj.A00 = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.A07 && isPressed()) {
                AbstractC36436HSr.A16(selector, this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.A0A || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.A0A || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.A0A || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.A0A && this.A08) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1921099090);
        this.A06 = null;
        super.onDetachedFromWindow();
        C0DX.A0C(1743956562, iA06);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.A06 == null) {
            KQN kqn = new KQN(this);
            this.A06 = kqn;
            kqn.A00.post(kqn);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition(AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View viewA0F = AbstractC36440HSv.A0F(this, iPointToPosition);
                if (viewA0F.isEnabled()) {
                    requestFocus();
                    if (Build.VERSION.SDK_INT < 30 || !AbstractC41839JqK.A01()) {
                        setSelectionFromTop(iPointToPosition, AbstractC36435HSq.A0N(this, viewA0F.getTop()));
                    } else {
                        AbstractC41839JqK.A00(viewA0F, this, iPointToPosition);
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.A07 && isPressed()) {
                    AbstractC36436HSr.A16(selector, this);
                    return zOnHoverEvent;
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1984569987);
        if (motionEvent.getAction() == 0) {
            this.A00 = pointToPosition(AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
        }
        KQN kqn = this.A06;
        if (kqn != null) {
            C37335Ho0 c37335Ho0 = kqn.A00;
            c37335Ho0.A06 = null;
            c37335Ho0.removeCallbacks(kqn);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(562774048, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C37360Hoj c37360Hoj;
        if (drawable != null) {
            c37360Hoj = new C37360Hoj();
            AbstractC36437HSs.A1G(((AbstractC36484HVb) c37360Hoj).A00);
            ((AbstractC36484HVb) c37360Hoj).A00 = drawable;
            drawable.setCallback(c37360Hoj);
            c37360Hoj.A00 = true;
        } else {
            c37360Hoj = null;
        }
        this.A05 = c37360Hoj;
        super.setSelector(c37360Hoj);
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        if (drawable != null) {
            drawable.getPadding(rectA0Y);
        }
        this.A02 = rectA0Y.left;
        this.A04 = rectA0Y.top;
        this.A03 = rectA0Y.right;
        this.A01 = rectA0Y.bottom;
    }
}
