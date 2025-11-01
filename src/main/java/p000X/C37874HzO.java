package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.drawee.view.DraweeView;
import java.util.List;

@Deprecated
/* renamed from: X.HzO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37874HzO extends DraweeView implements InterfaceC09770Mn {
    public RectF A00;
    public RectF A01;
    public GestureDetector A02;
    public InterfaceC44586Kz6 A03;
    public AbstractC41917Jrh A04;
    public C37217HkZ A05;
    public InterfaceC44535KyH A06;
    public boolean A07;
    public boolean A08;

    public static void A00(InterfaceC44505Kxn interfaceC44505Kxn, C37874HzO c37874HzO) {
        InterfaceC44505Kxn interfaceC44505Kxn2 = ((DraweeView) c37874HzO).A01.A01;
        if (interfaceC44505Kxn2 instanceof K5N) {
            K5N k5n = (K5N) interfaceC44505Kxn2;
            InterfaceC44586Kz6 interfaceC44586Kz6 = c37874HzO.A03;
            C0CO.A02(interfaceC44586Kz6);
            InterfaceC44586Kz6 interfaceC44586Kz62 = k5n.A03;
            if (interfaceC44586Kz62 instanceof Hz2) {
                C36445HTc c36445HTc = (C36445HTc) interfaceC44586Kz62;
                synchronized (c36445HTc) {
                    List list = c36445HTc.A00;
                    int iIndexOf = list.indexOf(interfaceC44586Kz6);
                    if (iIndexOf != -1) {
                        list.set(iIndexOf, null);
                    }
                }
            } else if (interfaceC44586Kz62 == interfaceC44586Kz6) {
                k5n.A03 = null;
            }
        }
        if (interfaceC44505Kxn instanceof K5N) {
            ((K5N) interfaceC44505Kxn).A0H(c37874HzO.A03);
        }
        super.A05(interfaceC44505Kxn);
    }

    public static void A01(C37874HzO c37874HzO) {
        RectF rectF = c37874HzO.A00;
        HWS hws = ((DraweeView) c37874HzO).A01.A00;
        C0CO.A02(hws);
        C111655Li c111655Li = hws.A04;
        Matrix matrix = C111655Li.A03;
        c111655Li.A02(matrix);
        AbstractC36436HSr.A15(rectF, c111655Li);
        matrix.mapRect(rectF);
        RectF rectF2 = c37874HzO.A01;
        rectF2.set(0.0f, 0.0f, AbstractC36435HSq.A04(c37874HzO), AbstractC36435HSq.A05(c37874HzO));
        AbstractC41917Jrh abstractC41917Jrh = c37874HzO.A04;
        RectF rectF3 = abstractC41917Jrh.A03;
        if (!rectF.equals(rectF3)) {
            rectF3.set(rectF);
            AbstractC41917Jrh.A01(abstractC41917Jrh);
        }
        c37874HzO.A04.A06.set(rectF2);
        c37874HzO.hashCode();
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void A05(InterfaceC44505Kxn interfaceC44505Kxn) {
        A00(null, this);
        AbstractC41917Jrh abstractC41917Jrh = this.A04;
        abstractC41917Jrh.A09 = false;
        abstractC41917Jrh.A02();
        A00(interfaceC44505Kxn, this);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return (int) this.A04.A06.width();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC41917Jrh abstractC41917Jrh = this.A04;
        return (int) (abstractC41917Jrh.A06.left - abstractC41917Jrh.A05.left);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return (int) this.A04.A05.width();
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return (int) this.A04.A06.height();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC41917Jrh abstractC41917Jrh = this.A04;
        return (int) (abstractC41917Jrh.A06.top - abstractC41917Jrh.A05.top);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        return (int) this.A04.A05.height();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) throws Exception {
        Object obj;
        int iSave = canvas.save();
        canvas.concat(this.A04.A00);
        try {
            super.onDraw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Exception e) {
            InterfaceC44505Kxn interfaceC44505Kxn = super.A01.A01;
            if (interfaceC44505Kxn != null && (interfaceC44505Kxn instanceof K5N) && (obj = ((K5N) interfaceC44505Kxn).A07) != null) {
                throw C18N.A0r(String.format("Exception in onDraw, callerContext=%s", obj.toString()), e);
            }
            throw e;
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hashCode();
        super.onLayout(z, i, i2, i3, i4);
        A01(this);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(1317926661);
        motionEvent.getActionMasked();
        hashCode();
        if (this.A02.onTouchEvent(motionEvent)) {
            hashCode();
            i = -508235156;
        } else if (this.A04.A06(motionEvent)) {
            hashCode();
            if (!this.A07 && !this.A04.A05()) {
                AbstractC36436HSr.A1D(this, true);
            }
            i = 1913471510;
        } else {
            if (!super.onTouchEvent(motionEvent)) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                this.A02.onTouchEvent(motionEventObtain);
                this.A04.A06(motionEventObtain);
                motionEventObtain.recycle();
                C0DX.A0B(1095980062, iA05);
                return false;
            }
            hashCode();
            i = 353779372;
        }
        C0DX.A0B(i, iA05);
        return true;
    }
}
