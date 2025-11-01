package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HZv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C36585HZv extends AbstractC65272xU {
    public TES A00;
    public boolean A01;
    public boolean A02;
    public int[] A03;
    public C50372Jt[] A04;
    public C50372Jt[] A05;
    public final C0K4 A06;
    public final C36586HZw A07;

    public C36585HZv(Context context) {
        super(context, null);
        setClipChildren(true);
        this.A07 = new C36586HZw(this);
        this.A06 = AnonymousClass016.A01(C43471Kg0.A00);
        this.A04 = new C50372Jt[8];
        this.A03 = new int[0];
        setWillNotDraw(false);
        setChildrenDrawingOrderEnabled(true);
    }

    public static final String A01(C50372Jt[] c50372JtArr) {
        if (c50372JtArr == null) {
            return "<null>";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = c50372JtArr.length;
        for (int i = 0; i < length; i++) {
            C50372Jt c50372Jt = c50372JtArr[i];
            sbA0k.append("Item at index: ");
            if (c50372Jt != null) {
                sbA0k.append(i);
                sbA0k.append(" Type: ");
                sbA0k.append(c50372Jt.A01.A07.A09());
                sbA0k.append(" Position in parent: ");
                sbA0k.append(c50372Jt.A01.A02);
            } else {
                sbA0k.append(i);
                sbA0k.append(" item is null");
            }
            sbA0k.append("\n");
        }
        return C24750yX.A03(sbA0k);
    }

    @Override // p000X.AbstractC65272xU
    public int A0R() {
        int i = 0;
        for (C50372Jt c50372Jt : this.A04) {
            if (c50372Jt != null) {
                i++;
            }
        }
        return i;
    }

    @Override // p000X.AbstractC65272xU
    public C50372Jt A0S(int i) {
        C50372Jt c50372Jt = this.A04[i];
        if (c50372Jt != null) {
            return c50372Jt;
        }
        throw AbstractC10760Rg.A03("No MountItem exists at position ", i);
    }

    @Override // p000X.AbstractC65272xU
    public void A0U() {
        this.A01 = true;
    }

    @Override // p000X.AbstractC65272xU
    public void A0V() {
        this.A01 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0026, code lost:
    
        if (r1 > (-1)) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    @Override // p000X.AbstractC65272xU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W(C50372Jt c50372Jt) {
        boolean z;
        C50372Jt[] c50372JtArr = this.A04;
        int i = -1;
        if (c50372JtArr != null) {
            int length = c50372JtArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (C24750yX.areEqual(c50372JtArr[i2], c50372Jt)) {
                    i = i2;
                    break;
                }
                i2++;
            }
        }
        if (i <= -1) {
            C50372Jt[] c50372JtArr2 = this.A05;
            if (c50372JtArr2 != null) {
                int length2 = c50372JtArr2.length;
                i = 0;
                while (true) {
                    if (i >= length2) {
                        break;
                    } else if (!C24750yX.areEqual(c50372JtArr2[i], c50372Jt)) {
                        i++;
                    }
                }
            }
            throw AnonymousClass001.A0P(AbstractC18280lx.A0m(AbstractC10760Rg.A15("\n        Mount item was not found in the list of mounted items.\n        Item to remove: ", c50372Jt.A01.A01(null), "\n        Mounted items: ", A01(this.A04), "\n        Scraped items: ", A01(this.A05), "\n        ")));
        }
        Integer num = c50372Jt.A01.A07.A04;
        Integer num2 = C0RG.A00;
        Object obj = c50372Jt.A04;
        if (num == num2) {
            Drawable drawable = (Drawable) obj;
            drawable.setCallback(null);
            invalidate(drawable.getBounds());
        } else {
            View view = (View) obj;
            this.A02 = true;
            if (view.isPressed()) {
                view.setPressed(false);
            }
            if (this.A01) {
                super.removeViewInLayout(view);
            } else {
                super.removeView(view);
            }
            this.A02 = true;
        }
        C50372Jt[] c50372JtArr3 = this.A04;
        C50372Jt[] c50372JtArr4 = this.A05;
        C24750yX.A0G(c50372JtArr3, 1);
        if (c50372JtArr4 != null) {
            z = c50372JtArr4[i] != null;
        }
        if (!z) {
            c50372JtArr3[i] = null;
        } else if (c50372JtArr4 != null) {
            c50372JtArr4[i] = null;
        }
        C50372Jt[] c50372JtArr5 = this.A05;
        if (c50372JtArr5 != null) {
            for (C50372Jt c50372Jt2 : c50372JtArr5) {
                if (c50372Jt2 != null) {
                    break;
                }
            }
            this.A05 = null;
        } else {
            this.A05 = null;
        }
        c50372Jt.A00 = null;
    }

    @Override // p000X.AbstractC65272xU
    public void A0X(C50372Jt c50372Jt, int i) {
        Integer num = c50372Jt.A01.A07.A04;
        Integer num2 = C0RG.A00;
        Object obj = c50372Jt.A04;
        if (num == num2) {
            Drawable drawable = (Drawable) obj;
            C24750yX.A0G(drawable, 1);
            drawable.setVisible(getVisibility() == 0, false);
            drawable.setCallback(this);
            AbstractC36438HSt.A16(drawable, this);
            invalidate(c50372Jt.A01.A03);
        } else {
            View view = (View) obj;
            this.A02 = true;
            if ((view instanceof C36585HZv) && view.getParent() == this) {
                view.dispatchFinishTemporaryDetach();
                view.setVisibility(0);
            } else {
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(generateDefaultLayoutParams());
                }
                if (this.A01) {
                    super.addViewInLayout(view, -1, view.getLayoutParams(), true);
                } else {
                    super.addView(view, -1, view.getLayoutParams());
                }
            }
        }
        C50372Jt[] c50372JtArr = this.A04;
        int length = c50372JtArr.length;
        if (i >= length) {
            int i2 = length;
            do {
                i2 *= 2;
            } while (i >= i2);
            C50372Jt[] c50372JtArr2 = new C50372Jt[i2];
            System.arraycopy(c50372JtArr, 0, c50372JtArr2, 0, length);
            this.A04 = c50372JtArr2;
            c50372JtArr = c50372JtArr2;
        }
        c50372JtArr[i] = c50372Jt;
        c50372Jt.A00 = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // p000X.AbstractC65272xU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Y(C50372Jt c50372Jt, int i, int i2) {
        boolean z;
        C50372Jt c50372Jt2;
        Object obj = c50372Jt.A04;
        invalidate();
        Integer num = c50372Jt.A01.A07.A04;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            this.A02 = true;
            C24750yX.A0K(obj, "null cannot be cast to non-null type android.view.View");
            View view = (View) obj;
            view.cancelPendingInputEvents();
            view.dispatchStartTemporaryDetach();
        }
        C50372Jt[] c50372JtArr = this.A04;
        int length = c50372JtArr.length;
        if (i2 >= length) {
            int i3 = length;
            do {
                i3 *= 2;
            } while (i2 >= i3);
            C50372Jt[] c50372JtArr2 = new C50372Jt[i3];
            System.arraycopy(c50372JtArr, 0, c50372JtArr2, 0, length);
            this.A04 = c50372JtArr2;
            c50372JtArr = c50372JtArr2;
        }
        C50372Jt c50372Jt3 = c50372JtArr[i2];
        if (c50372Jt3 != null) {
            C50372Jt[] c50372JtArr3 = this.A05;
            if (c50372JtArr3 == null) {
                c50372JtArr3 = new C50372Jt[c50372JtArr.length];
                this.A05 = c50372JtArr3;
            }
            c50372JtArr3[i2] = c50372Jt3;
        }
        C50372Jt[] c50372JtArr4 = this.A05;
        if (c50372JtArr4 != null) {
            z = c50372JtArr4[i] != null;
        }
        if (!z) {
            c50372Jt2 = c50372JtArr[i];
            c50372JtArr[i] = null;
        } else if (c50372JtArr4 != null) {
            c50372Jt2 = c50372JtArr4[i];
            c50372JtArr4[i] = null;
        } else {
            c50372Jt2 = null;
        }
        c50372JtArr[i2] = c50372Jt2;
        if (c50372JtArr4 != null) {
            for (C50372Jt c50372Jt4 : c50372JtArr4) {
                if (c50372Jt4 != null) {
                    break;
                }
            }
            this.A05 = null;
        } else {
            this.A05 = null;
        }
        if (c50372Jt.A01.A07.A04 == num2) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type android.view.View");
            ((View) obj).dispatchFinishTemporaryDetach();
        }
    }

    public void A0Z(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C36586HZw c36586HZw = this.A07;
        c36586HZw.A02 = canvas;
        c36586HZw.A00 = 0;
        c36586HZw.A01 = c36586HZw.A03.A04.length;
        super.dispatchDraw(canvas);
        if (c36586HZw.A02 != null && c36586HZw.A00 < c36586HZw.A01) {
            c36586HZw.A00();
        }
        c36586HZw.A02 = null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        for (C50372Jt c50372Jt : this.A04) {
            if (c50372Jt != null && c50372Jt.A01.A07.A04 == C0RG.A00) {
                Object obj = c50372Jt.A04;
                C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                Drawable drawable = (Drawable) obj;
                C24750yX.A0G(drawable, 1);
                AbstractC36438HSt.A16(drawable, this);
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.A02) {
            int childCount = getChildCount();
            if (this.A03.length < childCount) {
                this.A03 = new int[childCount + 5];
            }
            int length = this.A04.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                C50372Jt c50372Jt = this.A04[i4];
                if (c50372Jt != null && c50372Jt.A01.A07.A04 == C0RG.A01) {
                    Object obj = c50372Jt.A04;
                    C24750yX.A0K(obj, "null cannot be cast to non-null type android.view.View");
                    this.A03[i3] = indexOfChild((View) obj);
                    i3++;
                }
            }
            this.A02 = false;
        }
        C36586HZw c36586HZw = this.A07;
        if (c36586HZw.A02 != null && c36586HZw.A00 < c36586HZw.A01) {
            c36586HZw.A00();
        }
        return this.A03[i2];
    }

    @Override // android.view.View
    public Object getTag(int i) {
        return super.getTag(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        for (C50372Jt c50372Jt : this.A04) {
            if (c50372Jt != null && c50372Jt.A01.A07.A04 == C0RG.A00) {
                Object obj = c50372Jt.A04;
                C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                ((Drawable) obj).jumpToCurrentState();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolA00;
        C24750yX.A0G(motionEvent, 0);
        Iterator it = ((List) this.A06.getValue()).iterator();
        Boolean bool = null;
        while (it.hasNext()) {
            if (C24750yX.areEqual(((TES) it.next()).A00(motionEvent, this), true)) {
                bool = true;
            }
        }
        TES tes = this.A00;
        return (tes == null || (boolA00 = tes.A00(motionEvent, this)) == null) ? bool != null ? bool.booleanValue() : super.onInterceptTouchEvent(motionEvent) : boolA00.booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.A01 = true;
        A0Z(z, i, i2, i3, i4);
        this.A01 = false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1070875406);
        super.onSizeChanged(i, i2, i3, i4);
        C0DX.A0C(-747375264, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C50372Jt[] c50372JtArr;
        int iA09 = AbstractC165627oS.A09(motionEvent, 24382110);
        if (isEnabled() && (c50372JtArr = this.A04) != null) {
            for (int length = c50372JtArr.length - 1; -1 < length; length--) {
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(763570443, iA09);
        return zOnTouchEvent;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        for (Object parent = this; parent instanceof C36585HZv; parent = ((View) parent).getParent()) {
            if (!(!((C36585HZv) parent).A01)) {
                return;
            }
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        for (C50372Jt c50372Jt : this.A04) {
            if (c50372Jt != null && c50372Jt.A01.A07.A04 == C0RG.A00) {
                Object obj = c50372Jt.A04;
                C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                ((Drawable) obj).setVisible(AnonymousClass001.A1O(i), false);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return true;
    }

    @Override // android.view.View
    public Object getTag() {
        return super.getTag();
    }
}
