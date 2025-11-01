package p000X;

import java.io.IOException;

/* renamed from: X.4nO */
/* loaded from: classes4.dex */
public final class C100854nO {
    public final C0NH A00;
    public final C37991kY A01;

    public C100854nO() {
        C37991kY c37991kY = (C37991kY) AbstractC272018e.A05(98420);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A01 = c37991kY;
        this.A00 = c0nh;
    }

    public final C6GM A00(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (C6GM) this.A01.A0S(str, C6GM.class);
        } catch (C79333mP e) {
            throw new IllegalArgumentException(e);
        } catch (C79393mV e2) {
            throw new IllegalArgumentException(e2);
        } catch (IOException unused) {
            this.A00.DBI("XMA", "IO Exception when reading XMA from JSON string.");
            return null;
        }
    }

    public final String A01(InterfaceC22304AjR interfaceC22304AjR) {
        if (interfaceC22304AjR == null) {
            return null;
        }
        try {
            return this.A01.A0T(C6GM.A01(interfaceC22304AjR));
        } catch (AbstractC79203mA e) {
            throw new IllegalArgumentException(e);
        }
    }
}
