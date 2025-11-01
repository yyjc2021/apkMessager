package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class Op1 {
    public final C7BZ A00;
    public final C52819Pty A01;
    public final InterfaceC55946Rsz A02;
    public final C184668mM A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final List A07;

    public Op1(C7BZ c7bz, C52819Pty c52819Pty, InterfaceC55946Rsz interfaceC55946Rsz, C184668mM c184668mM, String str, String str2, String str3, List list) {
        C24750yX.A0G(c7bz, 6);
        this.A07 = list;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A01 = c52819Pty;
        this.A00 = c7bz;
        this.A02 = interfaceC55946Rsz;
        this.A03 = c184668mM;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = this.A04;
        sbA0k.append(AbstractC10760Rg.A0F(str.hashCode(), "itemHash: ", ", sessionId: ", this.A06));
        sbA0k.append('\n');
        List list = this.A07;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(it.next().toString());
        }
        sbA0k.append(C18O.A0j("\n", arrayListA1S, null));
        sbA0k.append('\n');
        AbstractC93764aE.A17("itemId: ", str, sbA0k);
        sbA0k.append('\n');
        return C24750yX.A03(sbA0k);
    }
}
