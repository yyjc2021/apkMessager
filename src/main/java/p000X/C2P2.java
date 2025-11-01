package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;

/* renamed from: X.2P2 */
/* loaded from: classes2.dex */
public final class C2P2 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;

    public C2P2(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273518x.A00(98435);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 99682);
        this.A02 = C273518x.A00(98439);
    }

    public final boolean A00(MontageBucketPreview montageBucketPreview) throws NumberFormatException {
        boolean z = false;
        if ((montageBucketPreview != null ? montageBucketPreview.A04 : null) == null || !((C34581eE) this.A01.A00.get()).A00()) {
            return false;
        }
        try {
            String str = montageBucketPreview.A06.f3830id;
            C24750yX.A0C(str);
            z = !((C57772iK) this.A00.A00.get()).A01(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(Long.parseLong(str))));
            return z;
        } catch (NumberFormatException unused) {
            C18960nH.A0P("MontageViewHelper", "Failed to parse user key: %s", montageBucketPreview.A06.f3830id);
            return z;
        }
    }
}
