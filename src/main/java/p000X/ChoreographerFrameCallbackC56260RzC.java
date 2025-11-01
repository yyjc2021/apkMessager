package p000X;

import android.os.SystemClock;
import android.view.Choreographer;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RzC */
/* loaded from: classes11.dex */
public final class ChoreographerFrameCallbackC56260RzC implements Choreographer.FrameCallback {

    /* renamed from: $t */
    public final int f3276$t;
    public final Object A00;

    @NeverInline
    public ChoreographerFrameCallbackC56260RzC(Object obj, int i) {
        this.f3276$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x02bf  */
    @Override // android.view.Choreographer.FrameCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doFrame(long j) {
        Choreographer choreographer;
        Choreographer.FrameCallback frameCallback;
        long j2;
        C62G c62g;
        boolean z;
        C175428Gw c175428Gw;
        Iterator it;
        switch (this.f3276$t) {
            case 0:
                C62K c62k = ((C62M) this.A00).A02.A00;
                long jUptimeMillis = SystemClock.uptimeMillis();
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i = 0;
                while (true) {
                    ArrayList arrayList = c62k.A04;
                    if (i < arrayList.size()) {
                        U6K u6k = (U6K) arrayList.get(i);
                        if (u6k != null) {
                            C0SJ c0sj = c62k.A02;
                            Number number = (Number) c0sj.get(u6k);
                            if (number == null) {
                                C62D c62d = (C62D) u6k;
                                j2 = c62d.A06;
                                if (j2 != 0) {
                                    c62d.A06 = jUptimeMillis;
                                    C62D.A00(c62d, c62d.A02);
                                } else {
                                    long j3 = jUptimeMillis - j2;
                                    c62d.A06 = jUptimeMillis;
                                    float f = c62d.A05;
                                    C62G c62g2 = c62d.A07;
                                    double d = c62d.A02;
                                    double d2 = c62d.A03;
                                    if (f != Float.MAX_VALUE) {
                                        j3 /= 2;
                                        c62g = c62g2;
                                        C62H c62hA01 = c62g.A01(d, d2, j3);
                                        c62g2.A02 = f;
                                        c62d.A05 = Float.MAX_VALUE;
                                        d = c62hA01.A00;
                                        d2 = c62hA01.A01;
                                    } else {
                                        c62g = c62g2;
                                    }
                                    C62H c62hA012 = c62g.A01(d, d2, j3);
                                    float f2 = c62hA012.A00;
                                    c62d.A02 = f2;
                                    c62d.A03 = c62hA012.A01;
                                    float f3 = c62d.A01;
                                    float fMax = Math.max(f2, f3);
                                    c62d.A02 = fMax;
                                    float f4 = c62d.A00;
                                    float fMin = Math.min(fMax, f4);
                                    c62d.A02 = fMin;
                                    C62G c62g3 = c62d.A07;
                                    if (Math.abs(r1) >= c62g3.A07 || Math.abs(fMin - ((float) c62g3.A02)) >= c62g3.A06) {
                                        z = false;
                                    } else {
                                        fMin = (float) c62g2.A02;
                                        c62d.A02 = fMin;
                                        c62d.A03 = 0.0f;
                                        z = true;
                                    }
                                    float fMin2 = Math.min(fMin, f4);
                                    c62d.A02 = fMin2;
                                    float fMax2 = Math.max(fMin2, f3);
                                    c62d.A02 = fMax2;
                                    C62D.A00(c62d, fMax2);
                                    if (z) {
                                        C62D.A01(c62d, false);
                                    }
                                }
                            } else if (number.longValue() < jUptimeMillis2) {
                                c0sj.remove(u6k);
                                C62D c62d2 = (C62D) u6k;
                                j2 = c62d2.A06;
                                if (j2 != 0) {
                                }
                            }
                        }
                        i++;
                    } else {
                        if (c62k.A01) {
                            int size = arrayList.size();
                            while (true) {
                                size--;
                                if (size < 0) {
                                    c62k.A01 = false;
                                } else if (arrayList.get(size) == null) {
                                    arrayList.remove(size);
                                }
                            }
                        }
                        if (arrayList.size() > 0) {
                            C62M c62m = c62k.A00;
                            if (c62m == null) {
                                c62m = new C62M(c62k.A03);
                                c62k.A00 = c62m;
                            }
                            choreographer = c62m.A01;
                            frameCallback = c62m.A00;
                            break;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 1:
                C48Z.A00((C48Z) this.A00, j);
                return;
            case 2:
                C175418Gv c175418Gv = (C175418Gv) this.A00;
                if (c175418Gv.A02 && (c175428Gw = c175418Gv.A01) != null) {
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    double d3 = jUptimeMillis3 - c175418Gv.A00;
                    CopyOnWriteArraySet copyOnWriteArraySet = c175428Gw.A04;
                    Iterator it2 = copyOnWriteArraySet.iterator();
                    if (it2.hasNext()) {
                        it2.next();
                        throw AnonymousClass001.A0R("onBeforeIntegrate");
                    }
                    Set<C175438Gx> set = c175428Gw.A03;
                    for (C175438Gx c175438Gx : set) {
                        boolean zA06 = c175438Gx.A06();
                        if (zA06 && c175438Gx.A07) {
                            set.remove(c175438Gx);
                        } else {
                            double d4 = d3 / 1000.0d;
                            if (!zA06 || !c175438Gx.A07) {
                                double d5 = c175438Gx.A04 + (d4 <= 0.064d ? d4 : 0.064d);
                                c175438Gx.A04 = d5;
                                C175458Gz c175458Gz = c175438Gx.A05;
                                double d6 = c175458Gz.A01;
                                double d7 = c175458Gz.A00;
                                C175448Gy c175448Gy = c175438Gx.A09;
                                double d8 = c175448Gy.A00;
                                double d9 = c175448Gy.A01;
                                C175448Gy c175448Gy2 = c175438Gx.A0B;
                                double d10 = c175448Gy2.A00;
                                double d11 = c175448Gy2.A01;
                                while (d5 >= 0.001d) {
                                    d5 -= 0.001d;
                                    c175438Gx.A04 = d5;
                                    if (d5 < 0.001d) {
                                        C175448Gy c175448Gy3 = c175438Gx.A0A;
                                        c175448Gy3.A00 = d8;
                                        c175448Gy3.A01 = d9;
                                    }
                                    double d12 = c175438Gx.A01;
                                    double d13 = ((d12 - d10) * d6) - (d7 * d9);
                                    double d14 = d9 + (d13 * 0.001d * 0.5d);
                                    double d15 = ((d12 - (((d9 * 0.001d) * 0.5d) + d8)) * d6) - (d7 * d14);
                                    double d16 = d9 + (d15 * 0.001d * 0.5d);
                                    double d17 = ((d12 - (d8 + ((d14 * 0.001d) * 0.5d))) * d6) - (d7 * d16);
                                    d10 = d8 + (d16 * 0.001d);
                                    d11 = d9 + (d17 * 0.001d);
                                    d8 += (d9 + ((d14 + d16) * 2.0d) + d11) * 0.16666666666666666d * 0.001d;
                                    d9 += (d13 + ((d15 + d17) * 2.0d) + (((d12 - d10) * d6) - (d7 * d11))) * 0.16666666666666666d * 0.001d;
                                }
                                c175448Gy2.A00 = d10;
                                c175448Gy2.A01 = d11;
                                c175448Gy.A00 = d8;
                                c175448Gy.A01 = d9;
                                if (d5 > 0.0d) {
                                    double d18 = d5 / 0.001d;
                                    C175448Gy c175448Gy4 = c175438Gx.A0A;
                                    double d19 = 1.0d - d18;
                                    d8 = (d8 * d18) + (c175448Gy4.A00 * d19);
                                    c175448Gy.A00 = d8;
                                    c175448Gy.A01 = (d9 * d18) + (c175448Gy4.A01 * d19);
                                }
                                boolean z2 = true;
                                if (c175438Gx.A06()) {
                                    if (d6 > 0.0d) {
                                        double d20 = c175438Gx.A01;
                                        c175438Gx.A03 = d20;
                                        c175448Gy.A00 = d20;
                                    } else {
                                        c175438Gx.A01 = d8;
                                        c175438Gx.A03 = d8;
                                    }
                                    c175438Gx.A03(0.0d);
                                    zA06 = true;
                                    if (c175438Gx.A07) {
                                        c175438Gx.A07 = false;
                                    }
                                    if (zA06) {
                                        z2 = false;
                                    } else {
                                        c175438Gx.A07 = true;
                                    }
                                    it = c175438Gx.A0D.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC60125U9o interfaceC60125U9o = (InterfaceC60125U9o) it.next();
                                        interfaceC60125U9o.CVZ(c175438Gx);
                                        if (z2) {
                                            interfaceC60125U9o.CVV(c175438Gx);
                                        }
                                    }
                                } else {
                                    if (c175438Gx.A06 && d6 > 0.0d) {
                                        double d21 = c175438Gx.A03;
                                        double d22 = c175438Gx.A01;
                                        if ((d21 < d22 && d8 > d22) || (d21 > d22 && d8 < d22)) {
                                        }
                                    }
                                    if (c175438Gx.A07) {
                                    }
                                    if (zA06) {
                                    }
                                    it = c175438Gx.A0D.iterator();
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                        }
                    }
                    if (set.isEmpty()) {
                        c175428Gw.A00 = true;
                    }
                    Iterator it3 = copyOnWriteArraySet.iterator();
                    if (it3.hasNext()) {
                        it3.next();
                        throw AnonymousClass001.A0R("onAfterIntegrate");
                    }
                    if (c175428Gw.A00) {
                        C175418Gv c175418Gv2 = c175428Gw.A01;
                        c175418Gv2.A02 = false;
                        c175418Gv2.A04.removeFrameCallback(c175418Gv2.A03);
                    }
                    c175418Gv.A00 = jUptimeMillis3;
                    choreographer = c175418Gv.A04;
                    frameCallback = c175418Gv.A03;
                    break;
                } else {
                    return;
                }
            default:
                C56351S2g c56351S2g = (C56351S2g) this.A00;
                long j4 = c56351S2g.A00;
                if (j4 == 0) {
                    j4 = j - 16000000;
                    c56351S2g.A00 = j4;
                }
                long millis = TimeUnit.NANOSECONDS.toMillis(j - j4);
                c56351S2g.A00 = j;
                List list = c56351S2g.A07;
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    TF6 tf6 = (TF6) it4.next();
                    float f5 = millis / 1000.0f;
                    TG4 tg4 = tf6.A03;
                    tg4.A00(f5);
                    TFF tff = tf6.A04;
                    tg4.A01(tff, f5);
                    tf6.A00 += millis;
                    if (!c56351S2g.getBounds().isEmpty() && tg4.A09 > 0.0f && tff.A06 - (tf6.A02.A00 * tff.A03) > c56351S2g.getBounds().bottom) {
                        it4.remove();
                    }
                }
                c56351S2g.invalidateSelf();
                if (list.isEmpty()) {
                    c56351S2g.A00 = 0L;
                    TBG tbg = c56351S2g.A04;
                    if (tbg != null) {
                        tbg.A00.A00();
                        return;
                    }
                    return;
                }
                choreographer = c56351S2g.A03;
                frameCallback = c56351S2g.A02;
                break;
                break;
        }
        choreographer.postFrameCallback(frameCallback);
    }
}
