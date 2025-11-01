package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class Fh4 {
    public Context A00;
    public FbUserSession A01;
    public C32631FSd A02;
    public FfE A03;
    public FX0 A04;

    public void A00(View view, FbUserSession fbUserSession, MigColorScheme migColorScheme, User user, String str) {
        C24750yX.A0G(migColorScheme, 1);
        FfE ffE = this.A03;
        C34662GdG c34662GdG = ffE.A02;
        if (c34662GdG != null) {
            ffE.A05 = str;
            C34662GdG.A00(view, C2w4.NONE, fbUserSession, c34662GdG, null, null, null, null, migColorScheme, null, user, "contact_manager_long_click", null, -1);
        }
    }

    public void A01(FbUserSession fbUserSession) {
        FX0 fx0 = this.A04;
        fx0.A02 = FKL.A03;
        ((C34221GDe) C1C7.A05(fbUserSession, 99744)).A02(fbUserSession);
        InterfaceC36344HOv interfaceC36344HOv = fx0.A01;
        if (interfaceC36344HOv != null) {
            interfaceC36344HOv.ASn();
        }
    }

    public void A02(FbUserSession fbUserSession, String str) {
        FX0 fx0 = this.A04;
        fx0.A02 = FKL.A02;
        C34221GDe c34221GDe = (C34221GDe) C1C7.A05(fbUserSession, 99744);
        if (c34221GDe.A05 != null) {
            c34221GDe.A02(c34221GDe.A00);
        }
        String strA0e = C18O.A0e();
        c34221GDe.A05 = strA0e;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1370));
        if (strA0e != null) {
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, strA0e);
                AbstractC93734aB.A1M(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
            C8X8 c8x8 = (C8X8) C273418w.A0D(c34221GDe.A01);
            c8x8.A03 = true;
            c8x8.A02 = strA0e;
        }
        ((C6Xc) C273418w.A0D(((C32661FUd) C273418w.A0D(c34221GDe.A02)).A01)).A01();
        InterfaceC36344HOv interfaceC36344HOv = fx0.A01;
        if (interfaceC36344HOv != null) {
            interfaceC36344HOv.ARw();
        }
    }
}
