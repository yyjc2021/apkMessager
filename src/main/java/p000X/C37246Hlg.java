package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.Preconditions;
import java.util.Set;

/* renamed from: X.Hlg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37246Hlg extends ViewGroup {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public View A04;
    public LinearLayoutManager A05;
    public RecyclerView A06;
    public G7Z A07;
    public C113475Ty A08;
    public C113465Tw A09;
    public C40694JOl A0A;
    public C42035JuG A0B;
    public Set A0C;
    public boolean A0D;
    public boolean A0E;
    public float A0F;
    public float A0G;
    public boolean A0H;

    public static void A00(C37246Hlg c37246Hlg) {
        if (c37246Hlg.A05.A1r() == 0) {
            View viewA17 = c37246Hlg.A05.A17(0);
            if (c37246Hlg.A06.getTop() + (viewA17 != null ? viewA17.getTop() : 0) + AbstractC36435HSq.A0N(c37246Hlg.A04, c37246Hlg.A03) >= (c37246Hlg.getHeight() * 3) / 4) {
                C37246Hlg c37246Hlg2 = c37246Hlg.A0A.A00;
                AbstractC93744aC.A17(c37246Hlg2.getContext());
                c37246Hlg2.A01();
            }
        }
    }

    public void A01() {
        G7Z g7z;
        this.A0D = true;
        this.A0B.A0B();
        this.A08.A06(1.0f - (this.A06.getTop() / getBottom()));
        C113475Ty c113475Ty = this.A08;
        c113475Ty.A02();
        c113475Ty.A05 = true;
        c113475Ty.A07(0.0d);
        if (!this.A08.A0C() || (g7z = this.A07) == null) {
            return;
        }
        g7z.A00();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.A0B.A0G()) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-751035519);
        super.onAttachedToWindow();
        this.A0D = false;
        this.A08.A06(0.0d);
        C113475Ty c113475Ty = this.A08;
        c113475Ty.A05 = false;
        Context context = getContext();
        c113475Ty.A07(AbstractC879047q.A00(context) ? 1.0f : AbstractC22358AkJ.A04(context) == 1 ? this.A01 : this.A00);
        this.A05.CuE(0, 0);
        C0DX.A0C(1450538032, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A0D) {
            return;
        }
        this.A03 = 0;
        this.A08.A06(0.0d);
        C113475Ty c113475Ty = this.A08;
        c113475Ty.A05 = false;
        Context context = getContext();
        c113475Ty.A07(AbstractC879047q.A00(context) ? 1.0f : AbstractC22358AkJ.A04(context) == 1 ? this.A01 : this.A00);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1872243697);
        super.onDetachedFromWindow();
        this.A08.A02();
        C0DX.A0C(-1038403861, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x;
        float y;
        if (!this.A0D) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (motionEvent.getY() >= this.A06.getTop()) {
                    C113475Ty c113475Ty = this.A08;
                    if (!c113475Ty.A0C()) {
                        c113475Ty.A02();
                    }
                    if (actionMasked != 0) {
                    }
                    this.A0F = motionEvent.getX();
                    this.A0G = motionEvent.getY();
                    if (this.A0C.isEmpty()) {
                    }
                    return false;
                }
                C37246Hlg c37246Hlg = this.A0A.A00;
                AbstractC93744aC.A17(c37246Hlg.getContext());
                c37246Hlg.A01();
            } else {
                if (actionMasked != 1 || !this.A0E) {
                    if (actionMasked != 0) {
                        x = 0.0f;
                        y = 0.0f;
                    } else {
                        x = motionEvent.getX() - this.A0F;
                        y = motionEvent.getY() - this.A0G;
                    }
                    this.A0F = motionEvent.getX();
                    this.A0G = motionEvent.getY();
                    if (this.A0C.isEmpty()) {
                        this.A0B.A0B();
                        this.A0H = false;
                    } else {
                        if (this.A0H) {
                            this.A0H = false;
                            return true;
                        }
                        if (this.A0B.A0H(motionEvent)) {
                            if (x != 0.0f && Math.abs(x) / Math.abs(y) > 0.7f) {
                                this.A0H = true;
                                this.A0B.A0F(motionEvent);
                                return false;
                            }
                        }
                    }
                    return false;
                }
                C37246Hlg c37246Hlg2 = this.A0A.A00;
                AbstractC93744aC.A17(c37246Hlg2.getContext());
                c37246Hlg2.A01();
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int top = this.A04.getTop();
        this.A04.layout(0, top, 0, getHeight() + top);
        int top2 = this.A06.getTop();
        this.A06.layout(0, top2, getWidth(), getHeight() + top2);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        Preconditions.checkArgument(AnonymousClass001.A1N(View.MeasureSpec.getMode(i)));
        Preconditions.checkArgument(View.MeasureSpec.getMode(i2) != 0);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        measureChildren(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1846190007);
        if (!this.A0D) {
            this.A0B.A0F(motionEvent);
        }
        C0DX.A0B(-1561307092, iA05);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }
}
