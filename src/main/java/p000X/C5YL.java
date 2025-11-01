package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.5YL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5YL {
    public static C5YL A01;
    public InterfaceC056402f A00;

    public static synchronized C5YL A00(Context context) {
        C5YL c5yl;
        c5yl = A01;
        if (c5yl == null) {
            c5yl = new C5YL();
            C24750yX.A0G(context, 1);
            C056102c c056102c = new C056102c(context);
            c056102c.A03 = true;
            c5yl.A00 = c056102c.A00().A00("overtheair_prefs");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01 = c5yl;
        }
        return c5yl;
    }

    public InterfaceC056402f A01() {
        return this.A00;
    }
}
