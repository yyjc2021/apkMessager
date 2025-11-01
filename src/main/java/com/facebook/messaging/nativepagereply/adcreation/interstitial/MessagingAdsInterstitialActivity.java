package com.facebook.messaging.nativepagereply.adcreation.interstitial;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C1tP;
import p000X.C24062BZj;
import p000X.C24750yX;
import p000X.C25493BxV;
import p000X.C26D;
import p000X.C26u;
import p000X.C271918d;
import p000X.C28260DSg;
import p000X.C3LC;
import p000X.C41681s6;
import p000X.C45761zk;
import p000X.C48707NLu;
import p000X.C62112rg;
import p000X.C93934aX;
import p000X.CLQ;
import p000X.COA;
import p000X.DFJ;
import p000X.EnumC34131dQ;

/* loaded from: classes6.dex */
public final class MessagingAdsInterstitialActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C3LC A01;

    public static final CLQ A1A(MessagingAdsInterstitialActivity messagingAdsInterstitialActivity) {
        for (CLQ clq : CLQ.values()) {
            if (C24750yX.areEqual(clq.serverValue, messagingAdsInterstitialActivity.getIntent().getStringExtra("entry_point"))) {
                return clq;
            }
        }
        return CLQ.A07;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C26u c26uA01;
        C24062BZj c24062BZjA06;
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A00 = fbUserSessionA0B;
        String str = "fbUserSession";
        if (fbUserSessionA0B != null) {
            C3LC c3lc = (C3LC) C1C7.A02(this, fbUserSessionA0B, 82258);
            this.A01 = c3lc;
            if (c3lc == null) {
                str = "logger";
            } else {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "biim_ad_creation_imp_interstitial");
                    if (C1CL.A02(fbUserSession).mIsPageContext && c62112rgA0A.isSampled()) {
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                        AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(fbUserSessionImpl.A00));
                        c62112rgA0A.A6X(AnonymousClass000.A00(194), C18O.A0c(fbUserSessionImpl.A01));
                        AbstractC22352AkD.A1E(c62112rgA0A, null);
                        c62112rgA0A.Beo();
                    }
                    C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
                    Context contextA00 = C41681s6.A00(c41681s6A0L);
                    C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 66203);
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        C48707NLu c48707NLu = (C48707NLu) C1C7.A02(null, fbUserSession2, 132479);
                        C271918d c271918dA00 = C271918d.A00(68082);
                        c48707NLu.A04(contextA00, CLQ.A07);
                        int iA03 = AbstractC22359AkK.A0T().A03(COA.A0T, AbstractC22354AkF.A0j(c271918dA0J));
                        if (A1A(this) != CLQ.A02) {
                            C1tP c1tP = (C1tP) c271918dA00.get();
                            FbUserSession fbUserSession3 = this.A00;
                            if (fbUserSession3 != null) {
                                if (c1tP.A02(fbUserSession3, false) && C18N.A1X(C1CO.A08(), 36320055931912138L)) {
                                    MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0J);
                                    c26uA01 = C26D.A01(c41681s6A0L, null, 0);
                                    C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6A0L, migColorSchemeA0j);
                                    c93934aXA0l.A2c(false);
                                    c93934aXA0l.A2a(false);
                                    C28260DSg.A01(c93934aXA0l, this, 6);
                                    AbstractC22355AkG.A1E(c26uA01, c93934aXA0l);
                                    c24062BZjA06 = C25493BxV.A06(c41681s6A0L);
                                    FbUserSession fbUserSession4 = this.A00;
                                    if (fbUserSession4 != null) {
                                        c24062BZjA06.A01.A05 = fbUserSession4;
                                        c24062BZjA06.A02.set(10);
                                        c24062BZjA06.A01.A0F = contextA00.getString(2132024399);
                                        c24062BZjA06.A02.set(14);
                                        c24062BZjA06.A01.A0A = contextA00.getString(2132024386);
                                        c24062BZjA06.A02.set(7);
                                        c24062BZjA06.A01.A0B = contextA00.getString(2132024388);
                                        c24062BZjA06.A02.set(8);
                                        c24062BZjA06.A01.A0C = contextA00.getString(2132024390);
                                        c24062BZjA06.A02.set(9);
                                        c24062BZjA06.A01.A07 = contextA00.getString(2132024380);
                                        c24062BZjA06.A02.set(1);
                                        c24062BZjA06.A01.A08 = contextA00.getString(2132024382);
                                        c24062BZjA06.A02.set(2);
                                        int iA06 = C24062BZj.A06(contextA00, c45761zkA0O, c24062BZjA06, 2132024384, iA03);
                                        c24062BZjA06.A02.set(5);
                                        c24062BZjA06.A01.A03 = c45761zkA0O.A0A(EnumC34131dQ.A3A, contextA00.getColor(iA06));
                                        c24062BZjA06.A02.set(6);
                                        c24062BZjA06.A01.A0D = contextA00.getString(2132024395);
                                        String string = contextA00.getString(2132024397);
                                        C25493BxV c25493BxV = c24062BZjA06.A01;
                                        c25493BxV.A0E = string;
                                        BitSet bitSet = c24062BZjA06.A02;
                                        bitSet.set(13);
                                        c25493BxV.A04 = DFJ.A01(c41681s6A0L, c48707NLu, this, 27);
                                        bitSet.set(12);
                                        c25493BxV.A06 = migColorSchemeA0j;
                                        bitSet.set(0);
                                        c26uA01.A2O(c24062BZjA06);
                                        setContentView(LithoView.A01(this, c26uA01.A00));
                                        return;
                                    }
                                }
                            }
                        }
                        MigColorScheme migColorSchemeA0j2 = AbstractC22354AkF.A0j(c271918dA0J);
                        c26uA01 = C26D.A01(c41681s6A0L, null, 0);
                        C93934aX c93934aXA0l2 = AbstractC22354AkF.A0l(c41681s6A0L, migColorSchemeA0j2);
                        c93934aXA0l2.A2c(false);
                        c93934aXA0l2.A2a(false);
                        C28260DSg.A01(c93934aXA0l2, this, 5);
                        AbstractC22355AkG.A1E(c26uA01, c93934aXA0l2);
                        c24062BZjA06 = C25493BxV.A06(c41681s6A0L);
                        FbUserSession fbUserSession5 = this.A00;
                        if (fbUserSession5 != null) {
                            c24062BZjA06.A01.A05 = fbUserSession5;
                            c24062BZjA06.A02.set(10);
                            c24062BZjA06.A01.A0F = contextA00.getString(2132024398);
                            c24062BZjA06.A02.set(14);
                            c24062BZjA06.A01.A0A = contextA00.getString(2132024385);
                            c24062BZjA06.A02.set(7);
                            c24062BZjA06.A01.A0B = contextA00.getString(2132024387);
                            c24062BZjA06.A02.set(8);
                            c24062BZjA06.A01.A0C = contextA00.getString(2132024389);
                            c24062BZjA06.A02.set(9);
                            c24062BZjA06.A01.A07 = contextA00.getString(2132024379);
                            c24062BZjA06.A02.set(1);
                            c24062BZjA06.A01.A08 = contextA00.getString(2132024381);
                            c24062BZjA06.A02.set(2);
                            int iA062 = C24062BZj.A06(contextA00, c45761zkA0O, c24062BZjA06, 2132024383, iA03);
                            c24062BZjA06.A02.set(5);
                            c24062BZjA06.A01.A03 = c45761zkA0O.A0A(EnumC34131dQ.A3A, contextA00.getColor(iA062));
                            c24062BZjA06.A02.set(6);
                            c24062BZjA06.A01.A0D = contextA00.getString(2132024394);
                            String string2 = contextA00.getString(2132024396);
                            C25493BxV c25493BxV2 = c24062BZjA06.A01;
                            c25493BxV2.A0E = string2;
                            BitSet bitSet2 = c24062BZjA06.A02;
                            bitSet2.set(13);
                            c25493BxV2.A04 = DFJ.A01(c41681s6A0L, c48707NLu, this, 26);
                            bitSet2.set(12);
                            c25493BxV2.A06 = migColorSchemeA0j2;
                            bitSet2.set(0);
                            c26uA01.A2O(c24062BZjA06);
                            setContentView(LithoView.A01(this, c26uA01.A00));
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
