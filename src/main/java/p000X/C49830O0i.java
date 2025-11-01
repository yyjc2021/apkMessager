package p000X;

import java.io.File;

/* renamed from: X.O0i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49830O0i implements InterfaceC55875RrU {
    public final C273418w A00 = C273518x.A00(131280);

    @Override // p000X.InterfaceC55875RrU
    public File ALx(String str, String str2) {
        C24750yX.A0G(str, 0);
        return ((L9S) C273418w.A0D(this.A00)).A08(C0RG.A0C, str, str2);
    }

    @Override // p000X.InterfaceC55875RrU
    public File ALy(String str, String str2, String str3) {
        AbstractC93764aE.A13(str, str2, str3);
        return ((L9S) C273418w.A0D(this.A00)).A09(C0RG.A0C, str, str2, str3);
    }

    @Override // p000X.InterfaceC55875RrU
    public File ApE() {
        File file = L9S.A03(L9S.A0C, (L9S) C273418w.A0D(this.A00), C0RG.A0C).A01;
        file.mkdirs();
        return file;
    }
}
