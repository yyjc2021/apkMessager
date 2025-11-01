package p000X;

import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class O5K implements OVZ {
    public InterfaceC50488OVa A00;

    @Override // p000X.OVZ
    public Object Ato(String algorithm) {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
        C48616NCk c48616NCk = C48616NCk.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < 2; i++) {
            Provider provider = Security.getProvider(strArr[i]);
            if (provider != null) {
                arrayListA0t.add(provider);
            }
        }
        Iterator it = arrayListA0t.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return this.A00.Atp(algorithm, (Provider) it.next());
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        return this.A00.Atp(algorithm, null);
    }
}
