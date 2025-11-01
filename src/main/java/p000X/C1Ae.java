package p000X;

import kotlin.Deprecated;

@Deprecated(message = "Please use the new DI API: Instead of `by injector` you want `by Ultralight.get()` or similar. See https://fburl.com/wiki/v46m76q0 for more detailsYou can simplify migration using the Facebook menu: Facebook | Kotlin | Migrate Kotlin file to new DI")
/* renamed from: X.1Ae */
/* loaded from: classes2.dex */
public final class C1Ae {
    public final C1Ag A00;
    public final int[] A01;

    public C1Ae(C45U c45u, int[] iArr) {
        C24750yX.A0G(c45u, 1);
        this.A01 = iArr;
        this.A00 = new C1Ag(c45u);
    }

    public final C1Ag A00() {
        return this.A00;
    }
}
