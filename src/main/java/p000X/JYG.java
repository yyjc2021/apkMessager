package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JYG {
    public int A00;
    public int A01;
    public C273418w A02;
    public C273418w A03;
    public AbstractC200819fu A04;
    public AbstractC190198xY A05;
    public Set A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(JYG jyg) {
        boolean z;
        if (AbstractC165637oT.A0a(jyg.A03).A02 == 3 && ((C8Q7) C273418w.A0D(jyg.A02)).A00) {
            z = true;
            if (((C8Q7) C273418w.A0D(jyg.A02)).A01) {
            }
        } else {
            z = false;
        }
        if (jyg.A07 != z) {
            jyg.A07 = z;
            Iterator it = jyg.A06.iterator();
            while (it.hasNext()) {
                ((InterfaceC44304KuP) it.next()).CKz();
            }
        }
    }

    public void A01(InterfaceC44304KuP interfaceC44304KuP) {
        C24750yX.A0G(interfaceC44304KuP, 0);
        Set set = this.A06;
        set.add(interfaceC44304KuP);
        if (set.size() == 1) {
            ((InterfaceC22287Aj7) C273418w.A0D(this.A03)).A6N(this.A05);
            ((C8Q7) C273418w.A0D(this.A02)).A01(this.A04);
            A00(this);
        }
    }

    public void A02(InterfaceC44304KuP interfaceC44304KuP) {
        C24750yX.A0G(interfaceC44304KuP, 0);
        Set set = this.A06;
        set.remove(interfaceC44304KuP);
        if (set.isEmpty()) {
            ((InterfaceC22287Aj7) C273418w.A0D(this.A03)).Cow(this.A05);
            ((C8Q7) C273418w.A0D(this.A02)).A02(this.A04);
            A00(this);
        }
    }
}
