package p000X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* loaded from: classes8.dex */
public class HWN implements InterfaceC44419KwN {
    public HWS A00;
    public boolean A02 = false;
    public boolean A03 = false;
    public boolean A04 = true;
    public InterfaceC44505Kxn A01 = null;
    public final HWO A05 = new HWO();

    public HWN(HWS hws) {
        if (hws != null) {
            A04(hws);
        }
    }

    private void A00() {
        if (this.A02) {
            return;
        }
        this.A05.A00(HXC.ON_ATTACH_CONTROLLER);
        this.A02 = true;
        InterfaceC44505Kxn interfaceC44505Kxn = this.A01;
        if (interfaceC44505Kxn == null || ((K5N) interfaceC44505Kxn).A04 == null) {
            return;
        }
        interfaceC44505Kxn.Bpd();
    }

    private void A01() {
        if (this.A03 && this.A04) {
            A00();
            return;
        }
        if (this.A02) {
            this.A05.A00(HXC.ON_DETACH_CONTROLLER);
            this.A02 = false;
            if (A06()) {
                this.A01.C0D();
            }
        }
    }

    public void A02() {
        this.A05.A00(HXC.ON_HOLDER_ATTACH);
        this.A03 = true;
        A01();
    }

    public void A03() {
        this.A05.A00(HXC.ON_HOLDER_DETACH);
        this.A03 = false;
        A01();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(HWS hws) {
        boolean z;
        this.A05.A00(HXC.ON_SET_HIERARCHY);
        boolean zA06 = A06();
        HWS hws2 = this.A00;
        HWU hwu = hws2 == null ? null : hws2.A05;
        if (hwu instanceof InterfaceC44084Kqp) {
            hwu.A01 = null;
        }
        C0CO.A02(hws);
        this.A00 = hws;
        HWU hwu2 = hws.A05;
        if (hwu2 != null) {
            z = hwu2.isVisible();
        }
        CeN(z);
        HWS hws3 = this.A00;
        HWU hwu3 = hws3 == null ? null : hws3.A05;
        if (hwu3 instanceof InterfaceC44084Kqp) {
            hwu3.A01 = this;
        }
        if (zA06) {
            this.A01.Czl(hws);
        }
    }

    public void A05(InterfaceC44505Kxn interfaceC44505Kxn) {
        boolean z = this.A02;
        if (z) {
            this.A05.A00(HXC.ON_DETACH_CONTROLLER);
            this.A02 = false;
            if (A06()) {
                this.A01.C0D();
            }
        }
        if (A06()) {
            this.A05.A00(HXC.ON_CLEAR_OLD_CONTROLLER);
            this.A01.Czl(null);
        }
        this.A01 = interfaceC44505Kxn;
        HWO hwo = this.A05;
        if (interfaceC44505Kxn != null) {
            hwo.A00(HXC.ON_SET_CONTROLLER);
            this.A01.Czl(this.A00);
        } else {
            hwo.A00(HXC.ON_CLEAR_CONTROLLER);
        }
        if (z) {
            A00();
        }
    }

    public boolean A06() {
        InterfaceC44505Kxn interfaceC44505Kxn = this.A01;
        return interfaceC44505Kxn != null && ((K5N) interfaceC44505Kxn).A04 == this.A00;
    }

    public boolean A07(MotionEvent motionEvent) {
        K5N k5n;
        C40232J5v c40232J5v;
        K5N k5n2;
        if (!A06() || (c40232J5v = (k5n = (K5N) this.A01).A05) == null || (!c40232J5v.A05 && !k5n.A0J())) {
            return false;
        }
        C40232J5v c40232J5v2 = k5n.A05;
        int action = motionEvent.getAction();
        if (action == 0) {
            c40232J5v2.A05 = true;
            c40232J5v2.A06 = true;
            c40232J5v2.A03 = motionEvent.getEventTime();
            c40232J5v2.A00 = motionEvent.getX();
            c40232J5v2.A01 = motionEvent.getY();
            return true;
        }
        if (action == 1) {
            c40232J5v2.A05 = false;
            float fA01 = AbstractC165607oQ.A01(motionEvent.getX(), c40232J5v2.A00);
            float f = c40232J5v2.A02;
            if (fA01 > f || AbstractC165607oQ.A01(motionEvent.getY(), c40232J5v2.A01) > f) {
                c40232J5v2.A06 = false;
            }
            if (c40232J5v2.A06 && motionEvent.getEventTime() - c40232J5v2.A03 <= ViewConfiguration.getLongPressTimeout() && (k5n2 = c40232J5v2.A04) != null) {
                k5n2.A0I();
            }
        } else if (action == 2) {
            float fA012 = AbstractC165607oQ.A01(motionEvent.getX(), c40232J5v2.A00);
            float f2 = c40232J5v2.A02;
            if (fA012 <= f2 && AbstractC165607oQ.A01(motionEvent.getY(), c40232J5v2.A01) <= f2) {
                return true;
            }
        } else {
            if (action != 3) {
                return true;
            }
            c40232J5v2.A05 = false;
        }
        c40232J5v2.A06 = false;
        return true;
    }

    @Override // p000X.InterfaceC44419KwN
    public void CeN(boolean z) {
        if (this.A04 != z) {
            this.A05.A00(z ? HXC.ON_DRAWABLE_SHOW : HXC.ON_DRAWABLE_HIDE);
            this.A04 = z;
            A01();
        }
    }

    @Override // p000X.InterfaceC44419KwN
    public void onDraw() {
        if (this.A02) {
            return;
        }
        AbstractC17300kB.A04(HWO.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.A01)), toString());
        this.A03 = true;
        this.A04 = true;
        A01();
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        c82733sbA00.A01("controllerAttached", this.A02);
        c82733sbA00.A01("holderAttached", this.A03);
        c82733sbA00.A01("drawableVisible", this.A04);
        C82733sb.A00(c82733sbA00, this.A05.toString(), "events");
        return c82733sbA00.toString();
    }
}
