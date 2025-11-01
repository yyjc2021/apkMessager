package com.facebook.messaging.nativepagereply.plugins.accountswitchhalfsheet.businessinboxprofileshortcut;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0NH;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.FJ0;

/* loaded from: classes3.dex */
public final class BusinessInboxProfileShortcutHandlerImplementation {
    public final C0X0 A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public BusinessInboxProfileShortcutHandlerImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(c0x0, 3);
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = c0x0;
    }

    public static final boolean A00(C0X0 c0x0, BusinessInboxProfileShortcutHandlerImplementation businessInboxProfileShortcutHandlerImplementation) {
        if (c0x0.A1S() || c0x0.A0B) {
            ((C0NH) C272118f.A01(65727)).DBI("BusinessInboxProfileShortcutHandlerImplementation", "Account switch half sheet opened after state saved or activity destroyed.");
            return false;
        }
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(businessInboxProfileShortcutHandlerImplementation.A01, 66203);
        FJ0 fj0 = new FJ0();
        fj0.A04 = migColorScheme;
        if (!fj0.isAdded()) {
            fj0.A0x(c0x0, "BusinessInboxProfileShortcutHandlerImplementation");
            return true;
        }
        View view = fj0.mView;
        if (view == null) {
            return true;
        }
        view.invalidate();
        return true;
    }
}
