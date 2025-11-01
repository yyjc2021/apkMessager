package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;

/* renamed from: X.3M9 */
/* loaded from: classes2.dex */
public final class C3M9 {
    public static final Uri A04 = C0C4.A04(AbstractC10760Rg.A0Z("content://", C3G4.A03));
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03 = C271818c.A00(131194);

    public C3M9() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = new C27801Bb(contextA00, 131205);
        this.A02 = C271818c.A00(65727);
    }

    public static final C3M9 A00() {
        return new C3M9();
    }
}
