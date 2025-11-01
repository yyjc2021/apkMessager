package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.94a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1921894a {
    public static final C1921894a A00 = new C1921894a();

    public final CharSequence A00(Context context, MigColorScheme migColorScheme, String str, boolean z) {
        String str2 = str;
        C24750yX.A0G(migColorScheme, 1);
        C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (!C18N.A1X(C53222Yx.A00(c53222Yx), 36318990783101745L)) {
            return C18N.A0t(context, 2132031171);
        }
        if (str == null) {
            str2 = "";
        }
        C24750yX.A0G(fbUserSessionA08, 0);
        return C22727AqX.A00.A01(context, fbUserSessionA08, migColorScheme, "[creator_name]", str2, null, 2132031172, z, false);
    }
}
