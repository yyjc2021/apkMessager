package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8bS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC179108bS {
    public static final boolean A00(Context context, FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c181488gO, 2);
        if (((C182098hY) C28231Dh.A01(context, 66930)).A00(fbUserSession, c181488gO, C0RG.A0Y)) {
            return c181488gO.A0a || ((C9h9) C28231Dh.A01(context, 66931)).A01();
        }
        return false;
    }
}
