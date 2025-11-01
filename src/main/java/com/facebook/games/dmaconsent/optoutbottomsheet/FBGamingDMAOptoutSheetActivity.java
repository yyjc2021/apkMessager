package com.facebook.games.dmaconsent.optoutbottomsheet;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC37931I1b;
import p000X.AbstractC40400JCr;
import p000X.AbstractC41811Jo4;
import p000X.AbstractC41831JpM;
import p000X.AbstractC42040JuP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass277;
import p000X.C02P;
import p000X.C0DK;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1CO;
import p000X.C22580Anz;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C37935I1f;
import p000X.C37937I1h;
import p000X.C37938I1i;
import p000X.C41681s6;
import p000X.C42372K5a;
import p000X.C42373K5b;
import p000X.C89744Gn;
import p000X.ECE;
import p000X.EnumC39791Iuy;
import p000X.EnumC39870IwF;
import p000X.EnumC39945IxS;
import p000X.EnumC41571rt;
import p000X.HV6;
import p000X.I0R;
import p000X.I12;
import p000X.I1A;
import p000X.I1C;
import p000X.I1T;
import p000X.InterfaceC121625o4;
import p000X.InterfaceC44223Kt5;
import p000X.JYR;
import p000X.SY2;

/* loaded from: classes8.dex */
public final class FBGamingDMAOptoutSheetActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final InterfaceC121625o4 A04 = new C42373K5b(this, 1);
    public final InterfaceC44223Kt5 A03 = new C42372K5a(this, 1);
    public final C273418w A01 = AbstractC93734aB.A0c();
    public final C89744Gn A05 = AbstractC165607oQ.A0b(new HV6(this, 32));
    public final C89744Gn A07 = AbstractC165607oQ.A0b(new HV6(this, 34));
    public final C89744Gn A08 = AbstractC165607oQ.A0b(new HV6(this, 35));
    public final C89744Gn A06 = AbstractC165607oQ.A0b(new HV6(this, 33));
    public final CallerContext A02 = new CallerContext(null, "FBGamingDMAOptoutSheetActivity", XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, null);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C89744Gn c89744Gn;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        I0R i0r = new I0R(c41681s6A0L);
        i0r.A0q(2132023039);
        EnumC39945IxS enumC39945IxS = EnumC39945IxS.A02;
        ((I1C) i0r).A03 = enumC39945IxS;
        i0r.A06 = this.A05;
        if (C273418w.A0D(this.A01) == C02P.A0D) {
            AbstractC93764aE.A0h();
            if (C18N.A1X(C1CO.A08(), 36320429593936203L)) {
                i0r = new I0R(c41681s6A0L);
                i0r.A0q(2132023043);
                ((I1C) i0r).A03 = enumC39945IxS;
                c89744Gn = this.A07;
            } else {
                if (this.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                String strA0v = C18N.A0v(C1CO.A08(), 36883379547145664L);
                if (strA0v != null && strA0v.length() != 0) {
                    i0r = new I0R(c41681s6A0L);
                    i0r.A0q(2132023044);
                    ((I1C) i0r).A03 = enumC39945IxS;
                    c89744Gn = this.A08;
                }
            }
            i0r.A06 = c89744Gn;
        }
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
        jyrA00.A01 = this;
        C26u c26uA00 = C26D.A00(c41681s6A0L);
        C26u c26uA002 = C26D.A00(c41681s6A0L);
        c26uA002.A0O();
        c26uA002.A0v(16.0f);
        C26u c26uA003 = C26D.A00(c41681s6A0L);
        c26uA003.A0x(16.0f);
        c26uA003.A0J();
        I1T i1tA01 = AbstractC41831JpM.A01(c41681s6A0L);
        i1tA01.A0s(SY2.A0f);
        i1tA01.A0r();
        i1tA01.A0q();
        i1tA01.A0v(EnumC41571rt.A01);
        CallerContext callerContext = this.A02;
        AbstractC42040JuP.A0B(callerContext, i1tA01, c26uA003);
        AbstractC22352AkD.A1G(c26uA003, c26uA002);
        I1A i1aA00 = AbstractC40400JCr.A00(c41681s6A0L);
        EnumC39791Iuy enumC39791Iuy = EnumC39791Iuy.A03;
        i1aA00.A00 = enumC39791Iuy;
        C37935I1f c37935I1f = new C37935I1f();
        c37935I1f.A02 = c41681s6A0L.A0P(2132023042);
        i1aA00.A0s(new C37938I1i(c37935I1f));
        AbstractC37931I1b.A02(i1aA00).A0J();
        AbstractC42040JuP.A0B(callerContext, i1aA00, c26uA002);
        I1A i1a = new I1A(c41681s6A0L);
        i1a.A00 = enumC39791Iuy;
        i1a.A0D = true;
        EnumC39870IwF enumC39870IwF = EnumC39870IwF.A03;
        Context contextA00 = C41681s6.A00(c41681s6A0L);
        String strA0P = c41681s6A0L.A0P(2132023040);
        String strA0P2 = c41681s6A0L.A0P(2132023039);
        C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
        c0dkA0H.A03(strA0P);
        c0dkA0H.A06(new C22580Anz(this, contextA00, 2), ECE.A00(412), strA0P2, 33);
        i1a.A0r(new C37937I1h(enumC39870IwF, c0dkA0H.A00(), false));
        AbstractC37931I1b.A02(i1a).A0J();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        AbstractC42040JuP.A0J(i1a, ((AbstractC37931I1b) i1a).A05, anonymousClass277, 16.0f);
        AbstractC42040JuP.A0B(callerContext, i1a, c26uA002);
        C26u c26uA004 = C26D.A00(c41681s6A0L);
        c26uA004.A1t(anonymousClass277, 16.0f);
        I12 i12 = new I12(c41681s6A0L);
        i12.A0q(i0r);
        I0R i0r2 = new I0R(c41681s6A0L);
        i0r2.A0q(2132023041);
        ((I1C) i0r2).A03 = EnumC39945IxS.A06;
        i0r2.A06 = this.A06;
        i12.A0r(i0r2);
        AbstractC42040JuP.A0B(callerContext, i12, c26uA004);
        c26uA002.A2O(c26uA004);
        AbstractC22352AkD.A1G(c26uA002, c26uA00);
        jyrA00.A0E = c26uA00.A00;
        jyrA00.A06 = this.A04;
        jyrA00.A05 = this.A03;
        jyrA00.A01(callerContext).A02();
    }
}
