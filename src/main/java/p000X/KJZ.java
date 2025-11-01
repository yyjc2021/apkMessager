package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KJZ implements InterfaceC44368KvW {
    public int A00;
    public InterfaceC44589Kz9 A01;
    public String A02;

    @Override // p000X.InterfaceC44368KvW
    public boolean DL1(int i, Object obj) {
        if (!AbstractC41105JcE.A01(obj, this.A00, i)) {
            return false;
        }
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            L02 l02A14 = AbstractC36435HSq.A14(it);
            if (this.A02.equals(l02A14.getId())) {
                InterfaceC44589Kz9 interfaceC44589Kz9 = this.A01;
                interfaceC44589Kz9.CxI(l02A14);
                interfaceC44589Kz9.D2X(i);
                return true;
            }
        }
        return false;
    }
}
