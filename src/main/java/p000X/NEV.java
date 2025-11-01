package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NEV {
    public static final Map A01 = new C55234Rd5();
    public static final Map A00 = new Rd4();

    public final void A00(Context context, FbUserSession fbUserSession, EnumC52182Pen enumC52182Pen) {
        Intent intentA0E;
        C24750yX.A0G(fbUserSession, 0);
        if (AnonymousClass001.A1U(C272118f.A01(98454))) {
            String strA0c = AnonymousClass001.A0c(enumC52182Pen, A00);
            if (strA0c != null) {
                C24750yX.A0F(context);
                intentA0E = AbstractC47203MeC.A00(context, strA0c);
            } else {
                Class cls = (Class) A01.get(enumC52182Pen);
                if (cls == null) {
                    return;
                } else {
                    intentA0E = C18N.A0E(context, cls);
                }
            }
            AbstractC10200Or.A09(context, intentA0E);
        }
    }
}
