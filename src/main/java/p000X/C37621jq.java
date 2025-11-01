package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37621jq {
    public File A00;
    public Map A01;
    public ScheduledExecutorService A02;

    @NeverInline
    public static final C38161kz A00(C37621jq c37621jq, String str, String str2, String str3) {
        File file = new File(c37621jq.A00, str);
        file.mkdirs();
        String strA0P = AbstractC10760Rg.A0P(str3, '.', str2.hashCode());
        C24750yX.A0G(strA0P, 2);
        return new C38161kz(file, strA0P);
    }

    public InterfaceC76623fe A01(String str, String str2, String str3) throws IOException {
        InterfaceC76623fe interfaceC76623fe;
        C24750yX.A0G(str2, 1);
        C38161kz c38161kzA00 = A00(this, str, str2, str3);
        String strA00 = C1SX.A00(c38161kzA00);
        Map map = this.A01;
        Reference reference = (Reference) map.get(strA00);
        if (reference != null && (interfaceC76623fe = (InterfaceC76623fe) reference.get()) != null) {
            return interfaceC76623fe;
        }
        C38191l2 c38191l2 = new C38191l2(new C38181l1(c38161kzA00), this.A02);
        map.put(strA00, new WeakReference(c38191l2));
        return c38191l2;
    }
}
