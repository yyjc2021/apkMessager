package p000X;

import android.content.Intent;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Cl, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Cl extends C0MV {
    @Override // p000X.C0MV
    public /* bridge */ /* synthetic */ AnonymousClass116 A00() {
        C11M.A01(this.A01);
        C11M.A01(this.A00);
        C072109v c072109v = (C072109v) this.A01;
        Intent intent = this.A00;
        C11B c11b = new C11B();
        c11b.A01 = c072109v;
        c11b.A00 = intent;
        c11b.A02 = "FBNS_DEFAULT_DOMAIN";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c11b;
    }
}
