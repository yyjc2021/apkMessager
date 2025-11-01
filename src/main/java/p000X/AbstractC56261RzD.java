package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.RzD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC56261RzD {
    public Object A00;
    public final CopyOnWriteArrayList A01 = new CopyOnWriteArrayList();

    @NeverInline
    public final void A02() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
        int size = copyOnWriteArrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((UAp) copyOnWriteArrayList.get(size)).BtG(this);
            }
        }
    }

    public final void A03() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
        int size = copyOnWriteArrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((UAp) copyOnWriteArrayList.get(size)).C5k(this);
            }
        }
    }

    public final void A04() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
        int size = copyOnWriteArrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((UAp) copyOnWriteArrayList.get(size)).CRa(this);
            }
        }
    }

    public final void A05() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
        int size = copyOnWriteArrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((UAp) copyOnWriteArrayList.get(size)).Cet(this);
            }
        }
    }

    public final boolean A06() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.A01;
        for (int size = copyOnWriteArrayList.size() - 1; size >= 0; size--) {
            if (!((UAp) copyOnWriteArrayList.get(size)).D8t(this)) {
                return false;
            }
        }
        return true;
    }

    public void A07() {
        if (!(this instanceof SI1)) {
            SI0 si0 = (SI0) this;
            si0.A04();
            si0.A01.A07();
            return;
        }
        SI1 si1 = (SI1) this;
        si1.A04();
        List list = si1.A03;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC56261RzD) list.get(i)).A07();
        }
    }

    public void A08() {
        AbstractC56261RzD abstractC56261RzD;
        if (this instanceof SI1) {
            SI1 si1 = (SI1) this;
            if (!si1.A04) {
                return;
            }
            si1.A04 = false;
            abstractC56261RzD = (AbstractC56261RzD) si1.A03.get(si1.A00);
        } else {
            SI0 si0 = (SI0) this;
            if (!si0.A04) {
                return;
            }
            si0.A04 = false;
            si0.A02 = null;
            abstractC56261RzD = si0.A01;
            if (!abstractC56261RzD.A0B()) {
                return;
            }
        }
        abstractC56261RzD.A08();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A09(InterfaceC163547kd interfaceC163547kd) {
        SI0 si0;
        if (this instanceof SI1) {
            SI1 si1 = (SI1) this;
            if (si1.A04) {
                throw AnonymousClass001.A0T(C18M.A00(673));
            }
            boolean zA06 = si1.A06();
            si0 = si1;
            if (zA06) {
                si1.A05();
                List list = si1.A03;
                int size = list.size();
                for (int i = 1; i < size; i++) {
                    ((AbstractC56261RzD) list.get(i)).A07();
                }
                si1.A04 = true;
                si1.A02 = interfaceC163547kd;
                AbstractC56261RzD abstractC56261RzD = (AbstractC56261RzD) C18N.A0p(list);
                abstractC56261RzD.A01.add(si1.A01);
                abstractC56261RzD.A09(si1.A02);
                return;
            }
        } else {
            SI0 si02 = (SI0) this;
            if (si02.A03) {
                throw AnonymousClass001.A0T(AbstractC93724aA.A00(851));
            }
            si02.A03 = true;
            si02.A02 = interfaceC163547kd;
            boolean zA062 = si02.A06();
            si0 = si02;
            if (zA062) {
                si02.A05();
                si02.A04 = true;
                AbstractC56261RzD abstractC56261RzD2 = si02.A01;
                abstractC56261RzD2.A07();
                abstractC56261RzD2.A01.add(new C58931TfF(si02));
                C123435rV.A00().A02(new SI2(si02), si02.A00);
                return;
            }
        }
        si0.A02();
    }

    public void A0A(ArrayList arrayList) {
        if (!(this instanceof SI1)) {
            ((SI0) this).A01.A0A(arrayList);
            return;
        }
        List list = ((SI1) this).A03;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC56261RzD) list.get(i)).A0A(arrayList);
        }
    }

    public boolean A0B() {
        return this instanceof SI1 ? ((SI1) this).A04 : ((SI0) this).A04;
    }
}
