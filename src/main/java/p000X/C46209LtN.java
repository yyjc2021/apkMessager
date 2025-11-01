package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.LtN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46209LtN extends MWQ {
    public Context A00;

    @Override // p000X.MWQ
    public boolean A00(FbUserSession fbUserSession, ServiceException serviceException, int i) {
        if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE || i != 100) {
            return false;
        }
        C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(this.A00, 49309);
        c125865w9.A02(c125865w9.A03(2132017824));
        return true;
    }
}
