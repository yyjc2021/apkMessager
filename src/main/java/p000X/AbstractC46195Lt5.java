package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueAutoIdentificationOauthContinueAs;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueNewSSOInstagram;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecAccountSelection;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecPassword;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatch;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSO;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOInstagram;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSmartlock;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lt5 */
/* loaded from: classes9.dex */
public abstract class AbstractC46195Lt5 extends AbstractC44967LEr {
    public static final String __redex_internal_original_name = "AccountLoginBaseLithoFragment";
    public LithoView A00;
    public boolean A01;
    public final InterfaceC44205Ksn A02 = new C48874NcV(this, 1);

    public static AbstractC48665NFq A09(BitSet bitSet, int i) {
        bitSet.set(i);
        return (AbstractC48665NFq) AbstractC272018e.A05(132700);
    }

    /* JADX WARN: Removed duplicated region for block: B:258:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0765  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C1GB A1c(InterfaceC44205Ksn interfaceC44205Ksn, C41681s6 c41681s6) {
        LrY lrYA07;
        ImmutableList immutableListA00;
        String string;
        String str;
        if (this instanceof C46191Lt1) {
            C46191Lt1 c46191Lt1 = (C46191Lt1) this;
            AccountLoginSegueTwoFacAuth accountLoginSegueTwoFacAuth = (AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02;
            String string2 = null;
            if (accountLoginSegueTwoFacAuth.A08) {
                String str2 = accountLoginSegueTwoFacAuth.A06;
                if (str2 == null || (str = accountLoginSegueTwoFacAuth.A05) == null) {
                    str = null;
                } else {
                    string2 = str2;
                }
                string = string2;
                string2 = str;
            } else {
                C47919MqU c47919MqU = c46191Lt1.A02;
                AnonymousClass066.A00(c47919MqU);
                if (((C4MQ) C273418w.A0D(c47919MqU.A01)).Ac4(18299592928075778L)) {
                    string2 = c46191Lt1.getString(2132017855);
                    AccountLoginSegueTwoFacAuth accountLoginSegueTwoFacAuth2 = (AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02;
                    string = accountLoginSegueTwoFacAuth2.A00 != null ? accountLoginSegueTwoFacAuth2.A05 : c46191Lt1.getString(2132017854);
                } else {
                    string = null;
                }
            }
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(c46191Lt1.requireContext(), 66205);
            Ls5 ls5 = new Ls5();
            LrW lrW = new LrW(ls5, c41681s6, 0, 0);
            lrW.A03 = new String[]{"colorScheme", "fbUserSession", "loginStyle", "stateContainer"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            lrW.A02 = bitSetA1D;
            lrW.A01 = ls5;
            lrW.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession = c46191Lt1.A01;
            AnonymousClass066.A00(fbUserSession);
            lrW.A01.A01 = fbUserSession;
            AbstractC48665NFq abstractC48665NFqA09 = A09(lrW.A02, 1);
            Ls5 ls52 = lrW.A01;
            ls52.A04 = abstractC48665NFqA09;
            BitSet bitSet = lrW.A02;
            bitSet.set(2);
            ls52.A07 = string2;
            ls52.A06 = string;
            ls52.A00 = interfaceC44205Ksn;
            ls52.A02 = c46191Lt1.A09;
            ls52.A03 = c46191Lt1.A0A;
            bitSet.set(3);
            ls52.A05 = migColorScheme;
            bitSet.set(0);
            AbstractC88894Cm.A02(bitSet, lrW.A03);
            lrW.A0D();
            return lrW.A01;
        }
        if (this instanceof C46183Lst) {
            C46183Lst c46183Lst = (C46183Lst) this;
            C46146LsH c46146LsH = new C46146LsH();
            LrQ lrQ = new LrQ(c46146LsH, c41681s6, 0, 0);
            lrQ.A03 = new String[]{"authCredentialCheckResult", "fbUserSession", "listener", "migColorScheme"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
            lrQ.A02 = bitSetA1D2;
            lrQ.A01 = c46146LsH;
            lrQ.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession2 = c46183Lst.A00;
            AnonymousClass066.A00(fbUserSession2);
            C46146LsH c46146LsH2 = lrQ.A01;
            c46146LsH2.A01 = fbUserSession2;
            BitSet bitSet2 = lrQ.A02;
            bitSet2.set(1);
            c46146LsH2.A00 = ((AccountLoginSegueSmartlock) ((AbstractC44967LEr) c46183Lst).A02).A01;
            bitSet2.set(0);
            MigColorScheme migColorSchemeA0v = ECF.A0v(c46183Lst.A03);
            C46146LsH c46146LsH3 = lrQ.A01;
            c46146LsH3.A03 = migColorSchemeA0v;
            BitSet bitSet3 = lrQ.A02;
            bitSet3.set(3);
            c46146LsH3.A02 = c46183Lst.A06;
            bitSet3.set(2);
            AbstractC88894Cm.A02(bitSet3, lrQ.A03);
            lrQ.A0D();
            return lrQ.A01;
        }
        if (this instanceof C46184Lsu) {
            C46184Lsu c46184Lsu = (C46184Lsu) this;
            UserTypeResult userTypeResult = ((InstagramUserInfo) ((AccountLoginSegueSSOInstagram) ((AbstractC44967LEr) c46184Lsu).A02).A01).A00;
            String str3 = userTypeResult.A03;
            EnumC46555MFg enumC46555MFg = "messenger_only".equals(userTypeResult.A01) ? EnumC46555MFg.MESSENGER : EnumC46555MFg.FACEBOOK;
            LrY lrYA072 = C46158LsT.A07(c41681s6);
            FbUserSession fbUserSession3 = c46184Lsu.A00;
            AnonymousClass066.A00(fbUserSession3);
            lrYA072.A01.A01 = fbUserSession3;
            AbstractC48665NFq abstractC48665NFqA092 = A09(lrYA072.A02, 1);
            C46158LsT c46158LsT = lrYA072.A01;
            c46158LsT.A04 = abstractC48665NFqA092;
            lrYA072.A02.set(2);
            c46158LsT.A06 = str3;
            c46158LsT.A03 = enumC46555MFg;
            c46158LsT.A02 = c46184Lsu.A05;
            lrYA072.A01.A05 = ECF.A0v(c46184Lsu.A04);
            BitSet bitSet4 = lrYA072.A02;
            bitSet4.set(0);
            AbstractC88894Cm.A02(bitSet4, lrYA072.A03);
            lrYA072.A0D();
            return lrYA072.A01;
        }
        if (this instanceof C46188Lsy) {
            C46188Lsy c46188Lsy = (C46188Lsy) this;
            FbUserSession fbUserSessionA09 = ECJ.A09(c46188Lsy);
            Ls3 ls3 = new Ls3();
            LrO lrO = new LrO(ls3, c41681s6, 0, 0);
            lrO.A03 = new String[]{"accountLoginSSOComponentSpecListener", "accountModelList", "fbUserSession", "migColorScheme"};
            BitSet bitSetA1D3 = AbstractC93734aB.A1D(4);
            lrO.A02 = bitSetA1D3;
            lrO.A01 = ls3;
            lrO.A00 = c41681s6;
            bitSetA1D3.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ls3.A00 = fbUserSessionA09;
            bitSetA1D3.set(2);
            ls3.A03 = ((AccountLoginSegueSSO) ((AbstractC44967LEr) c46188Lsy).A02).A06;
            bitSetA1D3.set(1);
            MigColorScheme migColorSchemeA0v2 = ECF.A0v(c46188Lsy.A05);
            Ls3 ls32 = lrO.A01;
            ls32.A02 = migColorSchemeA0v2;
            BitSet bitSet5 = lrO.A02;
            bitSet5.set(3);
            ls32.A01 = c46188Lsy.A08;
            bitSet5.set(0);
            AbstractC88894Cm.A02(bitSet5, lrO.A03);
            lrO.A0D();
            return lrO.A01;
        }
        if (this instanceof C46190Lt0) {
            C46190Lt0 c46190Lt0 = (C46190Lt0) this;
            C48026MsJ c48026MsJ = c46190Lt0.A0A;
            AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02;
            c48026MsJ.A02.A00 = accountLoginSegueRegSoftMatchLogin.A08;
            c48026MsJ.A00 = accountLoginSegueRegSoftMatchLogin.A0B;
            Ls9 ls9 = new Ls9();
            LrV lrV = new LrV(ls9, c41681s6, 0, 0);
            lrV.A03 = new String[]{"colorScheme", "fbUserSession", "hasPasswordValidationError", "lastValidationError", "loginStyle", "recoveredAccount", "showSavePasswordOption", "stateContainer"};
            BitSet bitSetA1D4 = AbstractC93734aB.A1D(8);
            lrV.A02 = bitSetA1D4;
            lrV.A01 = ls9;
            lrV.A00 = c41681s6;
            bitSetA1D4.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession4 = c46190Lt0.A00;
            AnonymousClass066.A00(fbUserSession4);
            lrV.A01.A01 = fbUserSession4;
            lrV.A02.set(1);
            lrV.A01.A06 = ECF.A0v(c46190Lt0.A08);
            AbstractC48665NFq abstractC48665NFqA093 = A09(lrV.A02, 0);
            Ls9 ls92 = lrV.A01;
            ls92.A04 = abstractC48665NFqA093;
            BitSet bitSet6 = lrV.A02;
            bitSet6.set(4);
            ls92.A00 = interfaceC44205Ksn;
            bitSet6.set(6);
            ls92.A05 = ((AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02).A01;
            bitSet6.set(5);
            ls92.A02 = c46190Lt0.A09;
            ls92.A03 = c48026MsJ;
            bitSet6.set(7);
            ls92.A07 = c46190Lt0.A03;
            bitSet6.set(3);
            ls92.A08 = c46190Lt0.A04;
            bitSet6.set(2);
            AbstractC88894Cm.A05(bitSet6, lrV.A03, 8);
            lrV.A0D();
            return lrV.A01;
        }
        if (this instanceof C46189Lsz) {
            C46189Lsz c46189Lsz = (C46189Lsz) this;
            if (((AccountLoginSegueRegSoftMatch) ((AbstractC44967LEr) c46189Lsz).A02).A09() == null) {
                return new C479929i();
            }
            C46148LsJ c46148LsJ = new C46148LsJ();
            LrU lrU = new LrU(c46148LsJ, c41681s6, 0, 0);
            lrU.A03 = new String[]{"colorScheme", "fbUserSession", "loginStyle", "recoveredAccount"};
            BitSet bitSetA1D5 = AbstractC93734aB.A1D(4);
            lrU.A02 = bitSetA1D5;
            lrU.A01 = c46148LsJ;
            lrU.A00 = c41681s6;
            bitSetA1D5.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession5 = c46189Lsz.A00;
            AnonymousClass066.A00(fbUserSession5);
            lrU.A01.A01 = fbUserSession5;
            lrU.A02.set(1);
            lrU.A01.A05 = ECF.A0v(c46189Lsz.A02);
            lrU.A02.set(0);
            RecoveredAccount recoveredAccountA09 = ((AccountLoginSegueRegSoftMatch) ((AbstractC44967LEr) c46189Lsz).A02).A09();
            C46148LsJ c46148LsJ2 = lrU.A01;
            c46148LsJ2.A04 = recoveredAccountA09;
            lrU.A02.set(3);
            c46148LsJ2.A00 = interfaceC44205Ksn;
            c46148LsJ2.A02 = c46189Lsz.A03;
            lrU.A01.A03 = (AbstractC48665NFq) AbstractC272018e.A05(132700);
            BitSet bitSet7 = lrU.A02;
            bitSet7.set(2);
            AbstractC88894Cm.A02(bitSet7, lrU.A03);
            lrU.A0D();
            return lrU.A01;
        }
        if (this instanceof C46207LtH) {
            C46207LtH c46207LtH = (C46207LtH) this;
            AccountCandidateModel accountCandidateModel = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46207LtH).A02).A02;
            c46207LtH.A00 = accountCandidateModel;
            AnonymousClass066.A00(accountCandidateModel);
            c46207LtH.A00.A03();
            FbUserSession fbUserSessionA092 = ECJ.A09(c46207LtH);
            C46150LsL c46150LsL = new C46150LsL();
            LrS lrS = new LrS(c46150LsL, c41681s6, 0, 0);
            lrS.A03 = new String[]{"colorScheme", "contactPoints", "fbUserSession", "listener", "loginStyle", "name", "profilePictureUri", "stateContainer"};
            BitSet bitSetA1D6 = AbstractC93734aB.A1D(8);
            lrS.A02 = bitSetA1D6;
            lrS.A01 = c46150LsL;
            lrS.A00 = c41681s6;
            bitSetA1D6.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46150LsL.A02 = fbUserSessionA092;
            bitSetA1D6.set(2);
            lrS.A01.A06 = ECF.A0v(c46207LtH.A04);
            AbstractC48665NFq abstractC48665NFqA094 = A09(lrS.A02, 0);
            C46150LsL c46150LsL2 = lrS.A01;
            c46150LsL2.A05 = abstractC48665NFqA094;
            BitSet bitSet8 = lrS.A02;
            bitSet8.set(4);
            c46150LsL2.A01 = interfaceC44205Ksn;
            c46150LsL2.A03 = c46207LtH.A08;
            bitSet8.set(3);
            c46150LsL2.A04 = c46207LtH.A09;
            bitSet8.set(7);
            AccountLoginSegueRecBaseData accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46207LtH).A02;
            AnonymousClass066.A00(accountLoginSegueRecBaseData.A02);
            ImmutableList immutableListA0S = AbstractC44813L6s.A0S(accountLoginSegueRecBaseData.A02.A00);
            C46150LsL c46150LsL3 = lrS.A01;
            c46150LsL3.A07 = immutableListA0S;
            BitSet bitSet9 = lrS.A02;
            bitSet9.set(1);
            AccountCandidateModel accountCandidateModel2 = c46207LtH.A00;
            c46150LsL3.A08 = accountCandidateModel2.firstName;
            bitSet9.set(5);
            c46150LsL3.A09 = accountCandidateModel2.profilePictureUri;
            bitSet9.set(6);
            c46150LsL3.A00 = accountCandidateModel2.passwordResetNonceLength;
            AbstractC88894Cm.A05(bitSet9, lrS.A03, 8);
            lrS.A0D();
            return lrS.A01;
        }
        if (this instanceof C46206LtG) {
            C46206LtG c46206LtG = (C46206LtG) this;
            AccountCandidateModel accountCandidateModel3 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG).A02).A02;
            if (accountCandidateModel3 == null) {
                return AbstractC44814L6t.A0N(c41681s6).A00;
            }
            String str4 = accountCandidateModel3.f3498id;
            AnonymousClass066.A00(c46206LtG.A00);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "initiate_viewed");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("crypted_id", str4);
                c62112rgA0A.Beo();
            }
            ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG).A02).A02.A03();
            C46156LsR c46156LsR = new C46156LsR();
            LrM lrM = new LrM(c46156LsR, c41681s6, 0, 0);
            lrM.A03 = new String[]{"fbUserSession", "loginStyle", "model"};
            BitSet bitSetA1D7 = AbstractC93734aB.A1D(3);
            lrM.A02 = bitSetA1D7;
            lrM.A01 = c46156LsR;
            lrM.A00 = c41681s6;
            bitSetA1D7.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession6 = c46206LtG.A00;
            AnonymousClass066.A00(fbUserSession6);
            lrM.A01.A02 = fbUserSession6;
            AbstractC48665NFq abstractC48665NFqA095 = A09(lrM.A02, 0);
            C46156LsR c46156LsR2 = lrM.A01;
            c46156LsR2.A04 = abstractC48665NFqA095;
            BitSet bitSet10 = lrM.A02;
            bitSet10.set(1);
            c46156LsR2.A00 = interfaceC44205Ksn;
            c46156LsR2.A01 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG).A02).A02;
            bitSet10.set(2);
            c46156LsR2.A03 = c46206LtG.A02;
            AbstractC88894Cm.A05(bitSet10, lrM.A03, 3);
            lrM.A0D();
            return lrM.A01;
        }
        if (this instanceof C46203LtD) {
            C46203LtD c46203LtD = (C46203LtD) this;
            Ls4 ls4 = new Ls4();
            LrL lrL = new LrL(ls4, c41681s6, 0, 0);
            lrL.A03 = new String[]{"fbUserSession", "listEventsController", "listItems", "loginStyle"};
            BitSet bitSetA1D8 = AbstractC93734aB.A1D(4);
            lrL.A02 = bitSetA1D8;
            lrL.A01 = ls4;
            lrL.A00 = c41681s6;
            bitSetA1D8.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession7 = c46203LtD.A01;
            AnonymousClass066.A00(fbUserSession7);
            lrL.A01.A00 = fbUserSession7;
            lrL.A01.A03 = A09(lrL.A02, 0);
            lrL.A02.set(3);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator<E> it = ImmutableList.copyOf((Collection) ((AccountLoginSegueRecAccountSelection) ((AbstractC44967LEr) c46203LtD).A02).A00).iterator();
            while (it.hasNext()) {
                AccountCandidateModel accountCandidateModel4 = (AccountCandidateModel) it.next();
                arrayListA0t2.add(accountCandidateModel4.name);
                C22959AuW c22959AuW = new C22959AuW(6, c46203LtD, accountCandidateModel4, arrayListA0t2);
                C1083656w c1083656w = new C1083656w();
                c1083656w.A03 = new C109815Cy(new PicSquare(ImmutableList.m411of((Object) new PicSquareUrlWithSize(100, accountCandidateModel4.profilePictureUri))), "", 0);
                c1083656w.A08(accountCandidateModel4.name);
                c1083656w.A07(accountCandidateModel4.networkName);
                c1083656w.A01();
                c1083656w.A04 = c22959AuW;
                arrayListA0t.add(c1083656w.A00());
            }
            int size = arrayListA0t2.size();
            HashMap mapA0w = AnonymousClass001.A0w();
            NHM.A02(C0RG.A00, mapA0w, size);
            mapA0w.put(NHM.A00(C0RG.A15), TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t2));
            NPK npkA0J = AbstractC44810L6p.A0J(c46203LtD.A02);
            AnonymousClass066.A00(c46203LtD.A01);
            npkA0J.A0O(EnumC46611MHt.A2V, mapA0w);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            Ls4 ls42 = lrL.A01;
            ls42.A04 = immutableListCopyOf;
            BitSet bitSet11 = lrL.A02;
            bitSet11.set(2);
            ls42.A01 = c46203LtD.A05;
            bitSet11.set(1);
            ls42.A02 = c46203LtD.A06;
            AbstractC88894Cm.A05(bitSet11, lrL.A03, 4);
            lrL.A0D();
            return lrL.A01;
        }
        if (this instanceof C46205LtF) {
            C46205LtF c46205LtF = (C46205LtF) this;
            C46155LsQ c46155LsQ = new C46155LsQ();
            LrK lrK = new LrK(c46155LsQ, c41681s6, 0, 0);
            lrK.A03 = new String[]{"fbUserSession", "loginStyle"};
            BitSet bitSetA1D9 = AbstractC93734aB.A1D(2);
            lrK.A02 = bitSetA1D9;
            lrK.A01 = c46155LsQ;
            lrK.A00 = c41681s6;
            bitSetA1D9.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession8 = c46205LtF.A00;
            AnonymousClass066.A00(fbUserSession8);
            lrK.A01.A01 = fbUserSession8;
            AbstractC48665NFq abstractC48665NFqA096 = A09(lrK.A02, 0);
            C46155LsQ c46155LsQ2 = lrK.A01;
            c46155LsQ2.A03 = abstractC48665NFqA096;
            BitSet bitSet12 = lrK.A02;
            bitSet12.set(1);
            c46155LsQ2.A00 = interfaceC44205Ksn;
            c46155LsQ2.A02 = c46205LtF.A02;
            AbstractC88894Cm.A00(bitSet12, lrK.A03);
            lrK.A0D();
            return lrK.A01;
        }
        if (this instanceof LtJ) {
            LtJ ltJ = (LtJ) this;
            C47736MnL c47736MnL = ltJ.A0C;
            AccountLoginSegueRecBaseData accountLoginSegueRecBaseData2 = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02;
            RecoveredAccount recoveredAccount = accountLoginSegueRecBaseData2.A04;
            String str5 = recoveredAccount != null ? recoveredAccount.A03 : accountLoginSegueRecBaseData2.A06;
            C47743MnS c47743MnS = c47736MnL.A00;
            if (str5 != null) {
                c47743MnS.A00 = str5;
            }
            LsA lsA = new LsA();
            LrJ lrJ = new LrJ(lsA, c41681s6, 0, 0);
            lrJ.A03 = new String[]{"colorScheme", "fbUserSession", "hasValidationError", "headerNumber", "lastValidationError", "loginStyle", "searchFieldEnabled", "stateContainer"};
            BitSet bitSetA1D10 = AbstractC93734aB.A1D(8);
            lrJ.A02 = bitSetA1D10;
            lrJ.A01 = lsA;
            lrJ.A00 = c41681s6;
            bitSetA1D10.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession9 = ltJ.A01;
            AnonymousClass066.A00(fbUserSession9);
            lrJ.A01.A01 = fbUserSession9;
            lrJ.A02.set(1);
            MigColorScheme migColorSchemeA0v3 = ECF.A0v(ltJ.A08);
            LsA lsA2 = lrJ.A01;
            lsA2.A05 = migColorSchemeA0v3;
            BitSet bitSet13 = lrJ.A02;
            bitSet13.set(0);
            lsA2.A03 = c47736MnL;
            AbstractC48665NFq abstractC48665NFqA097 = A09(bitSet13, 7);
            LsA lsA3 = lrJ.A01;
            lsA3.A04 = abstractC48665NFqA097;
            BitSet bitSet14 = lrJ.A02;
            bitSet14.set(5);
            lsA3.A00 = interfaceC44205Ksn;
            lsA3.A08 = ltJ.A05;
            bitSet14.set(2);
            lsA3.A07 = ltJ.A04;
            bitSet14.set(4);
            lsA3.A09 = AnonymousClass001.A1T(((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02).A04);
            bitSet14.set(6);
            lsA3.A06 = "";
            bitSet14.set(3);
            lsA3.A02 = ltJ.A0A;
            AbstractC88894Cm.A05(bitSet14, lrJ.A03, 8);
            lrJ.A0D();
            return lrJ.A01;
        }
        if (this instanceof LtI) {
            LtI ltI = (LtI) this;
            AccountCandidateModel accountCandidateModel5 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltI).A02).A02;
            ltI.A01 = accountCandidateModel5;
            AnonymousClass066.A00(accountCandidateModel5);
            ltI.A01.A03();
            Ls6 ls6 = new Ls6();
            LrR lrR = new LrR(ls6, c41681s6, 0, 0);
            lrR.A03 = new String[]{"colorScheme", "contactPoint", "fbUserSession", "loginStyle", "name", "stateContainer"};
            BitSet bitSetA1D11 = AbstractC93734aB.A1D(6);
            lrR.A02 = bitSetA1D11;
            lrR.A01 = ls6;
            lrR.A00 = c41681s6;
            bitSetA1D11.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession10 = ltI.A02;
            AnonymousClass066.A00(fbUserSession10);
            lrR.A01.A04 = fbUserSession10;
            AbstractC48665NFq abstractC48665NFqA098 = A09(lrR.A02, 2);
            Ls6 ls62 = lrR.A01;
            ls62.A07 = abstractC48665NFqA098;
            BitSet bitSet15 = lrR.A02;
            bitSet15.set(3);
            ls62.A03 = interfaceC44205Ksn;
            ls62.A05 = ltI.A07;
            ls62.A06 = ltI.A08;
            bitSet15.set(5);
            ls62.A02 = ltI.A00;
            ls62.A01 = LocationComponentOptions.STALE_STATE_DELAY_MS;
            AccountLoginSegueRecBaseData accountLoginSegueRecBaseData3 = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltI).A02;
            AnonymousClass066.A00(accountLoginSegueRecBaseData3.A02);
            accountLoginSegueRecBaseData3.A02.A03();
            int i = accountLoginSegueRecBaseData3.A00;
            if (i != 1) {
                if (i == 2) {
                    immutableListA00 = accountLoginSegueRecBaseData3.A02.A00();
                }
                Ls6 ls63 = lrR.A01;
                ls63.A09 = str;
                BitSet bitSet16 = lrR.A02;
                bitSet16.set(1);
                AccountCandidateModel accountCandidateModel6 = ltI.A01;
                ls63.A0A = accountCandidateModel6.name;
                bitSet16.set(4);
                ls63.A00 = accountCandidateModel6.passwordResetNonceLength;
                InterfaceC50460OTs interfaceC50460OTs = ((AbstractC44967LEr) ltI).A03;
                ls63.A08 = interfaceC50460OTs == null ? ((AccountLoginActivity) interfaceC50460OTs).A0B : LightColorScheme.A00();
                bitSet16.set(0);
                AbstractC88894Cm.A05(bitSet16, lrR.A03, 6);
                lrR.A0D();
                return lrR.A01;
            }
            immutableListA00 = accountLoginSegueRecBaseData3.A02.A02();
            String str6 = (immutableListA00 == null || immutableListA00.isEmpty()) ? "" : (String) C18N.A0p(immutableListA00);
            Ls6 ls632 = lrR.A01;
            ls632.A09 = str6;
            BitSet bitSet162 = lrR.A02;
            bitSet162.set(1);
            AccountCandidateModel accountCandidateModel62 = ltI.A01;
            ls632.A0A = accountCandidateModel62.name;
            bitSet162.set(4);
            ls632.A00 = accountCandidateModel62.passwordResetNonceLength;
            InterfaceC50460OTs interfaceC50460OTs2 = ((AbstractC44967LEr) ltI).A03;
            ls632.A08 = interfaceC50460OTs2 == null ? ((AccountLoginActivity) interfaceC50460OTs2).A0B : LightColorScheme.A00();
            bitSet162.set(0);
            AbstractC88894Cm.A05(bitSet162, lrR.A03, 6);
            lrR.A0D();
            return lrR.A01;
        }
        if (this instanceof C46204LtE) {
            C46204LtE c46204LtE = (C46204LtE) this;
            LsB lsB = new LsB();
            LrI lrI = new LrI(lsB, c41681s6, 0, 0);
            lrI.A03 = new String[]{"colorScheme", "fbUserSession", "loginStyle"};
            BitSet bitSetA1D12 = AbstractC93734aB.A1D(3);
            lrI.A02 = bitSetA1D12;
            lrI.A01 = lsB;
            lrI.A00 = c41681s6;
            bitSetA1D12.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession11 = c46204LtE.A00;
            AnonymousClass066.A00(fbUserSession11);
            LsB lsB2 = lrI.A01;
            lsB2.A01 = fbUserSession11;
            BitSet bitSet17 = lrI.A02;
            bitSet17.set(1);
            InterfaceC50460OTs interfaceC50460OTs3 = ((AbstractC44967LEr) c46204LtE).A03;
            lsB2.A04 = interfaceC50460OTs3 != null ? ((AccountLoginActivity) interfaceC50460OTs3).A0B : LightColorScheme.A00();
            bitSet17.set(0);
            lsB2.A06 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46204LtE).A02).A09;
            AbstractC48665NFq abstractC48665NFq = (AbstractC48665NFq) AbstractC272018e.A05(132700);
            LsB lsB3 = lrI.A01;
            lsB3.A03 = abstractC48665NFq;
            BitSet bitSet18 = lrI.A02;
            bitSet18.set(2);
            lsB3.A00 = interfaceC44205Ksn;
            lsB3.A02 = c46204LtE.A04;
            String str7 = ((AccountLoginSegueRecPassword) ((AbstractC44967LEr) c46204LtE).A02).A00;
            if (str7 == null) {
                str7 = "";
            }
            lsB3.A05 = str7;
            AbstractC88894Cm.A03(bitSet18, lrI.A03);
            lrI.A0D();
            return lrI.A01;
        }
        if (this instanceof C46187Lsx) {
            C46187Lsx c46187Lsx = (C46187Lsx) this;
            LsF lsF = new LsF();
            LrH lrH = new LrH(lsF, c41681s6, 0, 0);
            lrH.A03 = new String[]{"accountLoginNewSSOInstagramComponentListener", "fbUserSession", "linkedFbUserFromIgSessionInfo", "migColorScheme"};
            BitSet bitSetA1D13 = AbstractC93734aB.A1D(4);
            lrH.A02 = bitSetA1D13;
            lrH.A01 = lsF;
            lrH.A00 = c41681s6;
            bitSetA1D13.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbUserSession fbUserSession12 = c46187Lsx.A00;
            AnonymousClass066.A00(fbUserSession12);
            LsF lsF2 = lrH.A01;
            lsF2.A01 = fbUserSession12;
            BitSet bitSet19 = lrH.A02;
            bitSet19.set(1);
            lsF2.A00 = ((AccountLoginSegueNewSSOInstagram) ((AbstractC44967LEr) c46187Lsx).A02).A01;
            bitSet19.set(2);
            lsF2.A02 = c46187Lsx.A04;
            bitSet19.set(0);
            lrH.A01.A03 = ECF.A0v(c46187Lsx.A03);
            BitSet bitSet20 = lrH.A02;
            bitSet20.set(3);
            AbstractC88894Cm.A02(bitSet20, lrH.A03);
            lrH.A0D();
            return lrH.A01;
        }
        if (this instanceof C46192Lt2) {
            C46192Lt2 c46192Lt2 = (C46192Lt2) this;
            NPK npkA0I = AbstractC44813L6s.A0I(c46192Lt2);
            int size2 = c46192Lt2.A02.size();
            C62112rg c62112rgA00 = NPK.A00(npkA0I);
            if (c62112rgA00.isSampled()) {
                HashMap mapA0w2 = AnonymousClass001.A0w();
                NHM.A02(C0RG.A00, mapA0w2, size2);
                AbstractC44813L6s.A0z(c62112rgA00, EnumC46611MHt.A32.name, mapA0w2);
            }
            if (c46192Lt2.A02.size() == 1) {
                ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A02 = (FirstPartySsoSessionInfo) c46192Lt2.A02.get(0);
                lrYA07 = C46158LsT.A07(c41681s6);
                FbUserSession fbUserSession13 = c46192Lt2.A00;
                AnonymousClass066.A00(fbUserSession13);
                lrYA07.A01.A01 = fbUserSession13;
                AbstractC48665NFq abstractC48665NFqA099 = A09(lrYA07.A02, 1);
                C46158LsT c46158LsT2 = lrYA07.A01;
                c46158LsT2.A04 = abstractC48665NFqA099;
                lrYA07.A02.set(2);
                c46158LsT2.A03 = EnumC46555MFg.FACEBOOK;
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A02;
                AnonymousClass066.A00(firstPartySsoSessionInfo);
                lrYA07.A01.A06 = firstPartySsoSessionInfo.A06;
                String str8 = AbstractC44811L6q.A07(c46192Lt2, 0).A08;
                C46158LsT c46158LsT3 = lrYA07.A01;
                c46158LsT3.A07 = str8;
                c46158LsT3.A00 = ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A00;
                c46158LsT3.A09 = false;
            } else {
                lrYA07 = C46158LsT.A07(c41681s6);
                FbUserSession fbUserSession14 = c46192Lt2.A00;
                AnonymousClass066.A00(fbUserSession14);
                lrYA07.A01.A01 = fbUserSession14;
                AbstractC48665NFq abstractC48665NFqA0910 = A09(lrYA07.A02, 1);
                C46158LsT c46158LsT4 = lrYA07.A01;
                c46158LsT4.A04 = abstractC48665NFqA0910;
                lrYA07.A02.set(2);
                c46158LsT4.A03 = EnumC46555MFg.FACEBOOK_MULTI_ACCOUNT;
                c46158LsT4.A08 = c46192Lt2.A02;
                c46158LsT4.A09 = true;
            }
            lrYA07.A02.set(3);
            lrYA07.A01.A02 = c46192Lt2.A0A;
            lrYA07.A01.A05 = ECF.A0v(c46192Lt2.A05);
            BitSet bitSet21 = lrYA07.A02;
            bitSet21.set(0);
            AbstractC88894Cm.A02(bitSet21, lrYA07.A03);
            lrYA07.A0D();
            return lrYA07.A01;
        }
        if (!(this instanceof C46193Lt3)) {
            C46185Lsv c46185Lsv = (C46185Lsv) this;
            C46149LsK c46149LsK = new C46149LsK();
            LrF lrF = new LrF(c46149LsK, c41681s6, 0, 0);
            lrF.A03 = new String[]{"accountAutoIdentificationOauthComponentListener", "accountCandidateModel", "fbUserSession", "migColorScheme", "unencryptedEmail"};
            BitSet bitSetA1D14 = AbstractC93734aB.A1D(5);
            lrF.A02 = bitSetA1D14;
            lrF.A01 = c46149LsK;
            lrF.A00 = c41681s6;
            bitSetA1D14.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46149LsK.A01 = c46185Lsv.A00;
            bitSetA1D14.set(2);
            AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs = (AccountLoginSegueAutoIdentificationOauthContinueAs) ((AbstractC44967LEr) c46185Lsv).A02;
            c46149LsK.A00 = accountLoginSegueAutoIdentificationOauthContinueAs.A01;
            bitSetA1D14.set(1);
            c46149LsK.A02 = c46185Lsv.A08;
            bitSetA1D14.set(0);
            c46149LsK.A05 = accountLoginSegueAutoIdentificationOauthContinueAs.A08;
            bitSetA1D14.set(4);
            MigColorScheme migColorSchemeA0v4 = ECF.A0v(c46185Lsv.A05);
            C46149LsK c46149LsK2 = lrF.A01;
            c46149LsK2.A04 = migColorSchemeA0v4;
            BitSet bitSet22 = lrF.A02;
            bitSet22.set(3);
            c46149LsK2.A03 = ((AccountLoginSegueAutoIdentificationOauthContinueAs) ((AbstractC44967LEr) c46185Lsv).A02).A03;
            AbstractC88894Cm.A04(bitSet22, lrF.A03);
            lrF.A0D();
            return lrF.A01;
        }
        C46193Lt3 c46193Lt3 = (C46193Lt3) this;
        C48026MsJ c48026MsJ2 = c46193Lt3.A0r;
        AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02;
        String str9 = accountLoginSegueCredentials.A0A;
        C47743MnS c47743MnS2 = c48026MsJ2.A01;
        if (str9 != null) {
            c47743MnS2.A00 = str9;
        }
        c48026MsJ2.A02.A00 = accountLoginSegueCredentials.A0D;
        c48026MsJ2.A00 = accountLoginSegueCredentials.A0J;
        C46159LsU c46159LsU = new C46159LsU();
        LrN lrN = new LrN(c46159LsU, c41681s6, 0, 0);
        lrN.A03 = new String[]{"colorScheme", "fbUserSession", "hasLoginIdValidationError", "hasPasswordValidationError", "headerNumber", "headerTransparencyRenderedListener", "lastValidationError", "loginFieldEnabled", "loginStyle", "showRegistrationOption", "showSavePasswordOption", "stateContainer"};
        BitSet bitSetA1D15 = AbstractC93734aB.A1D(12);
        lrN.A02 = bitSetA1D15;
        lrN.A01 = c46159LsU;
        lrN.A00 = c41681s6;
        bitSetA1D15.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession15 = c46193Lt3.A03;
        Preconditions.checkNotNull(fbUserSession15);
        C46159LsU c46159LsU2 = lrN.A01;
        c46159LsU2.A01 = fbUserSession15;
        BitSet bitSet23 = lrN.A02;
        bitSet23.set(1);
        c46159LsU2.A04 = c48026MsJ2;
        bitSet23.set(11);
        c46159LsU2.A00 = interfaceC44205Ksn;
        InterfaceC50460OTs interfaceC50460OTs4 = ((AbstractC44967LEr) c46193Lt3).A03;
        c46159LsU2.A06 = interfaceC50460OTs4 != null ? ((AccountLoginActivity) interfaceC50460OTs4).A0B : LightColorScheme.A00();
        AbstractC48665NFq abstractC48665NFqA0911 = A09(bitSet23, 0);
        C46159LsU c46159LsU3 = lrN.A01;
        c46159LsU3.A05 = abstractC48665NFqA0911;
        BitSet bitSet24 = lrN.A02;
        bitSet24.set(8);
        bitSet24.set(10);
        c46159LsU3.A0C = c46193Lt3.A1X() != MGO.A06;
        bitSet24.set(9);
        c46193Lt3.A0Z.get();
        C46159LsU c46159LsU4 = lrN.A01;
        c46159LsU4.A07 = "";
        BitSet bitSet25 = lrN.A02;
        bitSet25.set(4);
        String str10 = ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0H;
        boolean z = false;
        if (str10 != null && !str10.isEmpty()) {
            z = true;
        }
        c46159LsU4.A0B = !z;
        bitSet25.set(7);
        c46159LsU4.A02 = c46193Lt3.A0l;
        c46159LsU4.A09 = c46193Lt3.A0E;
        bitSet25.set(2);
        c46159LsU4.A0A = c46193Lt3.A0F;
        bitSet25.set(3);
        c46159LsU4.A08 = c46193Lt3.A0C;
        bitSet25.set(6);
        c46159LsU4.A03 = c46193Lt3;
        bitSet25.set(5);
        AbstractC88894Cm.A05(bitSet25, lrN.A03, 12);
        lrN.A0D();
        C46159LsU c46159LsU5 = lrN.A01;
        if (c46193Lt3.mFragmentManager.A0T() <= 1) {
            return c46159LsU5;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2c(false);
        InterfaceC50460OTs interfaceC50460OTs5 = ((AbstractC44967LEr) c46193Lt3).A03;
        c93934aXA05.A2T(interfaceC50460OTs5 != null ? ((AccountLoginActivity) interfaceC50460OTs5).A0B : LightColorScheme.A00());
        c93934aXA05.A2Z(false);
        c93934aXA05.A2a(false);
        LFS.A00(c93934aXA05, c46193Lt3, 2);
        c26uA01.A2P(c93934aXA05.A2N());
        c26uA01.A2P(c46159LsU5);
        return c26uA01.A00;
    }

    public void A1d() {
        C1GB c1gbA1c;
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C26u c26uA0N = AbstractC44814L6t.A0N(c41681s6);
            c26uA0N.A2A("component_test_key");
            if ((this instanceof C46183Lst) || (this instanceof C46184Lsu) || (this instanceof C46188Lsy) || (this instanceof C46190Lt0) || (this instanceof C46189Lsz) || (this instanceof C46207LtH) || (this instanceof C46206LtG) || (this instanceof C46203LtD) || (this instanceof C46205LtF) || (this instanceof LtJ) || (this instanceof LtI) || (this instanceof C46204LtE) || (this instanceof C46187Lsx) || (this instanceof C46192Lt2) || (this instanceof C46193Lt3) || (this instanceof C46185Lsv)) {
                c1gbA1c = A1c(this.A02, c41681s6);
            } else {
                C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
                c22826AsKA05.A0K();
                InterfaceC44205Ksn interfaceC44205Ksn = this.A02;
                c22826AsKA05.A01.A01 = interfaceC44205Ksn;
                c22826AsKA05.A2R(A1c(interfaceC44205Ksn, c41681s6));
                c1gbA1c = c22826AsKA05.A2N();
            }
            c26uA0N.A2P(c1gbA1c);
            lithoView.A10(c26uA0N.A00);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1980043908);
        LithoView lithoView = new LithoView(getContext());
        this.A00 = lithoView;
        C0DX.A08(1637969586, iA02);
        return lithoView;
    }

    @Override // p000X.AbstractC44967LEr, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-395248958);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-1037375888, iA02);
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        A1d();
    }
}
