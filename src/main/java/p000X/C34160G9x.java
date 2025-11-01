package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.G9x */
/* loaded from: classes7.dex */
public final class C34160G9x {
    public static final ImmutableSet A02;
    public Context A00;
    public C1Ae A01;

    static {
        ImmutableSet immutableSetA07 = ImmutableSet.A07("image/tiff", "image/x-photoshop", "image/x-coreldraw", "image/svg+xml", "image/vnd.djvu", "image/nef", "image/webp");
        C24750yX.A0C(immutableSetA07);
        A02 = immutableSetA07;
    }

    public final boolean A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        GTO gto = new GTO(7);
        if (!A02.contains(C24750yX.A04(str))) {
            return true;
        }
        C93784aG c93784aG = (C93784aG) AbstractC93744aC.A0f(this.A01, 68401);
        Context context = this.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        c23061AwOA04.A0M(2132030451);
        c23061AwOA04.A0J(C18O.A0f(context, context.getString(2132018603), 2132030450));
        c23061AwOA04.A09(gto);
        c23061AwOA04.A0K(false);
        c23061AwOA04.A03();
        return false;
    }
}
