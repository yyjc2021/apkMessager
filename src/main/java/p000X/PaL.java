package p000X;

import android.graphics.PointF;
import android.view.MotionEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PaL extends PaN {
    public static final Set A04;
    public float A00;
    public PointF A01;
    public Map A02;
    public boolean A03;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A04 = hashSetA0x;
        AnonymousClass001.A1J(hashSetA0x, 13);
    }

    @Override // p000X.PaO, p000X.QQ6
    public boolean A04(int i) {
        if (!super.A04(i)) {
            return false;
        }
        Iterator itA0u = C18O.A0u(this.A02);
        while (itA0u.hasNext()) {
            C52616PqN c52616PqN = (C52616PqN) itA0u.next();
            float fAbs = Math.abs(c52616PqN.A00);
            float f = this.A00;
            if (fAbs >= f || Math.abs(c52616PqN.A01) >= f) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    @Override // p000X.PaN, p000X.PaO, p000X.QQ6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A03 = true;
            float x = motionEvent.getX(motionEvent.getActionIndex());
            float y = motionEvent.getY(motionEvent.getActionIndex());
            Map map = this.A02;
            Integer numValueOf = Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex()));
            C52616PqN c52616PqN = new C52616PqN();
            c52616PqN.A02 = x;
            c52616PqN.A03 = y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(numValueOf, c52616PqN);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.A02.clear();
        } else if (actionMasked != 5) {
            if (actionMasked == 6) {
                this.A03 = true;
                this.A02.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            }
        }
        return super.A05(motionEvent);
    }

    @Override // p000X.PaN
    public void A09() {
        super.A09();
        ((InterfaceC55886Rrh) this.A06).onMoveEnd(this, ((PaN) this).A00, ((PaN) this).A01);
    }
}
