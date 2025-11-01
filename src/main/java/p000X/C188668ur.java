package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.8ur */
/* loaded from: classes5.dex */
public final class C188668ur {
    public final InterfaceC22181AhA A00;
    public final E94 A01;
    public final Map A02 = C18N.A10();
    public final /* synthetic */ C188108ti A03;

    @NeverInline
    public C188668ur(final C188108ti c188108ti, InterfaceC22181AhA interfaceC22181AhA) {
        this.A03 = c188108ti;
        this.A00 = interfaceC22181AhA;
        this.A01 = new E94() { // from class: X.8us
            @Override // p000X.E94
            public final boolean CUf(View view, String str, int i) {
                InterfaceC22181AhA interfaceC22181AhA2;
                C188668ur c188668ur = this.A00;
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) c188668ur.A02.get(str);
                if (interfaceC21908AcS == null || (interfaceC22181AhA2 = c188668ur.A00) == null) {
                    return false;
                }
                C188108ti c188108ti2 = c188108ti;
                C53F c53f = C188108ti.A0a;
                ((C189188vj) C273418w.A0D(c188108ti2.A0C)).A02.A05(str, Integer.valueOf(i));
                interfaceC22181AhA2.Bud(AbstractC93734aB.A0B(view), view, interfaceC21908AcS);
                return true;
            }
        };
    }
}
