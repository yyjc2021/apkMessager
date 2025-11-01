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

/* renamed from: X.Oif */
/* loaded from: classes10.dex */
public abstract class AbstractC51021Oif extends AbstractC51019Oid {
    public Handler A00;
    public InterfaceC55897Rrz A01;
    public final HashMap A02 = AnonymousClass001.A0w();

    @Override // p000X.AbstractC51019Oid
    public void A0B() {
        HashMap map = this.A02;
        Iterator itA11 = AnonymousClass001.A11(map);
        while (itA11.hasNext()) {
            C133006Nb c133006Nb = (C133006Nb) itA11.next();
            InterfaceC56006RuA interfaceC56006RuA = c133006Nb.A02;
            interfaceC56006RuA.Cn2(c133006Nb.A01);
            C132996Na c132996Na = c133006Nb.A00;
            interfaceC56006RuA.Cof(c132996Na);
            interfaceC56006RuA.CoU(c132996Na);
        }
        map.clear();
    }

    @Override // p000X.AbstractC51019Oid
    public void A0C(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A01 = interfaceC55897Rrz;
        this.A00 = Util.A0H(null);
    }

    public C132726Lz A0D(C132726Lz c132726Lz, Object obj) {
        if (this instanceof AbstractC51022Oig) {
            return ((AbstractC51022Oig) this).A0G(c132726Lz);
        }
        if (AnonymousClass001.A01(obj) != 0) {
            return null;
        }
        return c132726Lz;
    }

    public void A0E(Timeline timeline, InterfaceC56006RuA interfaceC56006RuA, Object obj) {
        int i;
        if (this instanceof AbstractC51022Oig) {
            ((AbstractC51022Oig) this).A0I(timeline);
            return;
        }
        C51451OtY c51451OtY = (C51451OtY) this;
        Number number = (Number) obj;
        if (c51451OtY.A01 == null) {
            int i2 = c51451OtY.A00;
            int iA01 = timeline.A01();
            if (i2 == -1) {
                c51451OtY.A00 = iA01;
                i = iA01;
            } else {
                i = c51451OtY.A00;
                if (iA01 != i) {
                    C52133Pch c52133Pch = new C52133Pch();
                    c52133Pch.reason = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51451OtY.A01 = c52133Pch;
                    return;
                }
            }
            if (c51451OtY.A02.length == 0) {
                int length = c51451OtY.A07.length;
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                iArrA1Z[1] = length;
                iArrA1Z[0] = i;
                c51451OtY.A02 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iArrA1Z);
            }
            ArrayList arrayList = c51451OtY.A05;
            arrayList.remove(interfaceC56006RuA);
            Timeline[] timelineArr = c51451OtY.A07;
            timelineArr[number.intValue()] = timeline;
            if (arrayList.isEmpty()) {
                c51451OtY.A0A(timelineArr[0]);
            }
        }
    }

    public final void A0F(InterfaceC56006RuA interfaceC56006RuA, final Object obj) {
        HashMap map = this.A02;
        AbstractC116205dI.A05(!map.containsKey(obj));
        InterfaceC55604RlR interfaceC55604RlR = new InterfaceC55604RlR() { // from class: X.6NZ
            @Override // p000X.InterfaceC55604RlR
            public final void CVK(Timeline timeline, InterfaceC56006RuA interfaceC56006RuA2) {
                this.A00.A0E(timeline, interfaceC56006RuA2, obj);
            }
        };
        C132996Na c132996Na = new C132996Na(this, obj);
        map.put(obj, new C133006Nb(c132996Na, interfaceC55604RlR, interfaceC56006RuA));
        Handler handler = this.A00;
        AbstractC116205dI.A01(handler);
        interfaceC56006RuA.A5s(handler, c132996Na);
        Handler handler2 = this.A00;
        AbstractC116205dI.A01(handler2);
        AbstractC51019Oid abstractC51019Oid = (AbstractC51019Oid) interfaceC56006RuA;
        if (handler2 != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = abstractC51019Oid.A03.A02;
            C6NY c6ny = new C6NY();
            c6ny.A00 = handler2;
            c6ny.A01 = c132996Na;
            copyOnWriteArrayList.add(c6ny);
            InterfaceC55897Rrz interfaceC55897Rrz = this.A01;
            C6M5 c6m5 = super.A00;
            if (c6m5 != null) {
                interfaceC56006RuA.Ciq(interfaceC55897Rrz, c6m5, interfaceC55604RlR);
                if (AbstractC50863Ofy.A1T(this.A06)) {
                    return;
                }
                interfaceC56006RuA.AOJ(interfaceC55604RlR);
                return;
            }
            AbstractC116205dI.A02(c6m5);
        } else {
            AbstractC116205dI.A01(handler2);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56006RuA
    public void Bjk() {
        Iterator itA11 = AnonymousClass001.A11(this.A02);
        while (itA11.hasNext()) {
            ((C133006Nb) itA11.next()).A02.Bjk();
        }
    }
}
