package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableMultimap;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes5.dex */
public final class ALP implements InterfaceC22221Ahy {
    public final ThreadKey A00;
    public final InterfaceC22221Ahy A01;
    public final InterfaceC90084Ig A02;
    public final String A03;

    @NeverInline
    public ALP(ThreadKey threadKey, InterfaceC22221Ahy interfaceC22221Ahy, InterfaceC90084Ig interfaceC90084Ig, String str) {
        C18Q.A0W(interfaceC90084Ig, threadKey, str);
        this.A02 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A03 = str;
        this.A01 = interfaceC22221Ahy;
    }

    private final void A00() {
        AbstractC272018e.A05(68575);
        InterfaceC90084Ig interfaceC90084Ig = this.A02;
        ThreadKey threadKey = this.A00;
        String str = this.A03;
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            C157627aL.A00(c0x0BjJ, threadKey, str);
        }
    }

    @Override // p000X.InterfaceC22221Ahy
    public void BoL(InterfaceC21908AcS interfaceC21908AcS, List list) {
        C24750yX.A0G(interfaceC21908AcS, 1);
        if (AbstractC169587wD.A00(interfaceC21908AcS)) {
            this.A01.BoL(interfaceC21908AcS, list);
        } else {
            A00();
        }
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CNy(C41681s6 c41681s6, InterfaceC21908AcS interfaceC21908AcS, String str, boolean z) {
        C24750yX.A0G(interfaceC21908AcS, 1);
        if (AbstractC169587wD.A00(interfaceC21908AcS)) {
            this.A01.CNy(c41681s6, interfaceC21908AcS, str, z);
        } else {
            A00();
        }
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CNz(InterfaceC21908AcS interfaceC21908AcS, String str, List list, int i) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        if (AbstractC169587wD.A00(interfaceC21908AcS)) {
            this.A01.CNz(interfaceC21908AcS, str, list, i);
        } else {
            A00();
        }
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CO3(C41681s6 c41681s6, ImmutableMultimap immutableMultimap, String str) {
        C18P.A1I(str, immutableMultimap);
        this.A01.CO3(c41681s6, immutableMultimap, str);
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CO5(String str, List list, int i) {
        AbstractC93754aD.A1K(list, str);
        this.A01.CO5(str, list, i);
    }
}
