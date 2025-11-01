package p000X;

import java.util.Set;

/* loaded from: classes8.dex */
public final class KFV implements InterfaceC44531KyD {
    public final /* synthetic */ AbstractC37306Hn0 A00;

    public KFV(AbstractC37306Hn0 abstractC37306Hn0) {
        this.A00 = abstractC37306Hn0;
    }

    @Override // p000X.InterfaceC44531KyD
    public boolean CR2(JYQ jyq) {
        Set<InterfaceC44511Kxt> set = this.A00.A0A;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44511Kxt interfaceC44511Kxt : set) {
            if (set.contains(interfaceC44511Kxt)) {
                interfaceC44511Kxt.CR3(C18N.A17(Float.valueOf(jyq.A00), Float.valueOf(jyq.A01)), jyq.A00());
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44531KyD
    public boolean CR5() {
        Set<InterfaceC44511Kxt> set = this.A00.A0A;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44511Kxt interfaceC44511Kxt : set) {
            if (set.contains(interfaceC44511Kxt)) {
                interfaceC44511Kxt.CR4();
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44531KyD
    public void CR8() {
        Set<InterfaceC44511Kxt> set = this.A00.A0A;
        if (set.isEmpty()) {
            return;
        }
        for (InterfaceC44511Kxt interfaceC44511Kxt : set) {
            if (set.contains(interfaceC44511Kxt)) {
                interfaceC44511Kxt.CR6();
            }
        }
    }
}
