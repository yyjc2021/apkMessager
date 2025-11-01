package com.facebook.orca.threadview;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass066;
import p000X.C06I;
import p000X.C0M4;
import p000X.C122035or;
import p000X.C141006ie;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C34231dc;
import p000X.C461120t;
import p000X.C5RF;
import p000X.C82163ra;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC28021Bz;
import p000X.HMH;
import p000X.InterfaceC50542OXs;

/* loaded from: classes7.dex */
public class ThreadViewBubblesActivity extends ThreadViewActivity implements InterfaceC50542OXs, HMH {
    public FbUserSession A00;
    public C0M4 A01;
    public final C0M4 A05 = C271818c.A00(69035);
    public final C0M4 A06 = C271818c.A00(98402);
    public final C0M4 A07 = C271818c.A00(3);
    public final C0M4 A03 = ECG.A0E();
    public final C0M4 A02 = C271818c.A00(65725);
    public final C0M4 A04 = C271818c.A00(100190);

    @Override // com.facebook.orca.threadview.ThreadViewActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2z(Context context) {
        super.A2z(context);
        this.A01 = AbstractC22352AkD.A0J(this, 67037);
    }

    @Override // com.facebook.orca.threadview.ThreadViewActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        C141006ie c141006ie;
        super.A31(bundle);
        this.A00 = C18O.A0C().A03(this);
        ((C5RF) this.A05.get()).A09(this.A00, this);
        C34231dc c34231dc = super.A03;
        if (c34231dc != null) {
            ThreadKey threadKey = c34231dc.A0H;
            if (threadKey == null) {
                AnonymousClass066.A00(super.A01);
                c34231dc = super.A03;
                c141006ie = new C141006ie();
                threadKey = super.A01;
            } else {
                c141006ie = new C141006ie();
            }
            c141006ie.A00(threadKey);
            c141006ie.A02(EnumC28021Bz.A0T);
            c34231dc.A1b(new ThreadViewParams(c141006ie));
        }
    }

    @Override // p000X.InterfaceC50542OXs
    public void CZa() {
        C34231dc c34231dc = super.A03;
        if (c34231dc != null) {
            c34231dc.A1Y();
        }
    }

    @Override // p000X.InterfaceC50542OXs
    public void CZn() {
        if (super.A03 != null) {
            if (this.A00 != null && !((C1GO) this.A02.get()).A0J()) {
                this.A04.get();
                if (C82163ra.A00(this.A00)) {
                    ECF.A0e(this.A03).A0N(true);
                }
            }
            C0M4 c0m4 = this.A01;
            AnonymousClass066.A00(c0m4);
            c0m4.get();
            FbUserSession fbUserSession = this.A00;
            AnonymousClass066.A00(fbUserSession);
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36322585667652746L)) {
                ((C06I) this.A07.get()).A06().A0B(getBaseContext(), ((C122035or) this.A06.get()).A03());
                finish();
                return;
            }
            if (super.A03.A0H == null) {
                AnonymousClass066.A00(super.A01);
                C34231dc c34231dc = super.A03;
                C141006ie c141006ie = new C141006ie();
                c141006ie.A00(super.A01);
                c141006ie.A02(EnumC28021Bz.A0T);
                c141006ie.A0C = null;
                c141006ie.A09 = null;
                c141006ie.A0A = null;
                c34231dc.A1b(new ThreadViewParams(c141006ie));
            }
            super.A03.A1Z();
        }
    }

    @Override // p000X.InterfaceC50542OXs
    public void CZy() {
        ((C461120t) C272118f.A01(67647)).A07.set(true);
    }
}
