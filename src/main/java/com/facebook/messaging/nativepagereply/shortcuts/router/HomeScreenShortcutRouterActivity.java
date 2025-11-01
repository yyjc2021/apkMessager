package com.facebook.messaging.nativepagereply.shortcuts.router;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import p000X.AbstractC22354AkF;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C06I;
import p000X.C070909i;
import p000X.C125865w9;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C34155G9s;
import p000X.EEG;
import p000X.GD1;
import p000X.GDO;
import p000X.GRP;

/* loaded from: classes7.dex */
public final class HomeScreenShortcutRouterActivity extends FbFragmentActivity {
    public final C273418w A00 = AbstractC22354AkF.A0C();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C070909i c070909iA06;
        Intent intentA00;
        super.A31(bundle);
        C272118f.A01(66068);
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36310787394831748L)) {
            C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(this, 49309);
            GD1 gd1A00 = GRP.A00(this);
            gd1A00.A01 = this;
            GRP.A01(gd1A00, c125865w9);
            return;
        }
        if (getIntent() == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String stringExtra = getIntent().getStringExtra("EXTRA_TARGET_ACCOUNT_ID");
        String stringExtra2 = getIntent().getStringExtra("EXTRA_OWNER_ACCOUNT_ID");
        if (stringExtra == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (stringExtra2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSessionA03 = ((C19p) C273418w.A0D(this.A00)).A03(this);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA03;
        String str = C1CL.A02(fbUserSessionA03).mIsPageContext ? fbUserSessionImpl.A01 : fbUserSessionImpl.A00;
        if (fbUserSessionImpl.A04 || C24750yX.areEqual(fbUserSessionImpl.A00, stringExtra)) {
            if (isTaskRoot()) {
                C34155G9s c34155G9s = (C34155G9s) C272118f.A01(98400);
                c070909iA06 = ((C06I) C272118f.A01(3)).A06();
                intentA00 = c34155G9s.A00();
                c070909iA06.A0B(this, intentA00);
            }
            finish();
        }
        if (C24750yX.areEqual(str, stringExtra2)) {
            ((GDO) AbstractC272018e.A05(100494)).A01(this, fbUserSessionA03, null, stringExtra, EEG.A02.sourceName);
            finish();
        }
        c070909iA06 = ((C06I) C272118f.A01(3)).A06();
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        intentA00 = C18N.A0E(this, SwitchAccountActivity.class).putExtra("extra_account_switch_redirect_source", EEG.A02.sourceName).putExtra("extra_account_switch_target_account_owner_id", stringExtra2);
        c070909iA06.A0B(this, intentA00);
        finish();
    }
}
