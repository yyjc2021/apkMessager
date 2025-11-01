package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class MXO {
    public Context A00;
    public AbstractC48405N3e A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:39:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC48405N3e A00(String str) {
        AbstractC48405N3e abstractC48405N3e;
        AbstractC48405N3e abstractC48405N3e2 = this.A01;
        if (abstractC48405N3e2 != null) {
            String str2 = this.A02;
            if (str != null ? str.equals(str2) : str2 == null) {
                return abstractC48405N3e2;
            }
        }
        this.A02 = str;
        Context context = this.A00;
        MR7 mr7 = (MR7) C28231Dh.A01(context, 131999);
        AbstractC44812L6r.A1F(context);
        String str3 = this.A02;
        AbstractC48405N3e abstractC48405N3e3 = mr7.A00;
        if (abstractC48405N3e3 != null) {
            String str4 = mr7.A01;
            abstractC48405N3e = abstractC48405N3e3;
            if (str3 != null) {
                abstractC48405N3e = abstractC48405N3e3;
                if (!str3.equals(str4)) {
                }
            } else if (str4 != null) {
                mr7.A01 = str3;
                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                C46346Lxc c46346Lxc = new C46346Lxc();
                c46346Lxc.A01 = str3;
                c46346Lxc.A00 = interfaceC12540aGA0K;
                N6V.A01(str3);
                mr7.A00 = c46346Lxc;
                abstractC48405N3e = c46346Lxc;
            }
        }
        C46345Lxb c46345Lxb = new C46345Lxb();
        c46345Lxb.A00 = abstractC48405N3e;
        this.A01 = c46345Lxb;
        return c46345Lxb;
    }
}
