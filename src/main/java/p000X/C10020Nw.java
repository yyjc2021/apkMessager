package p000X;

import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.0Nw */
/* loaded from: classes.dex */
public final class C10020Nw {
    public int A00;
    public InterfaceC24690yR A01;
    public String A02;

    public void A00(Integer num, String str, int i) {
        if (this.A00 == 0 || str == null || str.startsWith(this.A02)) {
            return;
        }
        Iterator it = C09K.A04.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next())) {
                return;
            }
        }
        Iterator it2 = C09K.A03.iterator();
        while (it2.hasNext()) {
            if (str.startsWith(AnonymousClass001.A0h(it2))) {
                return;
            }
        }
        InterfaceC24690yR interfaceC24690yR = this.A01;
        Arrays.copyOf(AnonymousClass001.A1a(str, i), 2);
        interfaceC24690yR.Cqx(num.intValue() != 0 ? "QUERY" : "ACQUIRE_CONTENT_PROVIDER_CLIENT", str, i, AbstractC10760Rg.A0Z("xapp comm to ", str));
    }
}
