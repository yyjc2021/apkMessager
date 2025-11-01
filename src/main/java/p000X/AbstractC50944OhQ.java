package p000X;

import android.os.SystemClock;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.OhQ */
/* loaded from: classes10.dex */
public abstract class AbstractC50944OhQ implements InterfaceC165007nB {
    public final InterfaceC165517o7 A00;
    public final List A02;
    public final C115605cA A05;
    public volatile long A06 = 0;
    public final AbstractMap A01 = AnonymousClass001.A0w();
    public final Set A04 = AnonymousClass001.A0x();
    public final Map A03 = AnonymousClass001.A0w();

    public AbstractC50944OhQ(C115605cA c115605cA, InterfaceC165517o7 interfaceC165517o7, ArrayList arrayList) {
        this.A00 = interfaceC165517o7;
        this.A05 = c115605cA;
        this.A02 = arrayList;
    }

    public long A06(String str) {
        long jA00;
        C50959Ohf c50959Ohf = (C50959Ohf) this;
        synchronized (c50959Ohf) {
            C51020Oie c51020Oie = (C51020Oie) c50959Ohf.A08.A03.get(str);
            AbstractC116205dI.A01(c51020Oie);
            jA00 = AbstractC53264Q9q.A00(c51020Oie.A00);
        }
        return jA00;
    }

    public String A07() {
        String string;
        C50959Ohf c50959Ohf = (C50959Ohf) this;
        synchronized (c50959Ohf) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Iterator it = Collections.unmodifiableCollection(c50959Ohf.A08.A03.values()).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C51020Oie) it.next()).A04.iterator();
                while (it2.hasNext()) {
                    C116825eJ c116825eJ = (C116825eJ) it2.next();
                    long j = jElapsedRealtime - c116825eJ.A01;
                    sbA0k.append(AbstractC93724aA.A00(1290));
                    sbA0k.append(j);
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k.append("waitCount:");
                    sbA0k.append(c116825eJ.A00);
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k.append("key:");
                    sbA0k.append(c116825eJ.A06);
                    sbA0k.append("\r\n");
                }
            }
            string = sbA0k.toString();
        }
        return string;
    }

    public void A08() {
        C50959Ohf c50959Ohf = (C50959Ohf) this;
        Object obj = c50959Ohf.A0A;
        synchronized (obj) {
            if (!c50959Ohf.A01) {
                obj.wait();
            }
        }
    }

    public void A09(InterfaceC165517o7 interfaceC165517o7) {
        C50959Ohf c50959Ohf = (C50959Ohf) this;
        synchronized (c50959Ohf) {
            c50959Ohf.A0B.add(interfaceC165517o7);
        }
    }

    public void A0A(C116825eJ c116825eJ) {
        C50959Ohf c50959Ohf = (C50959Ohf) this;
        List listA14 = AbstractC50863Ofy.A14(c116825eJ.A06, c50959Ohf.A0C);
        if (listA14 != null) {
            int size = listA14.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((InterfaceC164547mM) listA14.get(size)).CVO(c50959Ohf, c116825eJ);
                }
            }
        }
        c50959Ohf.A07.CVO(c50959Ohf, c116825eJ);
    }

    public void A0B(String str, long j) {
        C50959Ohf c50959Ohf = (C50959Ohf) this;
        synchronized (c50959Ohf) {
            C53857QhR c53857QhR = new C53857QhR();
            C53857QhR.A01(c53857QhR, j);
            try {
                C50951OhX c50951OhX = c50959Ohf.A08;
                C51020Oie c51020OieA00 = c50951OhX.A00(str);
                c51020OieA00.A00 = c51020OieA00.A00.A01(c53857QhR);
                if (!r0.equals(r1)) {
                    ((C50952OhY) c50951OhX.A00).A01 = true;
                }
                c50951OhX.A01();
            } catch (IOException unused) {
            }
        }
    }

    public boolean A0C() {
        return ((C50959Ohf) this).A01;
    }
}
