package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;

/* renamed from: X.FAj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32307FAj extends AbstractC89004Da {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FFc A01;

    public C32307FAj(Context context, FFc fFc) {
        this.A01 = fFc;
        this.A00 = context;
    }

    @Override // p000X.AbstractC89004Da
    public boolean A00(C56K c56k, UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        FFc fFc = this.A01;
        MontageBucketPreview montageBucketPreview = fFc.A08;
        if (montageBucketPreview == null || !userKey.equals(montageBucketPreview.A06)) {
            return true;
        }
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
        C1CI c1ci = fFc.A05;
        if (c1ci.A0A()) {
            FFc.A00(fFc);
            return true;
        }
        c1ci.A06(new HCL(fbUserSessionA0M, fFc));
        return true;
    }
}
