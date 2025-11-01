package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.32f */
/* loaded from: classes2.dex */
public abstract class AbstractC671332f extends AbstractC878046y {
    public static final Boolean A00() {
        C468224d c468224d = (C468224d) AbstractC272018e.A05(82185);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(contextA0H, null, 65552));
        C24750yX.A0G(fbUserSessionA08, 0);
        return Boolean.valueOf(c468224d.A03(fbUserSessionA08) != C0RG.A02);
    }
}
