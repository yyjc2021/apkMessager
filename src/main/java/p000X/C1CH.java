package p000X;

import com.facebook.inject.FbInjector;
import java.util.Random;

/* renamed from: X.1CH */
/* loaded from: classes2.dex */
public final class C1CH implements C4CX {
    public final C273418w A01 = C273518x.A00(16653);
    public final C273418w A00 = C273518x.A00(16654);
    public final Random A02 = new Random();

    @Override // p000X.C4CX
    public boolean BcO() {
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (C33981d9.A00()) {
            return true;
        }
        C33981d9 c33981d9 = (C33981d9) c0m4.get();
        Boolean boolA0b = c33981d9.A03;
        if (boolA0b == null) {
            c33981d9.A0C.get();
            C1BN.A0D(FbInjector.A00());
            boolA0b = C18P.A0b(C1CO.A08(), 36313875473899400L);
            c33981d9.A03 = boolA0b;
        }
        return boolA0b.booleanValue() && ((C33981d9) c0m4.get()).A05();
    }

    @Override // p000X.C4CX
    public void DFT(Object obj, String str) {
        ((C33971d8) this.A01.A00.get()).A08(obj, str);
    }
}
