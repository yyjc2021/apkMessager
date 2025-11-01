package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class GAO {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;

    public GAO() {
        Context contextA0D = C18N.A0D();
        this.A00 = contextA0D;
        this.A02 = AbstractC93734aB.A0b();
        this.A01 = AbstractC93734aB.A0d();
        C27791Ba.A00(contextA0D, 131344);
    }

    public final boolean A00(FbUserSession fbUserSession) {
        InterfaceC90164Io interfaceC90164IoA0L = AbstractC93744aC.A0L(this.A02);
        C1DO c1doA01 = C1DO.A01(new C1DO());
        ((AbstractC62132rj) c1doA01).A00 = true;
        long jA0A = C18N.A0A(c1doA01.A02(), interfaceC90164IoA0L, 36599718432478318L);
        return ((C5YU) C1C7.A05(fbUserSession, 100671)).A00() || (jA0A > 0 && TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(this.A01)) > jA0A);
    }
}
