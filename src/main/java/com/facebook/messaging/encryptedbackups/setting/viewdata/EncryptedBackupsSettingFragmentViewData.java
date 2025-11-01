package com.facebook.messaging.encryptedbackups.setting.viewdata;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26035CPe;
import p000X.AbstractC42831uN;
import p000X.AbstractC62132rj;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass222;
import p000X.AnonymousClass223;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C21n;
import p000X.C22451Alr;
import p000X.C22494AmY;
import p000X.C22K;
import p000X.C23942BRt;
import p000X.C24750yX;
import p000X.C26026COb;
import p000X.C26210CYr;
import p000X.C27;
import p000X.C273418w;
import p000X.C27992DHo;
import p000X.C28;
import p000X.C28106DMc;
import p000X.C28107DMd;
import p000X.C29931Lm;
import p000X.C2A;
import p000X.C34331dm;
import p000X.C41;
import p000X.C43;
import p000X.C44;
import p000X.C463522c;
import p000X.C469324p;
import p000X.C78543ks;
import p000X.CLS;
import p000X.CPT;
import p000X.CZS;
import p000X.EnumC25999CMt;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC89114Dn;
import p000X.THD;
import p000X.TVh;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EncryptedBackupsSettingFragmentViewData {
    public THD A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public EnumC25999CMt A0K;
    public Set A0L;
    public Set A0M;
    public C0K4 A0N;
    public InterfaceC43091uq A0O;
    public InterfaceC17500kW A0P;
    public C0WC A0Q;
    public C0WC A0R;
    public C0WC A0S;
    public C0WF A0T;
    public C0WF A0U;

    /* JADX WARN: Multi-variable type inference failed */
    public static final C23942BRt A00(C26210CYr c26210CYr, EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData) {
        C28 c28;
        C28 c282;
        Long l = c26210CYr.A01;
        if (l != null) {
            String strA0y = AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A0I), C0RG.A0W, l.longValue());
            C27 c27 = new C27();
            c27.A00 = strA0y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28 = c27;
        } else {
            c28 = C28.A00;
        }
        Long l2 = c26210CYr.A00;
        if (l2 != null) {
            String strA0y2 = AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A0I), C0RG.A0W, l2.longValue());
            C27 c272 = new C27();
            c272.A00 = strA0y2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c282 = c272;
        } else {
            c282 = C28.A00;
        }
        return new C23942BRt(c28, c282, C2A.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC89114Dn interfaceC89114Dn, EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData, EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        THD thd;
        if (C22451Alr.A01(45, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(encryptedBackupsSettingFragmentViewData, interfaceC09350Kg, 45);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (!(interfaceC89114Dn instanceof C28107DMd) && !(interfaceC89114Dn instanceof AnonymousClass222)) {
                if (interfaceC89114Dn instanceof C463522c) {
                    Object obj2 = ((C463522c) interfaceC89114Dn).A00;
                    if (obj2 == C21n.A05) {
                        encryptedBackupsSettingFragmentViewData2.A05(new C41(new C26026COb()));
                    } else {
                        C0WC c0wc = encryptedBackupsSettingFragmentViewData2.A0S;
                        if (C24750yX.areEqual(c0wc.getValue(), C44.A00) || C24750yX.areEqual(c0wc.getValue(), C43.A00)) {
                            encryptedBackupsSettingFragmentViewData2.A05(C43.A00);
                            if (encryptedBackupsSettingFragmentViewData2.A0L.contains(obj2)) {
                                C273418w.A0C(encryptedBackupsSettingFragmentViewData2.A0F).markerEnd(679423802, (short) 2);
                            }
                            if (obj2 == C21n.A06 && (thd = encryptedBackupsSettingFragmentViewData2.A00) != null) {
                                thd.A01();
                            }
                        }
                        c22451AlrA00.A01 = encryptedBackupsSettingFragmentViewData2;
                        c22451AlrA00.A00 = 1;
                        if (AbstractC42831uN.A00(c22451AlrA00, new C22494AmY(encryptedBackupsSettingFragmentViewData2, null, 11)) == c0ay) {
                            return c0ay;
                        }
                    }
                } else {
                    if (!(interfaceC89114Dn instanceof C28106DMc)) {
                        throw C18N.A16();
                    }
                    encryptedBackupsSettingFragmentViewData2.A05(new C41(new C26026COb()));
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        encryptedBackupsSettingFragmentViewData2 = (EncryptedBackupsSettingFragmentViewData) c22451AlrA00.A01;
        C0AX.A01(obj);
        AbstractC22357AkI.A0U(encryptedBackupsSettingFragmentViewData2.A0J).A02();
        return C0Es.A00;
    }

    public static final boolean A02(CLS cls, CPT cpt) {
        if (cpt instanceof C469324p) {
            return ((C469324p) cpt).A00.contains(cls);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(CPT cpt, EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData) {
        if (!A02(CLS.A06, cpt)) {
            AnonymousClass223 anonymousClass223A0V = AbstractC22357AkI.A0V(encryptedBackupsSettingFragmentViewData.A08);
            FbUserSession fbUserSession = encryptedBackupsSettingFragmentViewData.A01;
            C24750yX.A0G(fbUserSession, 0);
            if (((C34331dm) C273418w.A0D(anonymousClass223A0V.A00)).A03(fbUserSession, 74)) {
                if (!C18N.A1V(AbstractC62132rj.A03(), anonymousClass223A0V.A06(), 36315726622894177L)) {
                    if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(encryptedBackupsSettingFragmentViewData.A08), 36315726611556369L)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void A04(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 131126);
        CZS czs = (CZS) C273418w.A0D(this.A0B);
        C0WC c0wc = this.A0R;
        czs.A03(!AbstractC22359AkK.A1a(c0wc));
        if (!((CZS) C273418w.A0D(this.A0B)).A04()) {
            ((CZS) C273418w.A0D(this.A0B)).A02();
            C27992DHo.A00(((C22K) c29931LmA0L.get()).A03(C0RG.A15), fbUserSession, this, 24);
        } else if (C18N.A1X(C273418w.A09(this.A09), 36320661522629272L)) {
            ((TVh) C273418w.A0D(this.A0A)).A09(false);
        }
        AbstractC22355AkG.A1W(this.A0R, !AbstractC22359AkK.A1a(c0wc));
    }

    public final void A05(AbstractC26035CPe abstractC26035CPe) {
        C24750yX.A0G(abstractC26035CPe, 0);
        while (!AbstractC22355AkG.A1a(abstractC26035CPe, this.A0S)) {
        }
    }
}
