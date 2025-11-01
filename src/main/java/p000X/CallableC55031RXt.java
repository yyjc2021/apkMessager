package p000X;

import android.hardware.camera2.CameraAccessException;
import java.util.concurrent.Callable;

/* renamed from: X.RXt */
/* loaded from: classes10.dex */
public final class CallableC55031RXt implements Callable {

    /* renamed from: $t */
    public final int f3216$t;
    public final Object A00;
    public final boolean A01;
    public final boolean A02;

    public CallableC55031RXt(Object obj, int i, boolean z, boolean z2) {
        this.f3216$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = z2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f3216$t) {
            case 0:
                R8H r8h = (R8H) this.A00;
                boolean z = this.A02;
                boolean z2 = this.A01;
                if (!r8h.isConnected()) {
                    throw new C55179Rbs(AbstractC165597oP.A00(332));
                }
                QRE qre = r8h.A09;
                qre.A05.A06("Lock focus can only happen on the Optic thread.");
                if (!qre.A09) {
                    qre.A07 = false;
                    QRE.A00(null, qre.A02, qre, C0RG.A0j);
                } else if (qre.A09) {
                    int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0E, qre.A04.A02(qre.A00));
                    if (iA0D == 1 || iA0D == 2) {
                        qre.A06 = false;
                        if (!qre.A07 && !qre.A08) {
                            qre.A03(null, null);
                        }
                    }
                }
                if (!z && !z2) {
                    return null;
                }
                C51803P3i c51803P3iA00 = r8h.A0E.A00(r8h.A00);
                if (z) {
                    AbstractC53851QhI.A03(AbstractC53883Qhv.A0P, c51803P3iA00, true);
                }
                if (z2) {
                    AbstractC53851QhI.A03(AbstractC53883Qhv.A0R, c51803P3iA00, true);
                }
                c51803P3iA00.A02();
                return null;
            case 1:
                R8G r8g = (R8G) this.A00;
                if (!r8g.isConnected() || r8g.A0B == null) {
                    throw new C55179Rbs("Camera disconnected, failed to lock automatics (focus, AE, AWB)");
                }
                boolean z3 = this.A01;
                if (z3 || this.A02) {
                    C53735QZy c53735QZy = new C53735QZy();
                    if (z3) {
                        c53735QZy.A02(AbstractC53883Qhv.A0P, true);
                    }
                    if (this.A02) {
                        c53735QZy.A02(AbstractC53883Qhv.A0R, true);
                    }
                    r8g.BkU(new P3R(1), c53735QZy.A01());
                }
                C52888PvA c52888PvA = r8g.A0U;
                c52888PvA.A0D = false;
                c52888PvA.A00();
                return null;
            case 2:
                R8G r8g2 = (R8G) this.A00;
                if (!r8g2.isConnected() || r8g2.A0B == null) {
                    throw new C55179Rbs("Camera disconnected, failed to unlock automatics (focus, AE, AWB)");
                }
                boolean z4 = this.A01;
                if (z4 || this.A02) {
                    C53735QZy c53735QZy2 = new C53735QZy();
                    if (z4) {
                        c53735QZy2.A02(AbstractC53883Qhv.A0P, false);
                    }
                    if (this.A02) {
                        c53735QZy2.A02(AbstractC53883Qhv.A0R, false);
                    }
                    r8g2.BkU(new P3R(1), c53735QZy2.A01());
                }
                r8g2.A0U.A0D = true;
                return null;
            default:
                try {
                    ((C54055QnF) this.A00).A0B(this.A01, this.A02);
                    return null;
                } catch (CameraAccessException | IllegalArgumentException unused) {
                    return null;
                } catch (Exception e) {
                    throw new C55160RbY(AbstractC10760Rg.A1C("Could not start preview: ", e));
                }
        }
    }
}
