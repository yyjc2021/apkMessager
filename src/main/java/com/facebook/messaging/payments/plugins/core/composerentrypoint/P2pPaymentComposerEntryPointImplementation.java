package com.facebook.messaging.payments.plugins.core.composerentrypoint;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC09130Jc;
import p000X.AbstractC112195Nk;
import p000X.AbstractC47510MjW;
import p000X.AbstractC76793hO;
import p000X.AbstractC90794Lp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C114775aW;
import p000X.C136646ar;
import p000X.C136746b2;
import p000X.C180058dK;
import p000X.C180148dZ;
import p000X.C180158da;
import p000X.C182898j8;
import p000X.C18M;
import p000X.C18N;
import p000X.C1A9;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28231Dh;
import p000X.C29931Lm;
import p000X.C2P5;
import p000X.C2TH;
import p000X.C3KK;
import p000X.C45074LNr;
import p000X.C45903Lm9;
import p000X.C6UO;
import p000X.C6WD;
import p000X.EBB;
import p000X.EnumC179928d3;
import p000X.EnumC34131dQ;
import p000X.EnumC84673wg;
import p000X.InterfaceC88924Cq;
import p000X.LBE;
import p000X.LBG;
import p000X.LBH;
import p000X.LBI;
import p000X.LBJ;
import p000X.MLA;
import p000X.MZp;

/* loaded from: classes5.dex */
public final class P2pPaymentComposerEntryPointImplementation {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;

    public P2pPaymentComposerEntryPointImplementation(Context context) {
        C24750yX.A0G(context, 1);
        this.A07 = context;
        this.A01 = C273518x.A00(98397);
        this.A00 = C273318u.A01(context, 65746);
        this.A04 = C273518x.A00(68226);
        this.A05 = C273518x.A00(49324);
        this.A03 = C273318u.A00(68409);
        this.A02 = C273318u.A00(82067);
        C272118f.A01(131141);
        this.A06 = C273518x.A00(99259);
    }

    private final void A00(Context context, FbUserSession fbUserSession, C136746b2 c136746b2, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary, Integer num, Object obj) {
        if (enumC179928d3 == EnumC179928d3.A04 && C18N.A1X((InterfaceC88924Cq) C273418w.A0D(((C182898j8) C273418w.A0D(this.A03)).A00), 36312651408807282L)) {
            C6UO c6uo = (C6UO) C273418w.A0D(this.A05);
            MZp mZpA04 = C45074LNr.A04("custom");
            mZpA04.A05("p2p_composer_drawer_click");
            mZpA04.A01(MLA.A0a);
            c6uo.A06(mZpA04);
        }
        if (C136646ar.A0e(c136746b2.A00)) {
            return;
        }
        C6WD c6wd = (C6WD) C273418w.A0D(this.A00);
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        CurrencyAmount currencyAmount = new CurrencyAmount("USD", AbstractC47510MjW.A00);
        LBG lbg = LBG.A0N;
        LBH lbh = LBH.A0K;
        if (!C24750yX.areEqual(lbh.mValue, obj)) {
            lbh = LBH.A09;
        }
        c6wd.A02(context, fbUserSession, threadKey, threadSummary, currencyAmount, lbg, lbh, num);
    }

    public final C180058dK A01(Context context, FbUserSession fbUserSession, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary) {
        EnumC34131dQ enumC34131dQA01;
        AbstractC93764aE.A13(context, fbUserSession, threadKey);
        C24750yX.A0G(enumC179928d3, 4);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 66586);
        EnumC179928d3 enumC179928d32 = EnumC179928d3.A02;
        if (enumC179928d3 == enumC179928d32) {
            C24750yX.A0C(((C180148dZ) c29931LmA0L.get()).A00(threadKey, threadSummary));
        }
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 66586);
        if (enumC179928d3 == enumC179928d32) {
            C180148dZ c180148dZ = (C180148dZ) c29931Lm.get();
            c180148dZ.A00(threadKey, threadSummary);
            C180158da c180158da = c180148dZ.A02;
            C45903Lm9 c45903Lm9 = c180158da.A00;
            enumC34131dQA01 = C3KK.A01((c45903Lm9 == null || c45903Lm9.A0t(1108728155) == null) ? null : c180158da.A00.A0t(1108728155));
            C24750yX.A0C(enumC34131dQA01);
        } else {
            enumC34131dQA01 = EnumC34131dQ.A2T;
        }
        C2P5.A05(threadKey, threadSummary);
        String string = enumC179928d3 == enumC179928d32 ? context.getString(2132020557) : context.getResources().getString(2132029952);
        C24750yX.A0C(string);
        return new C180058dK(null, enumC34131dQA01, EnumC84673wg.A06, null, null, string, "payment", false, false, false);
    }

    public final void A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, C136746b2 c136746b2, EBB ebb, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary) {
        Integer numA00;
        AbstractC93764aE.A13(context, fbUserSession, threadKey);
        C24750yX.A0G(c136746b2, 4);
        AbstractC93764aE.A14(ebb, enumC179928d3, c0x0);
        ((C114775aW) C273418w.A0D(this.A04)).A0C(AbstractC76793hO.A00(430));
        if (((AbstractC90794Lp) C273418w.A0D(this.A01)).A0R()) {
            ebb.ADI(enumC179928d3 == EnumC179928d3.A02 ? C0RG.A1G : C0RG.A15, null, C18M.A00(98));
            return;
        }
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 66586);
        if (enumC179928d3 == EnumC179928d3.A02) {
            numA00 = ((C180148dZ) c29931LmA0L.get()).A00(threadKey, threadSummary);
            C24750yX.A0C(numA00);
        } else {
            numA00 = C0RG.A00;
        }
        A00(context, fbUserSession, c136746b2, enumC179928d3, threadKey, threadSummary, numA00, null);
    }

    public final void A03(Context context, FbUserSession fbUserSession, EBB ebb, EnumC179928d3 enumC179928d3, ThreadKey threadKey) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(enumC179928d3, 4);
        C24750yX.A0G(ebb, 5);
        if (enumC179928d3 == EnumC179928d3.A02) {
            C28231Dh.A01(context, 66622);
            C27791Ba.A00(context, 66622);
            C273418w.A0G(this.A02);
        }
    }

    public final void A04(FbUserSession fbUserSession, EnumC179928d3 enumC179928d3) {
        C24750yX.A0I(enumC179928d3, fbUserSession);
        if (enumC179928d3 == EnumC179928d3.A04 && C18N.A1X((InterfaceC88924Cq) C273418w.A0D(((C182898j8) C273418w.A0D(this.A03)).A00), 36312651408807282L)) {
            C0M4 c0m4 = this.A05.A00;
            C6UO c6uo = (C6UO) c0m4.get();
            LBJ lbj = LBJ.A01;
            c6uo.A02(fbUserSession, LBH.A01, LBI.SEND_OR_REQUEST, lbj);
            C6UO c6uo2 = (C6UO) c0m4.get();
            MZp mZpA04 = C45074LNr.A04("custom");
            mZpA04.A05("p2p_composer_drawer_impression");
            mZpA04.A01(MLA.A0a);
            c6uo2.A06(mZpA04);
        }
    }

    public final boolean A05(Context context, FbUserSession fbUserSession, C136746b2 c136746b2, EBB ebb, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities, Integer num, Object obj) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0j(1, fbUserSession, threadKey, enumC179928d3);
        AbstractC93764aE.A14(c136746b2, ebb, capabilities);
        if (num != (enumC179928d3 == EnumC179928d3.A02 ? C0RG.A1G : C0RG.A15)) {
            return false;
        }
        ((AbstractC90794Lp) C273418w.A0D(this.A01)).A0N(null, "upgrade_to_paid_from_payments", null);
        Integer numA00 = num == C0RG.A1G ? ((C180148dZ) AbstractC93734aB.A0L(fbUserSession, 66586).get()).A00(threadKey, threadSummary) : C0RG.A00;
        C24750yX.A0F(numA00);
        A00(context, fbUserSession, c136746b2, enumC179928d3, threadKey, threadSummary, numA00, obj);
        return true;
    }

    public final boolean A06(FbUserSession fbUserSession, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(enumC179928d3, 2);
        C24750yX.A0G(capabilities, 3);
        C24750yX.A0G(fbUserSession, 5);
        boolean z = false;
        if (C2TH.A04(threadSummary)) {
            return false;
        }
        if (enumC179928d3 == EnumC179928d3.A02) {
            C180148dZ c180148dZ = (C180148dZ) C1C7.A02(null, fbUserSession, 66586);
            this.A06.A00.get();
            if (!AbstractC112195Nk.A00(fbUserSession).Ac4(54324687687778355L) && c180148dZ.A00(threadKey, threadSummary) != C0RG.A00) {
                return true;
            }
        } else {
            if (((C1A9) C272118f.A01(66220)).A06(8, false) && capabilities.A00(0)) {
                z = true;
            }
            C272118f.A01(32774);
            String strValueOf = String.valueOf(AbstractC09130Jc.A00());
            if (z) {
                C6UO c6uo = (C6UO) C272118f.A01(49324);
                LBJ lbj = LBJ.A01;
                c6uo.A03(fbUserSession, LBE.A00(LBG.A0N), LBI.SEND_OR_REQUEST, lbj, strValueOf);
            }
        }
        return z;
    }
}
