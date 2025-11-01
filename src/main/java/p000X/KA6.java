package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KA6 implements InterfaceC44257Kte {

    /* renamed from: $t */
    public final int f2380$t;
    public final Object A00;

    @NeverInline
    public KA6(Object obj, int i) {
        this.f2380$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44257Kte
    public void C5o(boolean z) {
        InterfaceC44551KyX interfaceC44551KyX;
        switch (this.f2380$t) {
            case 0:
                if (z) {
                    KA4 ka4 = (KA4) this.A00;
                    if (ka4.A01) {
                        ka4.cancel();
                        return;
                    }
                }
                KA4 ka42 = (KA4) this.A00;
                if (ka42.A01 && !z) {
                    int i = ka42.A00 + 1;
                    ka42.A00 = i;
                    if (i != -1) {
                        interfaceC44551KyX = ka42.A02;
                        break;
                    } else {
                        Iterator it = ka42.A03.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC44257Kte) it.next()).C5o(false);
                        }
                        ka42.A01 = false;
                        ka42.A00 = 0;
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 1:
                if (z) {
                    KA3 ka3 = (KA3) this.A00;
                    if (ka3.A02) {
                        ka3.cancel();
                        return;
                    }
                }
                KA3 ka32 = (KA3) this.A00;
                if (!ka32.A02 || z) {
                    return;
                }
                int i2 = ka32.A00 + 1;
                ka32.A00 = i2;
                if (ka32.A03.length == i2) {
                    ka32.A02 = false;
                    ka32.A00 = 0;
                    Iterator it2 = ka32.A01.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC44257Kte) it2.next()).C5o(false);
                    }
                    return;
                }
                return;
            case 2:
                if (z) {
                    KA5 ka5 = (KA5) this.A00;
                    if (ka5.A01) {
                        ka5.cancel();
                        return;
                    }
                }
                KA5 ka52 = (KA5) this.A00;
                if (ka52.A01 && !z) {
                    int i3 = ka52.A00 + 1;
                    ka52.A00 = i3;
                    InterfaceC44551KyX[] interfaceC44551KyXArr = ka52.A03;
                    if (i3 != 2) {
                        interfaceC44551KyX = interfaceC44551KyXArr[i3];
                        break;
                    } else {
                        ka52.A01 = false;
                        ka52.A00 = 0;
                        Iterator it3 = ka52.A02.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC44257Kte) it3.next()).C5o(false);
                        }
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 3:
                ((C2JG) this.A00).A05(C43832Km4.A00);
                return;
            default:
                ((C24312Bdl) this.A00).A02.A00.A00(C6CW.A05);
                return;
        }
        interfaceC44551KyX.start();
    }
}
