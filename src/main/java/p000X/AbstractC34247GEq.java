package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import java.util.HashSet;

/* renamed from: X.GEq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34247GEq {
    public static final C34219GDc A00(Context context) {
        HashSet hashSetA13 = ECH.A13(context, 0);
        String strA0u = ECH.A0u(context, 2132020739);
        return new C34219GDc(EnumC34131dQ.A50, ECH.A0v(context, 2132020738), strA0u, AbstractC93764aE.A0e("icon", hashSetA13, hashSetA13), 2, false);
    }

    public static final boolean A01(FbUserSession fbUserSession, MontageBucketPreview montageBucketPreview, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (z) {
            if (montageBucketPreview != null) {
                C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
                if (!c36251hR.A00() || !C18N.A1X(c36251hR.A00, 36322959331053112L)) {
                }
            }
            return false;
        }
        return true;
    }
}
