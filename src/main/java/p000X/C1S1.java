package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.1S1 */
/* loaded from: classes2.dex */
public final class C1S1 {
    public final C273418w A00 = C273518x.A00(131136);

    public final File A00() {
        return ((C46H) this.A00.A00.get()).AZS(162190293);
    }

    public final String A01() {
        try {
            return A00().getCanonicalPath();
        } catch (IOException e) {
            C18960nH.A0H("BankAndEchoStoreUtil", "failed to get bank and echo storage url", e);
            return null;
        }
    }
}
