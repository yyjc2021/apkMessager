package com.facebook.messaging.encryptedbackups.utils.debug;

import android.os.Bundle;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass223;
import p000X.C0RU;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C22A;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27535Cwr;
import p000X.C27609CyX;
import p000X.C27856DAm;
import p000X.C27991DHn;
import p000X.D0O;
import p000X.DGL;
import p000X.E3Y;

/* loaded from: classes6.dex */
public final class EncryptedBackupDebugActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C27856DAm A01;
    public C27609CyX A02;
    public C22A A03;
    public final Handler A04 = AnonymousClass001.A09();

    public static final void A1A(EncryptedBackupDebugActivity encryptedBackupDebugActivity) {
        C22A c22a = encryptedBackupDebugActivity.A03;
        if (c22a == null) {
            C24750yX.A0O("encryptedBackupsManager");
            throw C0RU.createAndThrow();
        }
        C27991DHn.A00(C22A.A02(c22a), encryptedBackupDebugActivity, 26);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        AnonymousClass223 anonymousClass223 = (AnonymousClass223) C272118f.A01(67219);
        String str = "fbUserSession";
        if (this.A00 != null) {
            if (!C18N.A1X(anonymousClass223.A06(), 36315726605592564L)) {
                finish();
            }
            FbUserSession fbUserSessionA03 = ((C19p) C272118f.A01(66011)).A03(this);
            this.A00 = fbUserSessionA03;
            if (fbUserSessionA03 != null) {
                this.A03 = (C22A) C1C7.A05(fbUserSessionA03, 66213);
                String stringExtra = getIntent().getStringExtra("USER_FLOW");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                if (stringExtra.equals("RC")) {
                    AbstractC272018e.A05(82376);
                    FbUserSession fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        C27609CyX c27609CyX = new C27609CyX(fbUserSession, this);
                        this.A02 = c27609CyX;
                        DGL.A00(this, c27609CyX.A02, E3Y.A00(this, 48), 81);
                        return;
                    }
                } else {
                    if (!stringExtra.equals("PIN")) {
                        finish();
                        return;
                    }
                    FbUserSession fbUserSessionA032 = ((C19p) C272118f.A01(66011)).A03(this);
                    AbstractC272018e.A05(82215);
                    C27856DAm c27856DAmA00 = D0O.A00(this, fbUserSessionA032, (C27535Cwr) C272118f.A01(82201));
                    this.A01 = c27856DAmA00;
                    DGL.A00(this, AbstractC22359AkK.A0F(c27856DAmA00.A0J), E3Y.A00(this, 47), 81);
                    C27856DAm c27856DAm = this.A01;
                    str = "pinViewData";
                    if (c27856DAm != null) {
                        c27856DAm.A09("142857", null);
                        C27856DAm c27856DAm2 = this.A01;
                        if (c27856DAm2 != null) {
                            c27856DAm2.A09("142857", null);
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
