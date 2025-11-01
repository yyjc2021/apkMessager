package com.facebook.messaging.nativepagereply.plugins.core.nullstate;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24114BaZ;
import p000X.C273418w;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class PageInboxTabEmptyViewImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public MigColorScheme A03;

    public static final boolean A00() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return mobileConfigUnsafeContext.AcD(C1DO.A0A, 36320055931256772L) && mobileConfigUnsafeContext.Ac4(36322353738697549L);
    }

    public final C24114BaZ A01() {
        FbUserSession fbUserSession = this.A01;
        if (!A00()) {
            return null;
        }
        MigColorScheme migColorScheme = this.A03;
        C18P.A1I(fbUserSession, migColorScheme);
        C24114BaZ c24114BaZ = new C24114BaZ();
        c24114BaZ.A00 = fbUserSession;
        c24114BaZ.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24114BaZ;
    }
}
