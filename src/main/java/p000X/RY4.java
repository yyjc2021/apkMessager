package p000X;

import android.hardware.Camera;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class RY4 implements Callable {

    /* renamed from: $t */
    public final int f3223$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public RY4(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        this.f3223$t = i3;
        this.A02 = obj;
        this.A03 = obj3;
        this.A01 = i;
        this.A04 = obj2;
        this.A00 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x01c9, code lost:
    
        if (p000X.C53984QkP.A05 != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x01e6, code lost:
    
        if (p000X.C53984QkP.A04 != false) goto L206;
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0241: INVOKE (r3v1 ?? I:X.R8H), (r4 I:X.AeD) VIRTUAL call: X.R8H.CzB(X.AeD):void A[MD:(X.AeD):void (m)], block:B:218:0x0225 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0227: INVOKE (r0v1 ?? I:int), (r5 I:int), (r2 I:java.lang.Object) STATIC call: X.Qlg.A00(int, int, java.lang.Object):void A[MD:(int, int, java.lang.Object):void (m)], block:B:218:0x0225 */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Exception {
        int iA00;
        InterfaceC22015AeD interfaceC22015AeDCzB;
        if (this.f3223$t == 0) {
            R8H r8h = (R8H) this.A02;
            QPx qPx = (QPx) this.A03;
            int i = this.A01;
            InterfaceC56101Rvr interfaceC56101Rvr = (InterfaceC56101Rvr) this.A04;
            int i2 = this.A00;
            try {
                AbstractC54007Qlg.A00(11, 0, null);
                if (r8h.A0c != null && r8h.A0c != qPx.A02) {
                    r8h.A0c.Cn5(r8h.A0c.BHG());
                    r8h.A0c = null;
                }
                C53984QkP c53984QkP = r8h.A08;
                if (!c53984QkP.A02.A09()) {
                    throw AnonymousClass001.A0T("Cannot resolve camera facing, not on the Optic thread");
                }
                if (C53984QkP.A00(c53984QkP, i) == -1) {
                    int numberOfCameras = C53984QkP.A03;
                    if (numberOfCameras == -1) {
                        if (C53984QkP.A03(c53984QkP)) {
                            numberOfCameras = C53984QkP.A03;
                        } else {
                            c53984QkP.A02.A06("Number of cameras must be loaded on background thread.");
                            numberOfCameras = Camera.getNumberOfCameras();
                            C53984QkP.A03 = numberOfCameras;
                        }
                    }
                    if (numberOfCameras <= 0) {
                        throw new P3N();
                    }
                    if (i != 0) {
                        if (i == 1) {
                            if (!C53984QkP.A03(c53984QkP)) {
                                if (C53984QkP.A00(c53984QkP, 0) != -1) {
                                    AbstractC54007Qlg.A03("CameraInventory", "Requested front camera doesn't exist, using back instead");
                                    i = 0;
                                }
                            }
                        }
                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("found ", " cameras with bad facing constants", C53984QkP.A03));
                    }
                    if (!C53984QkP.A03(c53984QkP)) {
                        if (C53984QkP.A00(c53984QkP, 1) != -1) {
                            AbstractC54007Qlg.A03("CameraInventory", "Requested back camera doesn't exist, using front instead");
                            i = 1;
                        }
                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0i("found ", " cameras with bad facing constants", C53984QkP.A03));
                    }
                }
                R8H.A0F(r8h, i);
                C53689QWx c53689QWxA08 = R8H.A08(r8h, interfaceC56101Rvr, qPx, i2);
                AbstractC54007Qlg.A00(12, r8h.A00, c53689QWxA08);
                return c53689QWxA08;
            } catch (Exception e) {
                AbstractC54007Qlg.A00(13, iA00, e);
                QMY.A00(r8h);
                QMY.A00(r8h);
                r8h.A0C.A01(iA00);
                C53556QNw c53556QNw = r8h.A0A;
                c53556QNw.A01.A00();
                c53556QNw.A02.A00();
                r8h.CzB(interfaceC22015AeDCzB);
                r8h.A0D.A06.A00();
                r8h.A0G.A00();
                R8H.A0B(r8h);
                throw e;
            }
        }
        AbstractC54007Qlg.A00(11, 0, null);
        R8G r8g = (R8G) this.A02;
        if (r8g.A0o != null && r8g.A0o != ((QPx) this.A03).A02) {
            r8g.A0o.Cn5(r8g.A0o.BHG());
        }
        QPx qPx2 = (QPx) this.A03;
        InterfaceC56020RuQ interfaceC56020RuQ = qPx2.A02;
        r8g.A0o = interfaceC56020RuQ;
        InterfaceC56056Rv4 interfaceC56056Rv4 = (InterfaceC56056Rv4) interfaceC56020RuQ.B3Q(InterfaceC56056Rv4.A00);
        r8g.A0F = interfaceC56056Rv4;
        if (interfaceC56056Rv4 == null) {
            r8g.A0F = InterfaceC56056Rv4.A01;
        }
        r8g.A0I = qPx2;
        InterfaceC56101Rvr interfaceC56101Rvr2 = (InterfaceC56101Rvr) this.A04;
        r8g.A0D = interfaceC56101Rvr2;
        Map map = (Map) interfaceC56101Rvr2.AWK(InterfaceC56101Rvr.A02);
        if (!map.isEmpty()) {
            Qm7 qm7 = r8g.A0T;
            if (!map.isEmpty()) {
                qm7.A04 = map;
                if (qm7.A03.A09()) {
                    Qm7.A03(qm7);
                }
            }
        }
        r8g.A03 = this.A00;
        r8g.A0L = AbstractC50864Ofz.A1Z(InterfaceC56101Rvr.A0L, interfaceC56101Rvr2);
        Qm7 qm72 = r8g.A0T;
        int i3 = this.A01;
        if (!qm72.A03.A09()) {
            throw AnonymousClass001.A0T("Cannot resolve camera facing, not on the Optic thread");
        }
        Qm7.A02(qm72);
        if (!qm72.A08(i3 == 1 ? 0 : 1)) {
            if (qm72.A05 == null) {
                throw AnonymousClass001.A0T("Logical cameras not initialised!");
            }
            if (qm72.A05.length == 0) {
                throw new P3N();
            }
            if (i3 == 0 && qm72.A08(0)) {
                AbstractC54007Qlg.A03("CameraInventory", "Requested back camera doesn't exist, using front instead");
                i3 = 1;
            } else {
                if (i3 != 1 || !qm72.A08(1)) {
                    StringBuilder sbA0o = AnonymousClass001.A0o("Camera 2 API - Could not get CameraInfo for CameraFacing id: ");
                    sbA0o.append(i3);
                    sbA0o.append(" Number Of Cameras: ");
                    sbA0o.append(Qm7.A06);
                    sbA0o.append(" BACK: ");
                    boolean z = Qm7.A07;
                    sbA0o.append(z);
                    sbA0o.append(" FRONT: ");
                    sbA0o.append(z);
                    C52535Pp2[] c52535Pp2Arr = qm72.A05;
                    if (c52535Pp2Arr != null) {
                        sbA0o.append(" Camera Info size: ");
                        sbA0o.append(c52535Pp2Arr.length);
                        sbA0o.append(" Camera lenses: ");
                        for (C52535Pp2 c52535Pp2 : c52535Pp2Arr) {
                            sbA0o.append(c52535Pp2.A01);
                            sbA0o.append(" ");
                        }
                    } else {
                        sbA0o.append(" Camera Info NULL");
                    }
                    throw AnonymousClass001.A0T(sbA0o.toString());
                }
                AbstractC54007Qlg.A03("CameraInventory", "Requested front camera doesn't exist, using back instead");
                i3 = 0;
            }
        }
        r8g.A0A = new C54040Qmo();
        String strA07 = qm72.A07(i3);
        try {
            R8G.A06(r8g, strA07);
            r8g.A0B(strA07);
            R8G.A03(r8g);
            R8G.A05(r8g, null, strA07, r8g.A0I.A04);
            C53689QWx c53689QWx = new C53689QWx(r8g.Ae1(), null, r8g.BDS(), r8g.A00, false);
            AbstractC54007Qlg.A00(12, r8g.A00, c53689QWx);
            return c53689QWx;
        } catch (Exception e2) {
            AbstractC54007Qlg.A00(13, 0, e2);
            r8g.AOd(null);
            throw e2;
        }
    }
}
