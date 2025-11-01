package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.math.BigInteger;

/* renamed from: X.7rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167077rg implements InterfaceC22061Aex {
    public final C273418w A00;
    public final InterfaceC17960lN A01;
    public final InterfaceC22133AgJ A02;
    public final Integer A03;
    public final BigInteger A04;

    public C167077rg(InterfaceC17960lN interfaceC17960lN, InterfaceC22133AgJ interfaceC22133AgJ, Integer num, BigInteger bigInteger) {
        C24750yX.A0G(num, 1);
        C24750yX.A0G(interfaceC17960lN, 3);
        this.A03 = num;
        this.A04 = bigInteger;
        this.A01 = interfaceC17960lN;
        this.A02 = interfaceC22133AgJ;
        this.A00 = C273318u.A00(68581);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r0 == false) goto L14;
     */
    @Override // p000X.InterfaceC22061Aex
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer B6r(ThreadKey threadKey, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        boolean zA00;
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(threadKey, 1);
        Integer num = this.A03;
        Integer num2 = C0RG.A00;
        if (this.A02.BWl(interfaceC164647mX) && !C6E4.A02(interfaceC164647mX)) {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(this.A01.now());
            C24750yX.A0C(bigIntegerValueOf);
            if (bigIntegerValueOf.compareTo(this.A04) >= 0) {
                return num;
            }
        }
        if (AbstractC169577wC.A00(interfaceC164647mX)) {
            if (!threadKey.A1R()) {
                if (threadKey.A15()) {
                    this.A00.A00.get();
                    zA00 = C1731686p.A00();
                }
                return num2;
            }
            C273418w.A0G(this.A00);
            C1BN.A0A();
            zA00 = C18N.A1X(C1CO.A03(), 72341384002018169L);
        }
        return C0RG.A01;
    }
}
