package p000X;

import android.view.Surface;
import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.PtM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52786PtM {
    public int A00;
    public InterfaceC56103Rvt A01;
    public InterfaceC55984Rtl A02;
    public C53777Qau A03;
    public C53777Qau A04;
    public R6H A05;

    public final void A00(C53438QHh c53438QHh, C53777Qau c53777Qau) {
        InterfaceC55993Rtu interfaceC55993RtuAyT;
        InterfaceC55993Rtu interfaceC55993RtuAyT2;
        AwakeTimeSinceBootClock awakeTimeSinceBootClockB0z = null;
        Surface surfaceA00 = c53777Qau != null ? c53777Qau.A00() : null;
        C53777Qau c53777Qau2 = this.A04;
        if (C24750yX.areEqual(surfaceA00, c53777Qau2 != null ? c53777Qau2.A00() : null)) {
            return;
        }
        R6H r6h = this.A05;
        if (r6h != null) {
            this.A04 = null;
            this.A05 = null;
            InterfaceC55984Rtl interfaceC55984Rtl = this.A02;
            if (interfaceC55984Rtl != null && (interfaceC55993RtuAyT2 = interfaceC55984Rtl.AyT()) != null) {
                interfaceC55993RtuAyT2.Com(0, r6h);
            }
        }
        this.A04 = c53777Qau;
        if (c53777Qau != null) {
            R6W r6w = c53438QHh != null ? new R6W(c53438QHh) : null;
            QYK qyk = QYK.A01;
            if (c53438QHh != null) {
                InterfaceC56158Rwx interfaceC56158Rwx = c53438QHh.A01.A0O;
                awakeTimeSinceBootClockB0z = interfaceC56158Rwx != null ? interfaceC56158Rwx.B0z() : null;
            }
            R6H r6h2 = new R6H(awakeTimeSinceBootClockB0z, qyk, r6w, c53777Qau);
            r6h2.A09 = true;
            int i = this.A00;
            r6h2.A00 = i;
            r6h2.A01 = i;
            this.A05 = r6h2;
            InterfaceC55984Rtl interfaceC55984Rtl2 = this.A02;
            if (interfaceC55984Rtl2 == null || (interfaceC55993RtuAyT = interfaceC55984Rtl2.AyT()) == null) {
                return;
            }
            interfaceC55993RtuAyT.A65(r6h2, 0);
        }
    }
}
