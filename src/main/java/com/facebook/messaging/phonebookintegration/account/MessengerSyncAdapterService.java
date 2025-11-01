package com.facebook.messaging.phonebookintegration.account;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C0DX;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4KB;
import p000X.C5H4;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MessengerSyncAdapterService extends C4KB {
    public C5H4 A00;

    @Override // p000X.AbstractServiceC09550Lh
    public IBinder A10(Intent intent) {
        C5H4 c5h4 = this.A00;
        if (c5h4 != null) {
            return c5h4.getSyncAdapterBinder();
        }
        return null;
    }

    @Override // p000X.C4KB
    public void A12() {
        int iA04 = C0DX.A04(477233597);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        Context applicationContext = getApplicationContext();
        C24750yX.A0G(fbUserSessionA0K, 1);
        C5H4 c5h4 = new C5H4(applicationContext, true);
        c5h4.A00 = fbUserSessionA0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c5h4;
        C0DX.A0A(-173268887, iA04);
    }
}
