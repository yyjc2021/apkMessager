package p000X;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.Timeline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.Oid */
/* loaded from: classes10.dex */
public abstract class AbstractC51019Oid implements InterfaceC56006RuA {
    public C6M5 A00;
    public Looper A01;
    public Timeline A02;
    public final ArrayList A05 = AnonymousClass001.A0u(1);
    public final HashSet A06 = new HashSet(1);
    public final C6N1 A04 = new C6N1();
    public final C6N2 A03 = new C6N2();

    public final void A0A(Timeline timeline) {
        this.A02 = timeline;
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            ((InterfaceC55604RlR) it.next()).CVK(timeline, this);
        }
    }

    public abstract void A0B();

    public abstract void A0C(InterfaceC55897Rrz interfaceC55897Rrz);

    @Override // p000X.InterfaceC56006RuA
    public final void A5s(Handler handler, InterfaceC164757mi interfaceC164757mi) {
        if (handler == null) {
            AbstractC116205dI.A01(handler);
            throw C0RU.createAndThrow();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.A04.A02;
        C6N7 c6n7 = new C6N7();
        c6n7.A00 = handler;
        c6n7.A01 = interfaceC164757mi;
        copyOnWriteArrayList.add(c6n7);
    }

    @Override // p000X.InterfaceC56006RuA
    public final void AOJ(InterfaceC55604RlR interfaceC55604RlR) {
        HashSet hashSet = this.A06;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC55604RlR);
        if (!zIsEmpty && hashSet.isEmpty() && (this instanceof AbstractC51021Oif)) {
            Iterator itA11 = AnonymousClass001.A11(((AbstractC51021Oif) this).A02);
            while (itA11.hasNext()) {
                C133006Nb c133006Nb = (C133006Nb) itA11.next();
                c133006Nb.A02.AOJ(c133006Nb.A01);
            }
        }
    }

    @Override // p000X.InterfaceC56006RuA
    public final void AQL(InterfaceC55604RlR interfaceC55604RlR) {
        Looper looper = this.A01;
        if (looper == null) {
            AbstractC116205dI.A01(looper);
            throw C0RU.createAndThrow();
        }
        HashSet hashSet = this.A06;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(interfaceC55604RlR);
        if (zIsEmpty && (this instanceof AbstractC51021Oif)) {
            Iterator itA11 = AnonymousClass001.A11(((AbstractC51021Oif) this).A02);
            while (itA11.hasNext()) {
                C133006Nb c133006Nb = (C133006Nb) itA11.next();
                c133006Nb.A02.AQL(c133006Nb.A01);
            }
        }
    }

    @Override // p000X.InterfaceC56006RuA
    public /* synthetic */ Timeline At7() {
        if (this instanceof AbstractC51022Oig) {
            return ((AbstractC51022Oig) this).A00.At7();
        }
        return null;
    }

    @Override // p000X.InterfaceC56006RuA
    public /* synthetic */ boolean BbI() {
        if (this instanceof AbstractC51022Oig) {
            return ((AbstractC51022Oig) this).A00.BbI();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x000b  */
    @Override // p000X.InterfaceC56006RuA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Ciq(InterfaceC55897Rrz interfaceC55897Rrz, C6M5 c6m5, InterfaceC55604RlR interfaceC55604RlR) {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.A01;
        if (looper != null) {
            z = looper == looperMyLooper;
        }
        AbstractC116205dI.A05(z);
        this.A00 = c6m5;
        Timeline timeline = this.A02;
        this.A05.add(interfaceC55604RlR);
        if (this.A01 == null) {
            this.A01 = looperMyLooper;
            this.A06.add(interfaceC55604RlR);
            A0C(interfaceC55897Rrz);
        } else if (timeline != null) {
            AQL(interfaceC55604RlR);
            interfaceC55604RlR.CVK(timeline, this);
        }
    }

    @Override // p000X.InterfaceC56006RuA
    public final void Cn2(InterfaceC55604RlR interfaceC55604RlR) {
        ArrayList arrayList = this.A05;
        arrayList.remove(interfaceC55604RlR);
        if (!arrayList.isEmpty()) {
            AOJ(interfaceC55604RlR);
            return;
        }
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        this.A06.clear();
        A0B();
    }

    @Override // p000X.InterfaceC56006RuA
    public final void CoU(InterfaceC55929Rsf interfaceC55929Rsf) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A03.A02;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C6NY c6ny = (C6NY) it.next();
            if (c6ny.A01 == interfaceC55929Rsf) {
                copyOnWriteArrayList.remove(c6ny);
            }
        }
    }

    @Override // p000X.InterfaceC56006RuA
    public final void Cof(InterfaceC164757mi interfaceC164757mi) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A04.A02;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C6N7 c6n7 = (C6N7) it.next();
            if (c6n7.A01 == interfaceC164757mi) {
                copyOnWriteArrayList.remove(c6n7);
            }
        }
    }
}
