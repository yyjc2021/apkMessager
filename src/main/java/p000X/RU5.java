package p000X;

import android.content.Context;
import android.graphics.RectF;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RU5 implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$initialiseMediaPipeline$1";
    public final /* synthetic */ RBR A00;
    public final /* synthetic */ HashMap A01;
    public final /* synthetic */ Map A02;

    public RU5(RBR rbr, HashMap map, Map map2) {
        this.A02 = map2;
        this.A01 = map;
        this.A00 = rbr;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x009c A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        InterfaceC56156Rwv c51794P2z;
        boolean zA1k;
        boolean z;
        int i5;
        Map map = this.A02;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object obj = this.A01.get(entryA13.getKey());
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str = ((C53778Qax) obj).A02;
            RBR rbr = this.A00;
            int iA0G = AbstractC50864Ofz.A0G(entryA13);
            InterfaceC55911RsD interfaceC55911RsD = (InterfaceC55911RsD) entryA13.getValue();
            if (interfaceC55911RsD instanceof C54446R6e) {
                boolean z2 = rbr.A0V;
                InterfaceC55993Rtu interfaceC55993RtuAyT = rbr.A0A.AyT();
                if (z2) {
                    interfaceC55993RtuAyT.D05(null, str);
                } else {
                    interfaceC55993RtuAyT.D04(null, iA0G);
                }
            } else {
                boolean z3 = interfaceC55911RsD instanceof R6D;
                InterfaceC55911RsD interfaceC55911RsD2 = interfaceC55911RsD;
                if (z3) {
                    Map map2 = rbr.A0Q;
                    Integer numValueOf = Integer.valueOf(iA0G);
                    Object obj2 = map2.get(numValueOf);
                    if (obj2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (!(obj2 instanceof R6D)) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    R6D r6d = (R6D) obj2;
                    r6d.A02(-((R3B) r6d.A07).A02.A05, true);
                    r6d.A04 = null;
                    Map map3 = rbr.A0O;
                    interfaceC55911RsD2 = r6d;
                    if (map3 != null) {
                        Object obj3 = map3.get(numValueOf);
                        if (obj3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        InterfaceC55911RsD interfaceC55911RsD3 = (InterfaceC55911RsD) obj3;
                        InterfaceC55992Rtt interfaceC55992Rtt = rbr.A0E;
                        if (interfaceC55992Rtt == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        r6d.AAP(interfaceC55992Rtt);
                        interfaceC55911RsD2 = interfaceC55911RsD3;
                    }
                }
                R6B r6b = new R6B(rbr.A0D, null, interfaceC55911RsD2, true, rbr.A0Z);
                if (!RBR.A03(rbr)) {
                    if (interfaceC55911RsD2.AtD() == 6) {
                        zA1k = rbr.A0L.A1w();
                    } else {
                        if (interfaceC55911RsD2.AtD() == 7) {
                            zA1k = rbr.A0L.A1k();
                        }
                        z = rbr.A0V;
                        InterfaceC55993Rtu interfaceC55993RtuAyT2 = rbr.A0A.AyT();
                        if (z) {
                            interfaceC55993RtuAyT2.D05(r6b, str);
                        } else {
                            interfaceC55993RtuAyT2.D04(r6b, iA0G);
                        }
                    }
                    i5 = zA1k ? 3 : 7;
                    z = rbr.A0V;
                    InterfaceC55993Rtu interfaceC55993RtuAyT22 = rbr.A0A.AyT();
                    if (z) {
                    }
                }
                r6b.A00 = i5;
                z = rbr.A0V;
                InterfaceC55993Rtu interfaceC55993RtuAyT222 = rbr.A0A.AyT();
                if (z) {
                }
            }
        }
        RBR rbr2 = this.A00;
        C53734QZx c53734QZx = rbr2.A0G;
        if (c53734QZx.A0B % 180 != 0) {
            i = c53734QZx.A0A;
            i2 = c53734QZx.A0C;
        } else {
            i = c53734QZx.A0C;
            i2 = c53734QZx.A0A;
        }
        if (map.get(0) instanceof R6D) {
            Object obj4 = map.get(0);
            if (obj4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!(obj4 instanceof R6D)) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            QKB qkb = ((R3B) ((R6D) obj4).A07).A02;
            i4 = qkb.A01;
            i3 = i4;
            int i6 = qkb.A02;
            if (qkb.A05 % 180 != 0) {
                i3 = i6;
            } else {
                i4 = i6;
            }
        } else {
            i3 = i2;
            i4 = i;
        }
        InterfaceC55917RsL interfaceC55917RsL = rbr2.A0H;
        C52399Pmf c52399Pmf = rbr2.A0J;
        QSX qsx = rbr2.A0L;
        if (interfaceC55917RsL.AHa(c53734QZx, rbr2.A0b, c52399Pmf, qsx)) {
            rbr2.A04();
            return;
        }
        QYK qyk = rbr2.A0D;
        Context context = rbr2.A06;
        C54044Qmv c54044Qmv = rbr2.A0b;
        InterfaceC56149Rwo interfaceC56149Rwo = rbr2.A0A;
        C174988Ev c174988Ev = new C174988Ev();
        C24750yX.A0G(qyk, 0);
        AbstractC93764aE.A0j(1, context, c54044Qmv, interfaceC56149Rwo);
        C24750yX.A0G(qsx, 7);
        R6N r6nA00 = QT9.A00(interfaceC56149Rwo, qyk, c54044Qmv, qsx);
        List listA14 = AbstractC50863Ofy.A14(PfR.A05, c54044Qmv.A00);
        if (r6nA00 == null || listA14 == null) {
            c51794P2z = new C51794P2z(qyk);
        } else {
            QT9.A01(context, interfaceC56149Rwo, c174988Ev, r6nA00, qsx, listA14, 1.0f, true);
            c51794P2z = r6nA00;
        }
        interfaceC56149Rwo.D1E(c51794P2z);
        rbr2.A04();
        interfaceC56149Rwo.DIl(0, i4, i3, i, i2, false);
        InterfaceC55993Rtu interfaceC55993RtuAyT3 = interfaceC56149Rwo.AyT();
        RectF rectF = c53734QZx.A0E;
        if (rectF == null) {
            rectF = C53734QZx.A0P;
        }
        C54448R6h c54448R6h = (C54448R6h) interfaceC55993RtuAyT3;
        C53537QNc.A00(c54448R6h.A03, c54448R6h.A07, 0).A00 = (rectF.top == 0.0f && rectF.left == 0.0f && rectF.right == 1.0f && rectF.bottom == 1.0f) ? null : new RectF(rectF);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(c53734QZx.A0C);
        sbA0k.append("x");
        sbA0k.append(c53734QZx.A0A);
        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0k.append("rotation:");
        sbA0k.append(c53734QZx.A0B);
        QMW qmw = qyk.A00;
        String string = sbA0k.toString();
        synchronized (qmw) {
            qmw.A00.put("ARFrameLiteRenderer.outputMetadata", string);
        }
    }
}
