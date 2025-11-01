package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.zone.policy.ZonePolicy;

/* renamed from: X.819 */
/* loaded from: classes5.dex */
public final class AnonymousClass819 {
    public static final String A00(Context context, FbUserSession fbUserSession) {
        StringBuilder sb;
        String str;
        String strA0B = ((C55592e6) C1C7.A02(null, fbUserSession, 65831)).A0B(ZonePolicy.A0C);
        int iOrdinal = AbstractC40711qG.A00(context).ordinal();
        if (iOrdinal == 1) {
            sb = new StringBuilder();
            str = "chatheads;";
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 0) {
                    return strA0B;
                }
                throw C18N.A16();
            }
            sb = new StringBuilder();
            str = "bubbles;";
        }
        sb.append(str);
        sb.append(strA0B);
        return sb.toString();
    }
}
