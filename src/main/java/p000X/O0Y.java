package p000X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes9.dex */
public final class O0Y implements InterfaceC162827jS {
    public final MT4 A00;
    public final /* synthetic */ C60172oC A01;

    public O0Y(MT4 mt4, C60172oC c60172oC) {
        this.A01 = c60172oC;
        this.A00 = mt4;
    }

    @Override // p000X.InterfaceC162827jS
    public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
        C24750yX.A0G(inputStream, 0);
        MT4 mt4 = this.A00;
        C08240Eg c08240Eg = mt4.A02;
        AnonymousClass106 anonymousClass106 = mt4.A01;
        String str = anonymousClass106.A03;
        synchronized (c08240Eg) {
            C24750yX.A0G(str, 0);
            C02A c02a = c08240Eg.A01;
            if (!c02a.A04(c08240Eg.A00)) {
                throw AnonymousClass001.A0H(C18M.A00(865));
            }
            if (AbstractC066707j.A00(str) < 0) {
                C18960nH.A0P(C18M.A00(885), C18M.A00(691), str);
                throw AnonymousClass001.A0H(C18M.A00(1426));
            }
            String strA01 = c02a.A01(str);
            if (strA01 == null) {
                throw AnonymousClass001.A0O();
            }
            C08220Ee c08220EeA00 = AnonymousClass027.A00(c08240Eg.A02, str);
            if (!c08220EeA00.exists()) {
                File parentFile = c08220EeA00.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                File fileA0F = AnonymousClass001.A0F(c08220EeA00.getParentFile(), AbstractC10760Rg.A0Z(c08220EeA00.getName(), ".tmp"));
                try {
                    FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
                    try {
                        C49838O0q.A01(fileOutputStreamA0b, inputStream, strA01);
                        if (!fileA0F.setReadOnly()) {
                            throw new C0Ej("Unable to set module file as read-only");
                        }
                        boolean zRenameTo = fileA0F.renameTo(c08220EeA00);
                        if (zRenameTo) {
                            C49838O0q.A00(c08220EeA00);
                        } else if (!c08220EeA00.exists()) {
                            throw AnonymousClass001.A0H(C18N.A0x(Locale.US, "App module was unable to be moved after hash validation. Previous location: %s new location: %s output file", Arrays.copyOf(new Object[]{fileA0F.getCanonicalFile(), c08220EeA00.getCanonicalFile()}, 2)));
                        }
                        fileOutputStreamA0b.close();
                        if (!zRenameTo) {
                            AbstractC44812L6r.A1T(fileA0F);
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        throw th;
                    }
                    AbstractC44812L6r.A1T(fileA0F);
                    throw th;
                }
            }
        }
        mt4.A00.A02(anonymousClass106, null, 1);
        return null;
    }
}
