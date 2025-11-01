package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Ndq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48946Ndq implements InterfaceC50438OSr {
    public final /* synthetic */ HYD A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ Function0 A04;

    public C48946Ndq(HYD hyd, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, Function0 function0) {
        this.A03 = interfaceC44543KyP;
        this.A00 = hyd;
        this.A04 = function0;
        this.A02 = interfaceC44543KyP2;
        this.A01 = interfaceC44543KyP3;
    }

    @Override // p000X.InterfaceC50438OSr
    public final boolean Bt2(Integer num) {
        InterfaceC44543KyP interfaceC44543KyP;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        try {
            if (iA0E == 0) {
                InterfaceC44543KyP interfaceC44543KyP2 = this.A03;
                if (interfaceC44543KyP2 != null) {
                    AbstractC36766Hcw.A01(this.A00.A02, (C118825ig) this.A04.invoke(), C44871L9k.A01, interfaceC44543KyP2);
                    return true;
                }
                return false;
            }
            if (iA0E != 2) {
                if (iA0E == 1 && (interfaceC44543KyP = this.A01) != null) {
                    AbstractC36766Hcw.A01(this.A00.A02, (C118825ig) this.A04.invoke(), C44871L9k.A01, interfaceC44543KyP);
                    return true;
                }
                return false;
            }
            InterfaceC44543KyP interfaceC44543KyP3 = this.A02;
            if (interfaceC44543KyP3 != null) {
                AbstractC36766Hcw.A01(this.A00.A02, (C118825ig) this.A04.invoke(), C44871L9k.A01, interfaceC44543KyP3);
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }
}
