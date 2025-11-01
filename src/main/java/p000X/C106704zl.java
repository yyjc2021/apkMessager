package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.4zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C106704zl {
    public static C106724zn A08;
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A02 = new C271818c(66303);
    public final C0M4 A04 = new C271918d(16821);
    public final C0M4 A03 = new C271818c(65725);

    public C106704zl() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A01 = new C27801Bb(contextA00, 131196);
        this.A05 = new C271818c(32795);
        this.A06 = new C271818c(16429);
        this.A07 = new C271818c(16494);
    }

    public static C7Pe A00(C106704zl c106704zl) {
        if (!C18N.A1X(C1CO.A09(c106704zl.A04), 36312720127891012L)) {
            return null;
        }
        C0M4 c0m4 = c106704zl.A07;
        C7Pe c7Pe = new C7Pe();
        c7Pe.A00 = c0m4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7Pe;
    }
}
