package p000X;

import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes5.dex */
public final class A9U implements InterfaceC21928Acm {
    public final /* synthetic */ AAU A00;

    public A9U(AAU aau) {
        this.A00 = aau;
    }

    @Override // p000X.InterfaceC21928Acm
    public void CM9(C21139A9v c21139A9v) {
        AAU aau = this.A00;
        C200469eU c200469eU = (C200469eU) aau.A0J.get();
        QXQ qxq = (QXQ) c21139A9v.get();
        int iA05 = aau.A05();
        int iA04 = aau.A04();
        EnumC174368Cd enumC174368Cd = aau.A09;
        int i = aau.A04;
        int i2 = aau.A02;
        ExecutorService executorService = c200469eU.A04;
        byte[] bArr = qxq.A0A;
        int i3 = qxq.A03;
        List list = c200469eU.A03;
        if (!list.isEmpty() && bArr != null) {
            C08060Dl c08060Dl = new C08060Dl(list);
            list.clear();
            executorService.execute(new RunnableC21658AVe(enumC174368Cd, c08060Dl, c200469eU, bArr, i3, iA05, iA04, i, i2));
        }
        InterfaceC22263Aij interfaceC22263Aij = aau.A08;
        if (interfaceC22263Aij != null) {
            interfaceC22263Aij.Coj(aau.A0S);
        }
    }
}
