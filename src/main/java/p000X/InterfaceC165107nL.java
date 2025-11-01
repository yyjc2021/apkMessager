package p000X;

import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* renamed from: X.7nL */
/* loaded from: classes4.dex */
public interface InterfaceC165107nL {
    public static final RequestPermissionsConfig A00;

    static {
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 2;
        c6f3.A01 = AbstractC93734aB.A10();
        A00 = new RequestPermissionsConfig(c6f3);
    }

    void AHd(InterfaceC44533KyF interfaceC44533KyF, String str);

    void AHe(RequestPermissionsConfig requestPermissionsConfig, InterfaceC44533KyF interfaceC44533KyF, String[] strArr);

    void AHf(InterfaceC44533KyF interfaceC44533KyF, String[] strArr);

    boolean BRh(String str);

    boolean BRi(String[] strArr);
}
