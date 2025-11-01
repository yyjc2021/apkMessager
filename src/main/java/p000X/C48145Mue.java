package p000X;

import android.content.Context;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;

/* renamed from: X.Mue, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48145Mue {
    public Context A00;
    public C0M4 A01;
    public DynamicDescriptorParams A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(LlZ llZ, InterfaceC50511OWd interfaceC50511OWd, C48145Mue c48145Mue) {
        String str;
        String strA0w = llZ.A0w();
        if (strA0w != null) {
            switch (strA0w.hashCode()) {
                case -604548089:
                    str = "IN_PROGRESS";
                    if (strA0w.equals(str)) {
                        interfaceC50511OWd.CPz(llZ);
                        break;
                    }
                    interfaceC50511OWd.CPy(null, C0RG.A0C);
                    break;
                case 389487519:
                    str = "REQUIRED";
                    if (strA0w.equals(str)) {
                    }
                    interfaceC50511OWd.CPy(null, C0RG.A0C);
                    break;
                case 758319692:
                    if (strA0w.equals("RETRIES_EXCEEDED")) {
                        interfaceC50511OWd.CPy(llZ, C0RG.A01);
                        c48145Mue.A03 = true;
                        break;
                    }
                default:
                    interfaceC50511OWd.CPy(null, C0RG.A0C);
                    break;
            }
        }
    }
}
