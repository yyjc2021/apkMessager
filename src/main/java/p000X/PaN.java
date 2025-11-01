package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class PaN extends PaO {
    public float A00;
    public float A01;
    public VelocityTracker A02;
    public boolean A03;
    public boolean A04;
    public final Set A05;

    public PaN(Context context, C54021QmJ c54021QmJ) {
        super(context, c54021QmJ);
        this.A05 = this instanceof PaM ? PaM.A07 : this instanceof PaK ? PaK.A03 : this instanceof PaJ ? PaJ.A03 : this instanceof PaI ? PaI.A03 : PaL.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0034  */
    @Override // p000X.PaO, p000X.QQ6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(MotionEvent motionEvent) {
        if (this.A04) {
            this.A04 = false;
            A09();
        }
        VelocityTracker velocityTracker = this.A02;
        if (velocityTracker != null) {
            velocityTracker.addMovement(((QQ6) this).A02);
        }
        boolean zA05 = super.A05(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5) {
            VelocityTracker velocityTracker2 = this.A02;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        } else if (actionMasked == 1 || actionMasked == 6) {
            if (((PaO) this).A04.size() < (this instanceof PaL ? 1 : 2)) {
                if (this.A03) {
                    A09();
                    return true;
                }
            }
        } else if (actionMasked == 3) {
            VelocityTracker velocityTracker3 = this.A02;
            if (velocityTracker3 != null) {
                velocityTracker3.clear();
            }
            if (this.A03) {
            }
        }
        return zA05;
    }

    public void A08() {
        this.A03 = true;
        if (this.A02 == null) {
            this.A02 = VelocityTracker.obtain();
        }
    }

    public void A09() {
        this.A03 = false;
        VelocityTracker velocityTracker = this.A02;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            this.A00 = this.A02.getXVelocity();
            this.A01 = this.A02.getYVelocity();
            this.A02.recycle();
            this.A02 = null;
        }
        A06();
    }

    public void A0A() {
        if (this.A03) {
            this.A04 = true;
        }
    }
}
