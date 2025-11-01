package p000X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.Hlo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37247Hlo extends ViewGroup implements InterfaceC44110KrG {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Rect A06;
    public C0M4 A07;
    public C0M4 A08;
    public C41681s6 A09;
    public LithoView A0A;
    public LithoView A0B;
    public LithoView A0C;
    public C44101wk A0D;
    public C52082Sn A0E;
    public JO5 A0F;
    public C41575Jjr A0G;
    public InterfaceC44536KyI A0H;
    public HU6 A0I;
    public C118825ig A0J;
    public List A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;

    public static C1GB A00(JU1 ju1, C37247Hlo c37247Hlo, C118825ig c118825ig) {
        if (ju1 == null) {
            return AbstractC22352AkD.A0P();
        }
        AbstractC42003Jtb.A05(ju1, c118825ig);
        II8 ii8A05 = IUY.A05(c37247Hlo.A09);
        ii8A05.A29(AbstractC93744aC.A0s(ju1));
        ii8A05.A01.A01 = c118825ig;
        ii8A05.A02.set(0);
        ii8A05.A0T();
        AbstractC88894Cm.A01(ii8A05.A02, ii8A05.A03);
        ii8A05.A0D();
        return ii8A05.A01;
    }

    public static C1GB A01(C37247Hlo c37247Hlo, C118825ig c118825ig, List list) {
        if (list.isEmpty()) {
            return AbstractC22352AkD.A0P();
        }
        IIA iiaA05 = C38646ITm.A05(c37247Hlo.A09);
        iiaA05.A29(String.valueOf(list.hashCode()));
        C38646ITm c38646ITm = iiaA05.A01;
        c38646ITm.A00 = c118825ig;
        BitSet bitSet = iiaA05.A02;
        bitSet.set(0);
        c38646ITm.A01 = list;
        bitSet.set(1);
        iiaA05.A0T();
        AbstractC88894Cm.A00(bitSet, iiaA05.A03);
        iiaA05.A0D();
        return iiaA05.A01;
    }

    public static void A02(C1GB c1gb, C41681s6 c41681s6, LithoView lithoView) {
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            ECI.A1N(c1gb, c41681s6, lithoView);
        } else {
            componentTree.A0L(c1gb);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        setWillNotDraw(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i4 - i2;
        int iMax = Math.max(this.A04, i6);
        this.A04 = iMax;
        boolean zA1U = AbstractC93754aD.A1U(iMax, i6);
        int measuredHeight = this.A0N ? this.A0C.getMeasuredHeight() : 0;
        if (this.A0R) {
            if (!this.A0V) {
                Rect rect = this.A06;
                getLocalVisibleRect(rect);
                i4 = rect.bottom;
                if (!zA1U && this.A0O) {
                    i4 -= this.A03;
                }
            }
            i5 = i4;
            i4 -= this.A0A.getMeasuredHeight();
        } else {
            i5 = i4;
        }
        int iMax2 = Math.max(measuredHeight, i4);
        if (this.A0T) {
            this.A0C.layout(i, 0, i3, measuredHeight);
        }
        int i7 = (this.A0O && this.A0P) ? this.A03 : 0;
        if (this.A0S) {
            this.A0B.layout(i, measuredHeight, i3, iMax2 - i7);
        }
        if (this.A0R) {
            this.A0A.layout(i, iMax2 - i7, i3, i5 - i7);
        }
        if (this.A0K.isEmpty()) {
            return;
        }
        if (this.A0Q) {
            Rect rect2 = this.A06;
            getLocalVisibleRect(rect2);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(rect2.height(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(rect2.width(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            for (int i8 = 0; i8 < this.A0K.size(); i8++) {
                C41956JsR.A00((C41956JsR) this.A0K.get(i8), iMakeMeasureSpec2, iMakeMeasureSpec);
            }
        }
        for (int i9 = 0; i9 < this.A0K.size(); i9++) {
            C41956JsR c41956JsR = (C41956JsR) this.A0K.get(i9);
            LithoView lithoView = c41956JsR.A00;
            int[] iArr = c41956JsR.A01;
            int i10 = iArr[0] + i;
            int[] iArr2 = c41956JsR.A02;
            lithoView.layout(i10, iArr2[0] + i2, i + iArr[1], iArr2[1] + i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        if (View.MeasureSpec.getMode(i2) == 0) {
            C118825ig c118825ig = this.A0J;
            if (c118825ig != null && !this.A0U) {
                this.A0U = true;
                AbstractC41934Js0.A00(c118825ig, AnonymousClass001.A0P("A screen list view can't be rendered with unspecified height"));
            }
            setMeasuredDimension(0, 0);
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        int measuredHeight2 = (this.A0O && this.A0P) ? size - this.A03 : size;
        if (this.A0T) {
            int i3 = this.A05;
            float f = this.A01;
            if (i3 >= 0) {
                int iMin = Math.min(i3, measuredHeight2);
                int iMakeMeasureSpec = iMin < 0 ? View.MeasureSpec.makeMeasureSpec(iMin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) : View.MeasureSpec.makeMeasureSpec(0, 0);
                LithoView lithoView = this.A0C;
                lithoView.measure(ViewGroup.getChildMeasureSpec(i, 0, lithoView.getLayoutParams().width), iMakeMeasureSpec);
                measuredHeight2 -= lithoView.getMeasuredHeight();
                measuredHeight = lithoView.getMeasuredHeight();
            } else {
                if (f >= 0.0f) {
                    i3 = (int) ((f * size) / 100.0f);
                    int iMin2 = Math.min(i3, measuredHeight2);
                    if (iMin2 < 0) {
                    }
                    LithoView lithoView2 = this.A0C;
                    lithoView2.measure(ViewGroup.getChildMeasureSpec(i, 0, lithoView2.getLayoutParams().width), iMakeMeasureSpec);
                    measuredHeight2 -= lithoView2.getMeasuredHeight();
                    measuredHeight = lithoView2.getMeasuredHeight();
                }
                LithoView lithoView22 = this.A0C;
                lithoView22.measure(ViewGroup.getChildMeasureSpec(i, 0, lithoView22.getLayoutParams().width), iMakeMeasureSpec);
                measuredHeight2 -= lithoView22.getMeasuredHeight();
                measuredHeight = lithoView22.getMeasuredHeight();
            }
        } else {
            measuredHeight = 0;
        }
        if (this.A0R) {
            int i4 = this.A02;
            float f2 = this.A00;
            int iMax = Math.max(0, measuredHeight2);
            if (i4 >= 0) {
                int iMin3 = Math.min(i4, iMax);
                int iMakeMeasureSpec2 = iMin3 < 0 ? View.MeasureSpec.makeMeasureSpec(iMin3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) : View.MeasureSpec.makeMeasureSpec(0, 0);
                LithoView lithoView3 = this.A0A;
                lithoView3.measure(ViewGroup.getChildMeasureSpec(i, 0, lithoView3.getLayoutParams().width), iMakeMeasureSpec2);
                measuredHeight2 -= lithoView3.getMeasuredHeight();
                measuredHeight += lithoView3.getMeasuredHeight();
            } else {
                if (f2 >= 0.0f) {
                    i4 = (int) ((f2 * size) / 100.0f);
                    int iMin32 = Math.min(i4, iMax);
                    if (iMin32 < 0) {
                    }
                    LithoView lithoView32 = this.A0A;
                    lithoView32.measure(ViewGroup.getChildMeasureSpec(i, 0, lithoView32.getLayoutParams().width), iMakeMeasureSpec2);
                    measuredHeight2 -= lithoView32.getMeasuredHeight();
                    measuredHeight += lithoView32.getMeasuredHeight();
                }
                LithoView lithoView322 = this.A0A;
                lithoView322.measure(ViewGroup.getChildMeasureSpec(i, 0, lithoView322.getLayoutParams().width), iMakeMeasureSpec2);
                measuredHeight2 -= lithoView322.getMeasuredHeight();
                measuredHeight += lithoView322.getMeasuredHeight();
            }
        }
        if (this.A0S) {
            LithoView lithoView4 = this.A0B;
            lithoView4.measure(ViewGroup.getChildMeasureSpec(i, lithoView4.getPaddingLeft(), lithoView4.getLayoutParams().width), ViewGroup.getChildMeasureSpec(AbstractC36436HSr.A06(Math.max(0, measuredHeight2)), 0, lithoView4.getLayoutParams().height));
            measuredHeight += lithoView4.getMeasuredHeight();
        }
        int iMin4 = Math.min(measuredHeight, size);
        for (int i5 = 0; i5 < this.A0K.size(); i5++) {
            C41956JsR.A00((C41956JsR) this.A0K.get(i5), i, View.MeasureSpec.makeMeasureSpec(iMin4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        }
        if (this.A0Q) {
            size = iMin4;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
    }
}
