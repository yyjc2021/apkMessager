package p000X;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* renamed from: X.O0j, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49831O0j implements InterfaceC55875RrU {
    public final C28841Gl A00;

    public C49831O0j(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = AbstractC28831Gk.A00(context);
    }

    @Override // p000X.InterfaceC55875RrU
    public File ALx(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 == null) {
            str2 = ".tmp";
        }
        return ALy(str, str2, C18P.A0i());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    @Override // p000X.InterfaceC55875RrU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File ALy(String str, String str2, String str3) throws IOException {
        StringBuilder sbA0n;
        AbstractC93764aE.A13(str, str2, str3);
        File fileApE = ApE();
        String strA0m = AbstractC10760Rg.A0m(str, str3, str2, '_');
        C24750yX.A0G(strA0m, 1);
        File fileA0G = AnonymousClass001.A0G(strA0m);
        String path = fileA0G.getPath();
        C24750yX.A0C(path);
        if (C16K.A06(path) <= 0) {
            String strA03 = C24750yX.A03(fileApE);
            int length = strA03.length();
            if (length != 0) {
                char c = File.separatorChar;
                if (length <= 0 || strA03.charAt(length - 1) != c) {
                    sbA0n = AnonymousClass001.A0n(strA03);
                    sbA0n.append(c);
                } else {
                    sbA0n = AnonymousClass001.A0n(strA03);
                }
                fileA0G = AnonymousClass001.A0G(AnonymousClass001.A0b(fileA0G, sbA0n));
            }
        }
        if (!fileA0G.exists()) {
            fileA0G.createNewFile();
        }
        return fileA0G;
    }

    @Override // p000X.InterfaceC55875RrU
    public File ApE() {
        File fileAZT = this.A00.AZT(null, 508194587);
        if (!fileAZT.exists()) {
            fileAZT.mkdirs();
        }
        return fileAZT;
    }
}
