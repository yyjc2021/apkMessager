package com.facebook.messaging.encryptedbackups.pinreset;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26233CZq;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C0DK;
import p000X.C0RU;
import p000X.C22452Als;
import p000X.C23061AwO;
import p000X.C23892BPt;
import p000X.C24750yX;
import p000X.C25669C3c;
import p000X.C26860Ckk;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27369Ctb;
import p000X.C27481Cvq;
import p000X.C36453HTn;
import p000X.CIX;
import p000X.CVM;
import p000X.DDF;
import p000X.DGL;
import p000X.E3Y;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbPinResetFlowActivity extends FbFragmentActivity {
    public final C273418w A00 = C273318u.A00(164080);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        overridePendingTransition(0, 0);
        ((C36453HTn) AbstractC29061Hl.A04(this, A2g(), 115244)).A01(this);
        C273418w.A0G(this.A00);
        FbUserSession fbUserSessionA2g = A2g();
        C24750yX.A0G(fbUserSessionA2g, 2);
        CVM cvm = new CVM();
        cvm.A00 = this;
        cvm.A02 = fbUserSessionA2g;
        cvm.A03 = AbstractC22354AkF.A0U(this);
        cvm.A04 = C273318u.A01(this, 68401);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26860Ckk c26860Ckk = new C26860Ckk(this);
        CIX cix = CIX.A02;
        cvm.A05 = c26860Ckk;
        Context context = cvm.A00;
        C273318u.A05(context, 164081);
        FbUserSession fbUserSession = cvm.A02;
        Map map = C27369Ctb.A0B;
        AbstractC22357AkI.A1T(context, fbUserSession, 2);
        C27369Ctb c27369Ctb = new C27369Ctb();
        c27369Ctb.A00 = context;
        c27369Ctb.A01 = fbUserSession;
        c27369Ctb.A05 = C273318u.A01(context, 147782);
        c27369Ctb.A09 = AnonymousClass016.A01(C22452Als.A00(c27369Ctb, 27));
        c27369Ctb.A06 = AbstractC22354AkF.A0F();
        c27369Ctb.A07 = AbstractC22354AkF.A0B();
        c27369Ctb.A0A = AnonymousClass016.A01(C22452Als.A00(c27369Ctb, 29));
        c27369Ctb.A08 = AbstractC22354AkF.A09();
        c27369Ctb.A03 = AbstractC22352AkD.A0D(C25669C3c.A00);
        c27369Ctb.A02 = AbstractC22352AkD.A0D(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        cvm.A06 = c27369Ctb;
        C273418w.A0G(cvm.A04);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(cvm.A00, cvm.A03);
        c23061AwOA0U.A0M(2132023123);
        c23061AwOA0U.A05(2132023122);
        DDF.A04(c23061AwOA0U, cvm, 82, 2132023120);
        DDF.A00(c23061AwOA0U, ((C0DK) E3Y.A00(cvm, 13).invoke(AbstractC165637oT.A0H(cvm.A00))).A00(), cvm, 83);
        c23061AwOA0U.A0K(false);
        cvm.A01 = c23061AwOA0U.A0L();
        C27369Ctb c27369Ctb2 = cvm.A06;
        if (c27369Ctb2 != null) {
            DGL.A00(this, c27369Ctb2.A03, E3Y.A00(cvm, 14), 71);
            C27369Ctb c27369Ctb3 = cvm.A06;
            if (c27369Ctb3 != null) {
                DGL.A00(this, c27369Ctb3.A02, E3Y.A00(cvm, 15), 71);
                C27369Ctb c27369Ctb4 = cvm.A06;
                if (c27369Ctb4 != null) {
                    C27481Cvq c27481CvqA00 = AbstractC26233CZq.A00(E3Y.A00(c27369Ctb4, 21));
                    c27369Ctb4.A04 = c27481CvqA00;
                    C23892BPt c23892BPt = new C23892BPt();
                    c23892BPt.A00 = cix;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27481CvqA00.A01(c23892BPt);
                    return;
                }
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }
}
