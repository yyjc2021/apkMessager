package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.5fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117335fO implements InterfaceC55713RnE {
    public final C117345fP A00 = (C117345fP) C272118f.A01(147575);

    @NeverInline
    public C117335fO() {
    }

    @Override // p000X.InterfaceC55713RnE
    public EFY AT6(Uri uri) throws IOException {
        C24750yX.A0G(uri, 0);
        if (!this.A00.A02()) {
            return ((C50931OhD) C272118f.A01(114957)).AT6(uri);
        }
        EFY efyAT6 = ((C54536R9x) C272118f.A01(148403)).AT6(uri);
        try {
            EFY efyAT62 = ((C50931OhD) C272118f.A01(114957)).AT6(uri);
            efyAT6.A07 = efyAT62.A07;
            efyAT6.A05 = efyAT62.A05;
            return efyAT6;
        } catch (Exception unused) {
            return efyAT6;
        }
    }
}
