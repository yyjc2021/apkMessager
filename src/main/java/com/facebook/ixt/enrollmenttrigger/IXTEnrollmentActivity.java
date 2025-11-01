package com.facebook.ixt.enrollmenttrigger;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40447JEq;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C36705Hbs;
import p000X.C40266J7h;
import p000X.C49663Nsx;
import p000X.C58402jW;
import p000X.C58462jc;
import p000X.ECF;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC50406ORh;
import p000X.MXy;
import p000X.OBC;
import p000X.OZU;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class IXTEnrollmentActivity extends FbFragmentActivity implements InterfaceC33671cR, InterfaceC50406ORh {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC12750aj A03;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        InterfaceC12750aj interfaceC12750aj = this.A03;
        if (interfaceC12750aj != null) {
            MXy mXy = (MXy) interfaceC12750aj.get();
            mXy.A05.remove(this);
            mXy.A04 = null;
            mXy.A01 = null;
            mXy.A02 = null;
            mXy.A00 = null;
            AbstractC44815L6u.A1G((C58402jW) C273418w.A0D(mXy.A03), false);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        this.A03 = (InterfaceC12750aj) C272118f.A01(131299);
        this.A01 = C271918d.A00(115286);
        this.A02 = ECF.A0U(this, 114764);
        setContentView(C01932._name_removed__res_0x7f1e0374);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1047463579);
        super.onResume();
        InterfaceC12750aj interfaceC12750aj = this.A03;
        AnonymousClass066.A00(interfaceC12750aj);
        MXy mXy = (MXy) interfaceC12750aj.get();
        if (mXy.A01 == null && mXy.A02 == null) {
            finish();
        } else {
            mXy.A05.add(this);
            OZU ozu = mXy.A00;
            C58462jc c58462jcAAB = ozu != null ? ozu.AAB() : null;
            if (c58462jcAAB == null || c58462jcAAB.A0t(642643451) == null) {
                OZU ozu2 = mXy.A00;
                if (ozu2 != null && ozu2.A9b() != null) {
                    mXy.A00 = null;
                    C0M4 c0m4 = this.A01;
                    AnonymousClass066.A00(c0m4);
                    c0m4.get();
                    AnonymousClass066.A00(this.A00);
                    throw AnonymousClass001.A0q(AbstractC36434HSp.A00(34));
                }
            } else {
                mXy.A00 = null;
                C36705Hbs c36705Hbs = (C36705Hbs) AbstractC44810L6p.A0d(this.A02);
                String strA0t = c58462jcAAB.A0t(642643451);
                FbUserSession fbUserSession = this.A00;
                AnonymousClass066.A00(fbUserSession);
                C40266J7h c40266J7hA01 = c36705Hbs.A01(fbUserSession, strA0t);
                OBC obc = new OBC(this, mXy);
                C49663Nsx c49663Nsx = new C49663Nsx();
                c49663Nsx.A00 = obc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c40266J7hA01.A03 = c49663Nsx;
                AbstractC40447JEq.A00(c58462jcAAB, c40266J7hA01.A00(c40266J7hA01.A01));
            }
        }
        C0DX.A07(-1637264199, iA00);
    }
}
