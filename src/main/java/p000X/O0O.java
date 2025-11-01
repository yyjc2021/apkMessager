package p000X;

import java.io.File;

/* loaded from: classes9.dex */
public abstract class O0O implements InterfaceC89724Gl, InterfaceC883849v {
    public C2O5 A00;
    public C32411Zu A01;

    public static final String A00(O0O o0o, File file, String str) {
        C24750yX.A0G(str, 0);
        if (file == null || AbstractC44810L6p.A01(file.getName()) == 0) {
            return null;
        }
        if (!C24750yX.areEqual(file.getName(), AbstractC10760Rg.A0N(str, 'v'))) {
            return A00(o0o, file.getParentFile(), str);
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            return C1SX.A00(parentFile);
        }
        return null;
    }

    @Override // p000X.InterfaceC89724Gl
    public int CgI() {
        return -100;
    }

    @Override // p000X.InterfaceC89724Gl
    public /* bridge */ /* synthetic */ String Cgc(C1S5 c1s5, C4KT c4kt) {
        C1S8 c1s8 = (C1S8) c4kt;
        C24750yX.A0G(c1s8, 1);
        return AbstractC10760Rg.A0N(c1s8.A00, 'v');
    }
}
