package p000X;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KDS implements InterfaceC44301KuM {
    public final /* synthetic */ C42041JuR A00;

    public KDS(C42041JuR c42041JuR) {
        this.A00 = c42041JuR;
    }

    @Override // p000X.InterfaceC44301KuM
    public void CD5(Integer num) {
        if (num == C0RG.A0C) {
            Iterator it = this.A00.A0n.A06.iterator();
            while (it.hasNext()) {
                AbstractC36435HSq.A0w(it).A03(true);
            }
        }
    }
}
