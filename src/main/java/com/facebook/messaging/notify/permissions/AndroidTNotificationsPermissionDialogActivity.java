package com.facebook.messaging.notify.permissions;

import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC1072652a;
import p000X.AbstractC187008qz;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass000;
import p000X.C02P;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C1OD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C471225j;
import p000X.C471425l;
import p000X.C48c;
import p000X.C51p;
import p000X.C62112rg;
import p000X.ECJ;
import p000X.FDN;
import p000X.InterfaceC33671cR;
import p000X.NMC;

/* loaded from: classes7.dex */
public final class AndroidTNotificationsPermissionDialogActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public FbUserSession A00;
    public final C273418w A05 = C273318u.A00(49243);
    public final C273418w A01 = C18N.A0L();
    public final C273418w A03 = C273318u.A00(66643);
    public final C273418w A02 = C273518x.A00(132367);
    public final C273418w A04 = AbstractC93734aB.A0c();

    public static final /* synthetic */ C471425l A1B(AndroidTNotificationsPermissionDialogActivity androidTNotificationsPermissionDialogActivity) {
        return (C471425l) C273418w.A0D(androidTNotificationsPermissionDialogActivity.A03);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        if (C273418w.A0D(this.A04) == C02P.A0Q && Build.VERSION.SDK_INT >= 33) {
            AbstractC1072652a.A00(this);
        }
        Integer num = getIntent().getBooleanExtra(C18M.A00(2241), false) ? C0RG.A01 : C0RG.A00;
        Integer num2 = C0RG.A01;
        int iAtr = num == num2 ? C273418w.A0B(this.A01).Atr(C471225j.A0D, 0) : 0;
        ((C51p) C273418w.A0D(this.A05)).A00(this).AHe(ECJ.A0U(), new FDN(this, num, iAtr), new String[]{AnonymousClass000.A00(6)});
        if (bundle == null) {
            C273418w.A0G(this.A03);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C24750yX.A0G(num, 1);
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC187008qz.A01(), C18M.A00(1623));
            if (c62112rgA0K.isSampled()) {
                c62112rgA0K.A7f("feature_name", C18M.A00(1911));
                c62112rgA0K.A7f("event_type", "impression");
                c62112rgA0K.A7f(C18M.A00(910), num.intValue() != 0 ? "post_login" : C18M.A00(540));
                c62112rgA0K.A6X(C18M.A00(2075), C18N.A0l(iAtr));
                c62112rgA0K.Beo();
            }
            if (num != num2) {
                ((NMC) C273418w.A0D(this.A02)).A05("login", "pre_login_notifications_permission_dialog", null);
                return;
            }
            C48c c48cA0A = C273418w.A0A(this.A01);
            c48cA0A.Ck8(C471225j.A0D, iAtr + 1);
            c48cA0A.commitImmediately();
        }
    }
}
