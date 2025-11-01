package p000X;

import android.os.Handler;
import java.util.concurrent.TimeUnit;

/* renamed from: X.PtV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52795PtV {
    public double A00;
    public double A01;
    public double A02;
    public long A03;
    public InterfaceC55720RnL A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public long A08;

    /* JADX WARN: Removed duplicated region for block: B:26:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A00(PfR pfR, Object obj, double d) {
        double d2;
        if (d >= 0.0d && d <= 1.0d) {
            boolean z = this.A06;
            if (z || this.A07) {
                if (pfR == PfR.A04) {
                    this.A00 = d;
                    this.A02 = d;
                }
                if (pfR == PfR.A02) {
                    this.A00 = d;
                }
                if (pfR == PfR.A05) {
                    this.A02 = d;
                }
                if (this.A07) {
                    d2 = z ? 0.2d : 0.0d;
                    d = (this.A00 * d2) + (this.A02 * (1.0d - d2));
                } else {
                    if (z) {
                        d2 = 1.0d;
                    }
                    d = (this.A00 * d2) + (this.A02 * (1.0d - d2));
                }
            }
            if (!this.A05 || d > this.A01) {
                long jAMU = this.A04.AMU();
                double d3 = d - 1.0d;
                if ((d3 >= 0.0d && d3 < 1.0E-5d) || jAMU - this.A08 >= this.A03) {
                    this.A01 = d;
                    this.A08 = jAMU;
                    if (this instanceof P6A) {
                        InterfaceC55970RtT interfaceC55970RtT = ((P6A) this).A00;
                        if (interfaceC55970RtT != null) {
                            interfaceC55970RtT.CMv(d);
                        }
                    } else if (this instanceof P6B) {
                        P6B p6b = (P6B) this;
                        C54066QnY c54066QnY = p6b.A01;
                        R4Y r4y = p6b.A00;
                        C53769Qah c53769Qah = r4y.A01;
                        float f = (float) d;
                        if (f < 0.0f) {
                            f = 0.0f;
                        } else if (f > 1.0f) {
                            f = 1.0f;
                        }
                        synchronized (c54066QnY) {
                            c54066QnY.A0A.A01.CSs(c53769Qah, f);
                        }
                        R4Y.A02(r4y, null, "onBytesUploaded segment=%s, bytes=%s", AbstractC50863Ofy.A1Z(R4Y.A00(r4y), r4y.A00));
                    } else {
                        Number number = (Number) obj;
                        RBW rbw = ((P69) this).A00;
                        float f2 = (float) d;
                        long millis = number != null ? TimeUnit.MICROSECONDS.toMillis(number.longValue()) : 0L;
                        InterfaceC55733RnY interfaceC55733RnY = rbw.A0J;
                        if (interfaceC55733RnY != null) {
                            Handler handler = rbw.A0B;
                            if (handler == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            handler.removeMessages(1);
                            Handler handler2 = rbw.A0B;
                            if (handler2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            AbstractC93734aB.A1I(handler2, new Object[]{interfaceC55733RnY, Float.valueOf(f2), Long.valueOf(millis)}, 1);
                        }
                    }
                }
            }
        }
    }
}
