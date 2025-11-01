package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.55Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55Y implements C45K {
    public final C0M4 A00 = AbstractC93744aC.A0G();

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        if (!C18N.A1X(C1CO.A08(), 36310632790033456L) || enumC57432hl.equals(EnumC57432hl.FULL_BALANCE)) {
            return;
        }
        C271918d c271918dA03 = C1O9.A03(context);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C7IV.class, null, "ZeroNotifyFBBasicMode", null, "fbandroid", null, 1076884637, 0, 1207170773L, 1207170773L, false, true));
        ((C95214d3) c271918dA03.get()).A08(fbUserSessionA0N, new C44881L9x(this, 12), new L9K(this, 12), c84793wtA0F);
    }
}
