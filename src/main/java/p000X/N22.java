package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N22 {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;

    public static final N22 A00(Object obj) {
        N22 n22 = new N22();
        n22.A00 = FbInjector.A00();
        n22.A02 = C271818c.A00(131897);
        n22.A01 = (FbUserSession) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n22;
    }

    public File A01(String str, String str2) {
        return ((C46437M1a) this.A02.get()).A03(this.A01, AbstractC10760Rg.A0Z(str, str2), 594169501);
    }

    public File A02(String str, String str2, String str3) {
        return ((C46437M1a) this.A02.get()).A02(this.A01, AbstractC10760Rg.A0k(str, str3, str2), 594169501);
    }
}
