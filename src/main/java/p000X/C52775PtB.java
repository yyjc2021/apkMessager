package p000X;

import java.util.List;

/* renamed from: X.PtB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52775PtB {
    public QZi A00;
    public String A01;
    public List A02;
    public InterfaceC56102Rvs[] A03;

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        boolean z;
        int i = 0;
        while (true) {
            InterfaceC56102Rvs[] interfaceC56102RvsArr = this.A03;
            if (i >= interfaceC56102RvsArr.length) {
                return;
            }
            c53979QkH.A03();
            C53979QkH.A02(c53979QkH);
            InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 3);
            C132756Mc c132756Mc = (C132756Mc) this.A02.get(i);
            String str = c132756Mc.A0b;
            if (!"application/cea-608".equals(str)) {
                z = "application/cea-708".equals(str);
            }
            AbstractC116205dI.A07(z, AbstractC10760Rg.A0Z("Invalid closed caption MIME type provided: ", str));
            String str2 = c132756Mc.A0Y;
            if (str2 == null) {
                C53979QkH.A02(c53979QkH);
                str2 = c53979QkH.A01;
            }
            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
            c133136NoA0M.A0W = str2;
            c133136NoA0M.A01(this.A01);
            c133136NoA0M.A02(str);
            c133136NoA0M.A0K = c132756Mc.A0M;
            c133136NoA0M.A0Y = c132756Mc.A0a;
            c133136NoA0M.A02 = c132756Mc.A03;
            c133136NoA0M.A0a = c132756Mc.A0c;
            InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
            interfaceC56102RvsArr[i] = interfaceC56102RvsDFQ;
            i++;
        }
    }
}
