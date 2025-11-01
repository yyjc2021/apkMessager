package p000X;

import java.io.File;

@Deprecated
/* renamed from: X.O0h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49829O0h implements InterfaceC55875RrU {
    public final L9S A00 = (L9S) C272118f.A01(131280);

    @Override // p000X.InterfaceC55875RrU
    public File ALx(String str, String str2) {
        return this.A00.A08(C0RG.A0C, str, str2);
    }

    @Override // p000X.InterfaceC55875RrU
    public File ALy(String str, String str2, String str3) {
        return this.A00.A09(C0RG.A0C, str, str2, str3);
    }

    @Override // p000X.InterfaceC55875RrU
    public File ApE() {
        File file = L9S.A03(L9S.A0C, this.A00, C0RG.A0C).A01;
        file.mkdirs();
        return file;
    }
}
