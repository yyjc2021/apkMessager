package p000X;

import java.util.Set;

/* renamed from: X.Ikc */
/* loaded from: classes8.dex */
public final class C39258Ikc extends KHZ {
    public final Set A00;
    public final /* synthetic */ AbstractC37306Hn0 A01;

    public C39258Ikc(AbstractC37306Hn0 abstractC37306Hn0, Set set) {
        this.A01 = abstractC37306Hn0;
        this.A00 = set;
    }

    @Override // p000X.InterfaceC44539KyL
    public boolean CRS(JYP jyp) {
        C24750yX.A0G(jyp, 0);
        Set<InterfaceC44550KyW> set = this.A00;
        if (set.isEmpty()) {
            return false;
        }
        float f = jyp.A02 - jyp.A05;
        AbstractC37306Hn0 abstractC37306Hn0 = this.A01;
        float fMin = f / Math.min(abstractC37306Hn0.getHeight(), abstractC37306Hn0.getWidth());
        for (InterfaceC44550KyW interfaceC44550KyW : set) {
            if (set.contains(interfaceC44550KyW)) {
                interfaceC44550KyW.CRR(fMin, jyp.A03, jyp.A04);
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44539KyL
    public boolean CRU(JYP jyp) {
        AbstractC37306Hn0 abstractC37306Hn0 = this.A01;
        Integer num = abstractC37306Hn0.A07;
        if (num == C0RG.A0N) {
            abstractC37306Hn0.A06 = num;
        } else if (num != C0RG.A00 && num != C0RG.A0C) {
            return false;
        }
        Set<InterfaceC44550KyW> set = this.A00;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44550KyW interfaceC44550KyW : set) {
            if (set.contains(interfaceC44550KyW)) {
                interfaceC44550KyW.CRT();
            }
        }
        abstractC37306Hn0.A07 = C0RG.A01;
        return true;
    }
}
