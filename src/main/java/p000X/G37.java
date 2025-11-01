package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G37 {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public static final G37 A00(C45U c45u) {
        G37 g37 = new G37();
        g37.A00 = ECF.A0A(null);
        g37.A02 = ECF.A0W(null, 49277);
        g37.A01 = ECG.A0E();
        g37.A03 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g37;
    }
}
