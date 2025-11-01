package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G38 {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public static final G38 A00(C45U c45u) {
        G38 g38 = new G38();
        g38.A00 = ECF.A0A(null);
        g38.A02 = ECF.A0W(null, 49277);
        g38.A01 = ECF.A0W(null, 82571);
        g38.A03 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g38;
    }
}
