package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.RAu */
/* loaded from: classes10.dex */
public final class C54559RAu implements InterfaceC55875RrU {
    public File A00 = null;

    public C54559RAu() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55875RrU
    public File ALx(String str, String str2) {
        C24750yX.A0G(str, 0);
        return File.createTempFile(str, str2, this.A00);
    }

    @Override // p000X.InterfaceC55875RrU
    public File ALy(String str, String str2, String str3) {
        AbstractC93764aE.A13(str, str2, str3);
        File fileA0F = AnonymousClass001.A0F(this.A00, AbstractC10760Rg.A0k(str, str3, str2));
        if (fileA0F.createNewFile() || fileA0F.exists()) {
            return fileA0F;
        }
        return null;
    }

    @Override // p000X.InterfaceC55875RrU
    public File ApE() {
        return this.A00;
    }
}
