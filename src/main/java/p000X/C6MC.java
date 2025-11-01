package p000X;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.Timeline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.6MC */
/* loaded from: classes4.dex */
public final class C6MC {
    public boolean A01;
    public InterfaceC55897Rrz A02;
    public final InterfaceC165097nK A03;
    public final InterfaceC161177gh A04;
    public final InterfaceC165137nQ A05;
    public final C6M5 A0B;
    public InterfaceC161787hg A00 = new C132626Lp(new Random(), new int[0]);
    public final IdentityHashMap A07 = new IdentityHashMap();
    public final Map A09 = new HashMap();
    public final List A08 = new ArrayList();
    public final HashMap A06 = new HashMap();
    public final Set A0A = new HashSet();

    public C6MC(InterfaceC165097nK interfaceC165097nK, InterfaceC161177gh interfaceC161177gh, InterfaceC165137nQ interfaceC165137nQ, C6M5 c6m5) {
        this.A0B = c6m5;
        this.A04 = interfaceC161177gh;
        this.A05 = interfaceC165137nQ;
        this.A03 = interfaceC165097nK;
    }

    private void A00(C6NB c6nb) {
        C6NC c6nc = c6nb.A02;
        InterfaceC55604RlR interfaceC55604RlR = new InterfaceC55604RlR() { // from class: X.6NV
            @Override // p000X.InterfaceC55604RlR
            public final void CVK(Timeline timeline, InterfaceC56006RuA interfaceC56006RuA) {
                ((C6LR) ((C6M7) this.A00.A04).A0L).A00.sendEmptyMessage(22);
            }
        };
        C6NW c6nw = new C6NW(c6nb, this);
        this.A06.put(c6nb, new C6NX(c6nw, interfaceC55604RlR, c6nc));
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        c6nc.A5s(new Handler(looperMyLooper, null), c6nw);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper2, null);
        CopyOnWriteArrayList copyOnWriteArrayList = ((AbstractC51019Oid) c6nc).A03.A02;
        C6NY c6ny = new C6NY();
        c6ny.A00 = handler;
        c6ny.A01 = c6nw;
        copyOnWriteArrayList.add(c6ny);
        c6nc.Ciq(this.A02, this.A0B, interfaceC55604RlR);
    }

    public static void A01(C6NB c6nb, C6MC c6mc) {
        if (c6nb.A01 && c6nb.A04.isEmpty()) {
            Object objRemove = c6mc.A06.remove(c6nb);
            AbstractC116205dI.A01(objRemove);
            C6NX c6nx = (C6NX) objRemove;
            InterfaceC56006RuA interfaceC56006RuA = c6nx.A02;
            interfaceC56006RuA.Cn2(c6nx.A01);
            C6NW c6nw = c6nx.A00;
            interfaceC56006RuA.Cof(c6nw);
            interfaceC56006RuA.CoU(c6nw);
            c6mc.A0A.remove(c6nb);
        }
    }

    public static void A02(C6MC c6mc) {
        Iterator it = c6mc.A0A.iterator();
        while (it.hasNext()) {
            C6NB c6nb = (C6NB) it.next();
            if (c6nb.A04.isEmpty()) {
                C6NX c6nx = (C6NX) c6mc.A06.get(c6nb);
                if (c6nx != null) {
                    c6nx.A02.AOJ(c6nx.A01);
                }
                it.remove();
            }
        }
    }

    public static void A03(C6MC c6mc, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            List list = c6mc.A08;
            C6NB c6nb = (C6NB) list.remove(i3);
            c6mc.A09.remove(c6nb.A03);
            int i4 = -c6nb.A02.A00.A02();
            for (int i5 = i3; i5 < list.size(); i5++) {
                ((C6NB) list.get(i5)).A00 += i4;
            }
            c6nb.A01 = true;
            if (c6mc.A01) {
                A01(c6nb, c6mc);
            }
        }
    }

    public Timeline A04() {
        List list = this.A08;
        if (list.isEmpty()) {
            return Timeline.A00;
        }
        int iA02 = 0;
        for (int i = 0; i < list.size(); i++) {
            C6NB c6nb = (C6NB) list.get(i);
            c6nb.A00 = iA02;
            iA02 += c6nb.A02.A00.A02();
        }
        return new C6MV(this.A00, list);
    }

    public Timeline A05(InterfaceC161787hg interfaceC161787hg, List list, int i) {
        int iA02;
        List list2;
        if (!list.isEmpty()) {
            this.A00 = interfaceC161787hg;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                C6NB c6nb = (C6NB) list.get(i2 - i);
                if (i2 > 0) {
                    C6NB c6nb2 = (C6NB) this.A08.get(i2 - 1);
                    iA02 = c6nb2.A00 + c6nb2.A02.A00.A02();
                } else {
                    iA02 = 0;
                }
                c6nb.A00 = iA02;
                c6nb.A01 = false;
                c6nb.A04.clear();
                int iA022 = c6nb.A02.A00.A02();
                int i3 = i2;
                while (true) {
                    list2 = this.A08;
                    if (i3 >= list2.size()) {
                        break;
                    }
                    ((C6NB) list2.get(i3)).A00 += iA022;
                    i3++;
                }
                list2.add(i2, c6nb);
                this.A09.put(c6nb.A03, c6nb);
                if (this.A01) {
                    A00(c6nb);
                    if (this.A07.isEmpty()) {
                        this.A0A.add(c6nb);
                    } else {
                        C6NX c6nx = (C6NX) this.A06.get(c6nb);
                        if (c6nx != null) {
                            c6nx.A02.AOJ(c6nx.A01);
                        }
                    }
                }
            }
        }
        return A04();
    }

    public void A06(InterfaceC55897Rrz interfaceC55897Rrz) {
        boolean z = !this.A01;
        if (!z) {
            AbstractC116205dI.A06(z);
            throw C0RU.createAndThrow();
        }
        this.A02 = interfaceC55897Rrz;
        int i = 0;
        while (true) {
            List list = this.A08;
            if (i >= list.size()) {
                this.A01 = true;
                return;
            }
            C6NB c6nb = (C6NB) list.get(i);
            A00(c6nb);
            this.A0A.add(c6nb);
            i++;
        }
    }
}
