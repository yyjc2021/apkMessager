package p000X;

import android.os.Looper;
import androidx.media3.common.Timeline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class RHS implements InterfaceC55962RtK {
    public Looper A00;
    public QQp A01;
    public Timeline A02;
    public final ArrayList A06 = AnonymousClass001.A0u(1);
    public final HashSet A05 = new HashSet(1);
    public final C53858QhV A04 = new C53858QhV();
    public final QRm A03 = new QRm();

    private void A01() {
        if (this instanceof Pbx) {
            Iterator itA11 = AnonymousClass001.A11(((Pbx) this).A01);
            while (itA11.hasNext()) {
                C52563PpW c52563PpW = (C52563PpW) itA11.next();
                InterfaceC55962RtK interfaceC55962RtK = c52563PpW.A02;
                InterfaceC55767Rp2 interfaceC55767Rp2 = c52563PpW.A01;
                RHS rhs = (RHS) interfaceC55962RtK;
                AbstractC116205dI.A01(rhs.A00);
                HashSet hashSet = rhs.A05;
                boolean zIsEmpty = hashSet.isEmpty();
                hashSet.add(interfaceC55767Rp2);
                if (zIsEmpty) {
                    rhs.A01();
                }
            }
        }
    }

    public final void A02(Timeline timeline) {
        this.A02 = timeline;
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            ((InterfaceC55767Rp2) it.next()).CVL(timeline, this);
        }
    }

    public abstract void A03();

    public abstract void A04();

    @Override // p000X.InterfaceC55962RtK
    public final void AOK(InterfaceC55767Rp2 interfaceC55767Rp2) {
        HashSet hashSet = this.A05;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC55767Rp2);
        if (!zIsEmpty && hashSet.isEmpty() && (this instanceof Pbx)) {
            Iterator itA11 = AnonymousClass001.A11(((Pbx) this).A01);
            while (itA11.hasNext()) {
                C52563PpW c52563PpW = (C52563PpW) itA11.next();
                c52563PpW.A02.AOK(c52563PpW.A01);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000b  */
    @Override // p000X.InterfaceC55962RtK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Cir(QQp qQp, InterfaceC55767Rp2 interfaceC55767Rp2) {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.A00;
        if (looper != null) {
            z = looper == looperMyLooper;
        }
        AbstractC116205dI.A05(z);
        this.A01 = qQp;
        Timeline timeline = this.A02;
        this.A06.add(interfaceC55767Rp2);
        if (this.A00 == null) {
            this.A00 = looperMyLooper;
            this.A05.add(interfaceC55767Rp2);
            A03();
        } else if (timeline != null) {
            HashSet hashSet = this.A05;
            boolean zIsEmpty = hashSet.isEmpty();
            hashSet.add(interfaceC55767Rp2);
            if (zIsEmpty) {
                A01();
            }
            interfaceC55767Rp2.CVL(timeline, this);
        }
    }

    @Override // p000X.InterfaceC55962RtK
    public final void Cn3(InterfaceC55767Rp2 interfaceC55767Rp2) {
        ArrayList arrayList = this.A06;
        arrayList.remove(interfaceC55767Rp2);
        if (!arrayList.isEmpty()) {
            AOK(interfaceC55767Rp2);
            return;
        }
        this.A00 = null;
        this.A02 = null;
        this.A01 = null;
        this.A05.clear();
        A04();
    }
}
