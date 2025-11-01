package p000X;

import java.io.IOException;

/* renamed from: X.N1j */
/* loaded from: classes9.dex */
public final class C48381N1j {
    public final C0NH A00;
    public final C47P A01;

    public C48381N1j() {
        C47P c47pA0r = AbstractC44812L6r.A0r();
        C0NH c0nhA0D = C18O.A0D();
        this.A01 = c47pA0r;
        this.A00 = c0nhA0D;
    }

    public C45908LmE A00(String str) {
        int i;
        C02M.A05("deserializeTheme", -1229202076);
        try {
            if (str == null) {
                i = -570204655;
            } else {
                try {
                    C45908LmE c45908LmE = (C45908LmE) this.A01.A0S(str, C45908LmE.class);
                    C02M.A00(-174254983);
                    return c45908LmE;
                } catch (IOException unused) {
                    this.A00.DBI("DbThemeSerialization", "IO Exception when reading Theme from JSON string.");
                    i = 1658373592;
                }
            }
            C02M.A00(i);
            return null;
        } catch (Throwable th) {
            C02M.A00(-492370185);
            throw th;
        }
    }

    public String A01(C45908LmE c45908LmE) {
        C02M.A05("serializeTheme", 169519913);
        try {
            if (c45908LmE == null) {
                C02M.A00(1766410902);
                return null;
            }
            try {
                String strA0T = this.A01.A0T(c45908LmE);
                C02M.A00(837795588);
                return strA0T;
            } catch (AbstractC79203mA e) {
                throw new IllegalArgumentException(e);
            }
        } catch (Throwable th) {
            C02M.A00(-481367501);
            throw th;
        }
    }
}
