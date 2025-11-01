package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;

/* renamed from: X.Itf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39710Itf extends C4KO {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public AnonymousClass473 A0A;
    public AbstractC90454Kb A0B;
    public FxCalAccountLinkageInfo A0C;
    public String A0D;
    public String A0E;
    public FxCalAccountLinkageInfoForSwitcher A0F;

    @Override // p000X.C4KO
    public double A08() {
        return AbstractC36437HSs.A00(SystemClock.uptimeMillis() - AbstractC18730mj.A00());
    }

    @Override // p000X.C4KO
    public LinkedHashMap A09() {
        return C05A.A07(C18N.A17("mc_shouldDeferMsysInitialReadUntilSyncComplete", String.valueOf(((C4MQ) C273418w.A0D(((C41568Jjk) C273418w.A0D(this.A06)).A00)).Ac4(18306391862297413L))), C18N.A17("mc_shouldBlockSwitcherOpenForLinkageGraphQL", "false"), C18N.A17("mc_shouldRefreshLinkageCacheOnFirstSwitcherOpenForRtdd", String.valueOf(((C4MQ) C273418w.A0D(((JL3) C273418w.A0D(this.A02)).A00)).Ac4(18306391861379895L))), C18N.A17("CacheDataSource", this.A0C.A02.name()));
    }

    @Override // p000X.C4KO
    public AbstractC90454Kb A0E() {
        return this.A0B;
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfo A0F() {
        return this.A0C;
    }

    @Override // p000X.C4KO
    public String A0G() {
        return "fb_android_linking_cache_fx_internal";
    }

    @Override // p000X.C4KO
    public /* bridge */ /* synthetic */ HTC A0L() {
        return (HTC) C273418w.A0D(this.A01);
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfoForSwitcher A0M() {
        return this.A0F;
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfoForSwitcher A0N() {
        FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcherA01;
        String strBGH;
        C273418w.A0G(this.A06);
        try {
            if (C41568Jjk.A00()) {
                fxCalAccountLinkageInfoForSwitcherA01 = AbstractC48472N6m.A01(AbstractC99654l4.A00(this.A0A, this.A0E, ""));
                if (fxCalAccountLinkageInfoForSwitcherA01 == null) {
                    C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
                    return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                }
            } else {
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FSK) C273418w.A0D(this.A05)).A00;
                String str = "";
                if (!fbUserSessionImpl.A04) {
                    String str2 = fbUserSessionImpl.A00;
                    if (!C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT) && (strBGH = C18P.A0W().BGH(C18O.A0K(((C29051Hk) C272118f.A01(131079)).A04(AbstractC28041Cc.A0B, "fxcal/fx_cal_account_center_info/switcher_badging/"), str2))) != null) {
                        str = strBGH;
                    }
                }
                fxCalAccountLinkageInfoForSwitcherA01 = AbstractC48472N6m.A01(str);
                if (fxCalAccountLinkageInfoForSwitcherA01 == null) {
                    C47R[] c47rArr2 = FxCalAccountLinkageInfoForSwitcher.A03;
                    return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                }
            }
            return fxCalAccountLinkageInfoForSwitcherA01;
        } catch (IOException unused) {
            C47R[] c47rArr3 = FxCalAccountLinkageInfoForSwitcher.A03;
            return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        }
    }

    @Override // p000X.C4KO
    public void A0O() {
        C273418w.A0G(this.A06);
        if (C41568Jjk.A00()) {
            AbstractC99654l4.A04(this.A0D, this.A0A);
        } else {
            C40715JPi c40715JPi = (C40715JPi) C273418w.A0D(this.A04);
            C48c c48cA0A = C273418w.A0A(c40715JPi.A00);
            c48cA0A.Cph(C41569Jjl.A00(c40715JPi));
            c48cA0A.commit();
        }
        synchronized (this.A0C) {
            C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
            this.A0C = FxCalAccountLinkageInfo.Companion.A00();
        }
    }

    @Override // p000X.C4KO
    public void A0P() {
        C273418w.A0G(this.A06);
        if (C41568Jjk.A00()) {
            AbstractC99654l4.A04(this.A0E, this.A0A);
        } else {
            C273418w.A0G(this.A05);
            C48c c48cEdit = C18P.A0W().edit();
            c48cEdit.Cph(((C29051Hk) C272118f.A01(131079)).A04(AbstractC28041Cc.A0B, "fxcal/fx_cal_account_center_info/switcher_badging/"));
            c48cEdit.commit();
        }
        synchronized (this.A0F) {
            C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
            this.A0F = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        }
    }

    @Override // p000X.C4KO
    public void A0Q(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        C2WR c2wr = fxCalAccountLinkageInfo.A02;
        JD0 jd0 = JD0.$redex_init_class;
        int iOrdinal = c2wr.ordinal();
        if (iOrdinal == 5) {
            c2wr = C2WR.A0C;
        } else if (iOrdinal == 3) {
            c2wr = C2WR.A09;
        } else if (iOrdinal == 1) {
            c2wr = C2WR.A05;
        } else if (iOrdinal == 9) {
            c2wr = C2WR.A07;
        }
        String strA01 = AbstractC48469N6j.A01(new FxCalAccountLinkageInfo(fxCalAccountLinkageInfo.A01, c2wr, fxCalAccountLinkageInfo.A00));
        C273418w.A0G(this.A06);
        if (C41568Jjk.A00()) {
            AnonymousClass473 anonymousClass473 = this.A0A;
            String str = this.A0D;
            C24750yX.A0F(strA01);
            AbstractC99654l4.A02(anonymousClass473, str, strA01);
            return;
        }
        C40715JPi c40715JPi = (C40715JPi) C273418w.A0D(this.A04);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0F(strA01);
        C18O.A1K(fbUserSession, 0, strA01);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (fbUserSessionImpl.A04) {
            return;
        }
        String str2 = fbUserSessionImpl.A00;
        C48c c48cA0A = C273418w.A0A(c40715JPi.A00);
        c48cA0A.CkF(C18O.A0K(C41569Jjl.A00(c40715JPi), str2), strA01);
        c48cA0A.commit();
    }

    @Override // p000X.C4KO
    public void A0R(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        this.A0C = fxCalAccountLinkageInfo;
    }

    @Override // p000X.C4KO
    public void A0S(String str, Map map) {
        ECH.A18(this.A03).submit(new KWI(this, str, map));
    }

    @Override // p000X.C4KO
    public void A0T(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        String strA00 = AbstractC48472N6m.A00(fxCalAccountLinkageInfoForSwitcher);
        C24750yX.A0C(strA00);
        C273418w.A0G(this.A06);
        if (C41568Jjk.A00()) {
            AbstractC99654l4.A02(this.A0A, this.A0E, strA00);
            return;
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FSK) C273418w.A0D(this.A05)).A00;
        if (fbUserSessionImpl.A04) {
            return;
        }
        String str = fbUserSessionImpl.A00;
        if (C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_FRONT)) {
            return;
        }
        C48c c48cEdit = C18P.A0W().edit();
        c48cEdit.CkF(C18O.A0K(((C29051Hk) C272118f.A01(131079)).A04(AbstractC28041Cc.A0B, "fxcal/fx_cal_account_center_info/switcher_badging/"), str), strA00);
        c48cEdit.commit();
    }

    @Override // p000X.C4KO
    public void A0U(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        this.A0F = fxCalAccountLinkageInfoForSwitcher;
    }

    public void A0W(CallerContext callerContext) {
        AbstractC90454Kb abstractC90454Kb = this.A0B;
        String strA0G = callerContext.A0G();
        C08540Fu c08540FuA0E = C05A.A0E();
        boolean zA1Z = AbstractC22357AkI.A1Z(c08540FuA0E);
        HashMap mapA0K = AbstractC76803hP.A0K(strA0G);
        mapA0K.putAll(c08540FuA0E);
        AbstractC90454Kb.A01(abstractC90454Kb, "switcher_fetch_attempt", "fb_android_linking_cache_fx_internal", null, mapA0K);
        ((C32918Fen) C273418w.A0D(this.A07)).A00(this.A00, new C37820Hy2(this, callerContext, zA1Z ? 1 : 0));
    }
}
