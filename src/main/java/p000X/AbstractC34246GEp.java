package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashSet;

/* renamed from: X.GEp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34246GEp {
    public static final C34219GDc A00(Context context) {
        HashSet hashSetA13 = ECH.A13(context, 0);
        String strA0u = ECH.A0u(context, 2132020751);
        return new C34219GDc(EnumC34131dQ.A31, ECH.A0v(context, 2132020737), strA0u, AbstractC93764aE.A0e("icon", hashSetA13, hashSetA13), 8, true);
    }

    public static final boolean A01(FbUserSession fbUserSession, String str) {
        AbstractC93754aD.A1K(str, fbUserSession);
        C273418w c273418wA00 = C273518x.A00(66956);
        if (str.equals("universal_search_contact_long_click") || str.equals("universal_search_noncontact_long_click")) {
            return false;
        }
        c273418wA00.get();
        return true;
    }
}
