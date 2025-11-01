package p000X;

import android.os.Handler;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Pbx extends RHS {
    public Handler A00;
    public final HashMap A01 = AnonymousClass001.A0w();

    @Override // p000X.RHS
    public void A03() {
        this.A00 = Util.A0H(null);
    }

    @Override // p000X.RHS
    public void A04() {
        HashMap map = this.A01;
        Iterator itA11 = AnonymousClass001.A11(map);
        while (itA11.hasNext()) {
            C52563PpW c52563PpW = (C52563PpW) itA11.next();
            InterfaceC55962RtK interfaceC55962RtK = c52563PpW.A02;
            interfaceC55962RtK.Cn3(c52563PpW.A01);
            C53863Qha c53863Qha = c52563PpW.A00;
            RHS rhs = (RHS) interfaceC55962RtK;
            CopyOnWriteArrayList copyOnWriteArrayList = rhs.A04.A02;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C52498PoQ c52498PoQ = (C52498PoQ) it.next();
                if (c52498PoQ.A01 == c53863Qha) {
                    copyOnWriteArrayList.remove(c52498PoQ);
                }
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = rhs.A03.A02;
            Iterator it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                C52495PoN c52495PoN = (C52495PoN) it2.next();
                if (c52495PoN.A01 == c53863Qha) {
                    copyOnWriteArrayList2.remove(c52495PoN);
                }
            }
        }
        map.clear();
    }

    public final void A05(InterfaceC55962RtK interfaceC55962RtK, final Object obj) {
        HashMap map = this.A01;
        AbstractC116205dI.A05(!map.containsKey(obj));
        InterfaceC55767Rp2 interfaceC55767Rp2 = new InterfaceC55767Rp2() { // from class: X.RHQ
            @Override // p000X.InterfaceC55767Rp2
            public final void CVL(Timeline timeline, InterfaceC55962RtK interfaceC55962RtK2) {
                int i;
                Pbx pbx = this.A00;
                Object obj2 = obj;
                if (!(pbx instanceof C52125Pbz)) {
                    Pc0 pc0 = (Pc0) pbx;
                    if (pc0.A03 == null) {
                        Pc0.A00(timeline, pc0);
                        return;
                    }
                    return;
                }
                C52125Pbz c52125Pbz = (C52125Pbz) pbx;
                Number number = (Number) obj2;
                if (c52125Pbz.A03 == null) {
                    int i2 = c52125Pbz.A00;
                    int iA01 = timeline.A01();
                    if (i2 == -1) {
                        c52125Pbz.A00 = iA01;
                        i = iA01;
                    } else {
                        i = c52125Pbz.A00;
                        if (iA01 != i) {
                            C52136Pck c52136Pck = new C52136Pck();
                            c52136Pck.reason = 0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c52125Pbz.A03 = c52136Pck;
                            return;
                        }
                    }
                    if (c52125Pbz.A09.length == 0) {
                        int length = c52125Pbz.A07.length;
                        int[] iArrA1Z = AbstractC36435HSq.A1Z();
                        iArrA1Z[1] = length;
                        iArrA1Z[0] = i;
                        c52125Pbz.A09 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iArrA1Z);
                    }
                    ArrayList arrayList = c52125Pbz.A04;
                    arrayList.remove(interfaceC55962RtK2);
                    Timeline[] timelineArr = c52125Pbz.A07;
                    timelineArr[number.intValue()] = timeline;
                    if (arrayList.isEmpty()) {
                        c52125Pbz.A02(timelineArr[0]);
                    }
                }
            }
        };
        C53863Qha c53863Qha = new C53863Qha(this, obj);
        C52563PpW c52563PpW = new C52563PpW();
        c52563PpW.A02 = interfaceC55962RtK;
        c52563PpW.A01 = interfaceC55767Rp2;
        c52563PpW.A00 = c53863Qha;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(obj, c52563PpW);
        Handler handler = this.A00;
        AbstractC116205dI.A01(handler);
        RHS rhs = (RHS) interfaceC55962RtK;
        AbstractC116205dI.A01(handler);
        C53858QhV c53858QhV = rhs.A04;
        AbstractC116205dI.A01(handler);
        CopyOnWriteArrayList copyOnWriteArrayList = c53858QhV.A02;
        C52498PoQ c52498PoQ = new C52498PoQ();
        c52498PoQ.A00 = handler;
        c52498PoQ.A01 = c53863Qha;
        copyOnWriteArrayList.add(c52498PoQ);
        Handler handler2 = this.A00;
        AbstractC116205dI.A01(handler2);
        AbstractC116205dI.A01(handler2);
        QRm qRm = rhs.A03;
        AbstractC116205dI.A01(handler2);
        CopyOnWriteArrayList copyOnWriteArrayList2 = qRm.A02;
        C52495PoN c52495PoN = new C52495PoN();
        c52495PoN.A00 = handler2;
        c52495PoN.A01 = c53863Qha;
        copyOnWriteArrayList2.add(c52495PoN);
        QQp qQp = super.A01;
        AbstractC116205dI.A02(qQp);
        interfaceC55962RtK.Cir(qQp, interfaceC55767Rp2);
        if (AbstractC50863Ofy.A1T(this.A05)) {
            return;
        }
        interfaceC55962RtK.AOK(interfaceC55767Rp2);
    }

    @Override // p000X.InterfaceC55962RtK
    public void Bjk() {
        Iterator itA11 = AnonymousClass001.A11(this.A01);
        while (itA11.hasNext()) {
            ((C52563PpW) itA11.next()).A02.Bjk();
        }
    }
}
