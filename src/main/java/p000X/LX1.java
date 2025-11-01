package p000X;

import android.os.Bundle;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class LX1 extends C4N4 {
    public static final String __redex_internal_original_name = "OfflineMutationsRetryJobLogic";
    public final C0M4 A00;
    public final C0M4 A01;

    public LX1() {
        super(FbInjector.A00());
        this.A01 = AbstractC44811L6q.A0D();
        this.A00 = C271818c.A00(16593);
    }

    @Override // p000X.C4N4
    public boolean A03(int i) {
        return true;
    }

    @Override // p000X.C4N4
    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        C18N.A14(this.A01).execute(new ODN(C1BN.A01(), interfaceC50450OTf, this));
        return true;
    }
}
