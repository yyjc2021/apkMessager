package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public final class HX9 {
    public final C186268pi A00;
    public final Map A01;
    public final Map A02;
    public final Set A03;

    public HX9(C186268pi c186268pi) {
        C24750yX.A0G(c186268pi, 1);
        this.A00 = c186268pi;
        this.A02 = new WeakHashMap();
        this.A03 = AbstractC165607oQ.A1B();
        this.A01 = new WeakHashMap();
    }

    @NeverInline
    public final synchronized void A00(C36509HWk c36509HWk, InterfaceC44384Kvn interfaceC44384Kvn) {
        this.A02.put(interfaceC44384Kvn, c36509HWk);
    }

    public final synchronized void A01(InterfaceC44384Kvn interfaceC44384Kvn) {
        this.A02.remove(interfaceC44384Kvn);
    }
}
