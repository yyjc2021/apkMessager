package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class R8W implements InterfaceC55954RtA {

    /* renamed from: $t */
    public final int f3177$t;
    public final Object A00;

    public R8W(Object obj, int i) {
        this.f3177$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void BxD(C53689QWx c53689QWx) {
        if (this.f3177$t != 0) {
            P3D p3d = (P3D) this.A00;
            if (p3d.A03.get()) {
                List list = p3d.A01.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC55952Rt8) list.get(i)).Bx9(c53689QWx);
                }
            }
        }
    }

    @Override // p000X.InterfaceC55954RtA
    public void BxS(C53689QWx c53689QWx) {
        int i = this.f3177$t;
        Object obj = this.A00;
        if (i == 0) {
            ((P2Y) obj).A00 = true;
            return;
        }
        P3D p3d = (P3D) obj;
        if (AbstractC44812L6r.A1Y(p3d.A03)) {
            List list = p3d.A01.A00;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((InterfaceC55952Rt8) list.get(i2)).BxQ(c53689QWx);
            }
        }
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void BxZ(Exception exc) {
        if (this.f3177$t != 0) {
            List list = ((P3D) this.A00).A01.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC55952Rt8) list.get(i)).BxY(exc);
            }
        }
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void Bxc(String str, String str2) {
        if (this.f3177$t != 0) {
            P3D p3d = (P3D) this.A00;
            InterfaceC56101Rvr interfaceC56101Rvr = (InterfaceC56101Rvr) ((P3E) p3d).A00.Afq(AbstractC53361QDt.A01);
            if (interfaceC56101Rvr == null || !AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A09, interfaceC56101Rvr) || p3d.A03.compareAndSet(true, false)) {
                List list = p3d.A01.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC55952Rt8) list.get(i)).Bxb(str, str2);
                }
            }
        }
    }

    @Override // p000X.InterfaceC55954RtA
    public void C0s() {
        if (this.f3177$t == 0) {
            P2Y p2y = (P2Y) this.A00;
            p2y.A00 = false;
            C54043Qmt.A03(p2y.A02, this);
            return;
        }
        P3D p3d = (P3D) this.A00;
        if (p3d.A03.compareAndSet(true, false)) {
            List list = p3d.A01.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC55952Rt8) list.get(i)).C0q();
            }
        }
    }

    @Override // p000X.InterfaceC55954RtA
    public void C0u(Exception exc) {
        if (this.f3177$t == 0) {
            P2Y p2y = (P2Y) this.A00;
            p2y.A00 = false;
            C54043Qmt.A03(p2y.A02, this);
            return;
        }
        P3D p3d = (P3D) this.A00;
        if (p3d.A03.compareAndSet(true, false)) {
            List list = p3d.A01.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC55952Rt8) list.get(i)).C0t(exc);
            }
        }
    }
}
