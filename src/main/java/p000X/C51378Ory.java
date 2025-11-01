package p000X;

import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import com.google.common.base.Preconditions;

/* renamed from: X.Ory, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51378Ory extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public float A00;
    public final /* synthetic */ C51664OxH A01;

    public C51378Ory(C51664OxH c51664OxH) {
        this.A01 = c51664OxH;
    }

    private boolean A00() {
        C52637Pqj c52637Pqj;
        QYE qyeAe1;
        C51664OxH c51664OxH = this.A01;
        if (c51664OxH.A03 == null || (c52637Pqj = c51664OxH.A04) == null) {
            return false;
        }
        InterfaceC56033Ruf interfaceC56033Ruf = c52637Pqj.A03;
        if (interfaceC56033Ruf.isConnected()) {
            try {
                qyeAe1 = interfaceC56033Ruf.Ae1();
            } catch (C55179Rbs unused) {
            }
        } else {
            qyeAe1 = null;
        }
        return c52637Pqj.A04 && qyeAe1 != null && AbstractC50864Ofz.A1a(QYE.A0k, qyeAe1);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        C51664OxH c51664OxH = this.A01;
        if (!A00()) {
            return false;
        }
        float currentSpan = scaleGestureDetector.getCurrentSpan() - this.A00;
        Preconditions.checkNotNull(c51664OxH.A03);
        C52637Pqj c52637Pqj = c51664OxH.A04;
        Preconditions.checkNotNull(c52637Pqj);
        int i = c52637Pqj.A01;
        int i2 = c52637Pqj.A02;
        c52637Pqj.A03.D70(new P3R(1), Math.min(i, Math.max(i2, ((int) ((currentSpan / r0.getWidth()) * (i - i2))) + c52637Pqj.A00)));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        QYE qyeAe1;
        AbstractC53883Qhv abstractC53883QhvBDS;
        Number number;
        if (!A00()) {
            return false;
        }
        this.A00 = scaleGestureDetector.getCurrentSpan();
        C51664OxH c51664OxH = this.A01;
        View view = c51664OxH.A03;
        Preconditions.checkNotNull(view);
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        C52637Pqj c52637Pqj = c51664OxH.A04;
        Preconditions.checkNotNull(c52637Pqj);
        InterfaceC56033Ruf interfaceC56033Ruf = c52637Pqj.A03;
        if (interfaceC56033Ruf.isConnected()) {
            try {
                qyeAe1 = interfaceC56033Ruf.Ae1();
            } catch (C55179Rbs unused) {
            }
        } else {
            qyeAe1 = null;
        }
        InterfaceC56033Ruf interfaceC56033Ruf2 = c52637Pqj.A03;
        if (interfaceC56033Ruf2.isConnected()) {
            try {
                abstractC53883QhvBDS = interfaceC56033Ruf2.BDS();
            } catch (C55179Rbs unused2) {
            }
        } else {
            abstractC53883QhvBDS = null;
        }
        if (qyeAe1 == null || abstractC53883QhvBDS == null || (number = (Number) abstractC53883QhvBDS.A05(AbstractC53883Qhv.A12)) == null) {
            return false;
        }
        c52637Pqj.A00 = number.intValue();
        c52637Pqj.A01 = AbstractC50864Ofz.A09(QYE.A0o, qyeAe1);
        c52637Pqj.A02 = AbstractC50864Ofz.A09(QYE.A0q, qyeAe1);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        C51664OxH c51664OxH = this.A01;
        if (A00()) {
            Preconditions.checkNotNull(c51664OxH.A04);
        }
    }
}
