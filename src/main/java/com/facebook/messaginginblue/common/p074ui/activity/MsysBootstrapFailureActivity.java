package com.facebook.messaginginblue.common.p074ui.activity;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import p000X.AbstractC22361AkM;
import p000X.C0RU;
import p000X.C18N;
import p000X.ED7;
import p000X.FKX;
import p000X.ILZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MsysBootstrapFailureActivity extends FbFragmentActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        FKX fkxValueOf;
        String string;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("msys_boostrap_failure_mode")) == null) {
            fkxValueOf = FKX.A02;
        } else {
            try {
                fkxValueOf = FKX.valueOf(string);
                if (fkxValueOf == null) {
                    fkxValueOf = FKX.A02;
                }
            } catch (IllegalArgumentException unused) {
                fkxValueOf = FKX.A02;
            }
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ED7 ed7 = new ED7(47, fkxValueOf, this);
        ILZ ilz = new ILZ();
        ilz.A00 = fbUserSession;
        ilz.A01 = fkxValueOf;
        ilz.A02 = ed7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        setContentView(LithoView.A01(this, ilz));
    }
}
