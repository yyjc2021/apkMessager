package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.accountsettings.plugins.settings.mesetting.AccountSettingsSetting;
import com.facebook.messaging.accounttheme.plugins.settings.mesetting.BrandedChatThemesSetting;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.commerceinforows.MessengerThreadSettingsCommerceInfoRows;
import com.facebook.messaging.dma.plugins.msplitaccountsettings.impl.MsplitAccountSettings;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.toolstab.mesettings.BusinessInboxToolsTabSetting;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.messaging.wellbeing.nido.plugins.settings.mesettings.TeenSafetySettingsSetting;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class Gv2 implements UBW {

    /* renamed from: $t */
    public final int f1925$t;
    public final Object A00;
    public final Object A01;

    public Gv2(Object obj, Object obj2, int i) {
        this.f1925$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static void A00(C1083656w c1083656w, Object obj, Object obj2, int i) {
        c1083656w.A04 = new Gv2(obj, obj2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:374:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:510:? A[RETURN, SYNTHETIC] */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        String strA10;
        String str;
        User userA0f;
        C27570Cxo c27570Cxo;
        String str2;
        String strA0t;
        Bundle bundle;
        String string;
        String string2;
        InterfaceC36293HMu interfaceC36293HMu;
        View.OnClickListener onClickListener;
        switch (this.f1925$t) {
            case 0:
                C31889EvG c31889EvG = (C31889EvG) this.A01;
                String strA0k = C18O.A0k(C1CO.A0A(c31889EvG.A00), 36879522666120147L);
                if (strA0k.length() > 0) {
                    C34008Fzy.A00(c31889EvG.A01, strA0k);
                    return;
                }
                return;
            case 1:
                AccountSettingsSetting accountSettingsSetting = (AccountSettingsSetting) this.A01;
                Context context = (Context) this.A00;
                if (!C18P.A1P(66275) || C18P.A0Y().A2I) {
                    if (!((C120075lL) C273418w.A0D(accountSettingsSetting.A04)).A01()) {
                        ((C120075lL) C273418w.A0D(accountSettingsSetting.A04)).A00(new C34974GiS(context, accountSettingsSetting));
                        return;
                    } else {
                        AccountSettingsSetting.A00(context, accountSettingsSetting);
                        return;
                    }
                }
                C273418w.A0G(accountSettingsSetting.A02);
                GUS gusA00 = GUS.A00(context, 1);
                C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
                c23061AwOA0b.A0M(2132021625);
                c23061AwOA0b.A05(2132021624);
                c23061AwOA0b.A0A(GUS.A00(gusA00, 0));
                c23061AwOA0b.A0B(null, 2132021611);
                AbstractC22355AkG.A17(c23061AwOA0b);
                return;
            case 2:
                C33703Fu8 c33703Fu8 = (C33703Fu8) this.A01;
                Object obj = this.A00;
                F4O f4o = c33703Fu8.A00;
                F4O.A0H(f4o, new C22532AnB(20, obj, f4o));
                return;
            case 3:
                ((GC1) C273418w.A0D(((GKQ) this.A01).A03)).A00((FbUserSession) this.A00, "AccountSwitchSetting");
                return;
            case 4:
                C273418w.A0G((C273418w) this.A00);
                FbUserSession fbUserSession = ((BrandedChatThemesSetting) this.A01).A01;
                C24750yX.A0G(fbUserSession, 0);
                Map mapA0x = C18O.A0x("is_bloks", ConstantsKt.CAMERA_ID_FRONT);
                String strA00 = C18M.A00(218);
                D0J.A00(fbUserSession, strA00, "click", "button", strA00, mapA0x);
                return;
            case 5:
                InterfaceC875145m interfaceC875145m = (InterfaceC875145m) this.A00;
                if (interfaceC875145m.Baj()) {
                    interfaceC875145m.DA5(new F4A(), "DARK_MODE_SETTING_FRAGMENT_TAG");
                    return;
                }
                return;
            case 6:
                MessengerThreadSettingsCommerceInfoRows messengerThreadSettingsCommerceInfoRows = (MessengerThreadSettingsCommerceInfoRows) this.A01;
                ECH.A0K(messengerThreadSettingsCommerceInfoRows.A02).A0M(messengerThreadSettingsCommerceInfoRows.A00, (Uri) this.A00, messengerThreadSettingsCommerceInfoRows.A01, "MessengerThreadSettingsCommerceInfoRows.getRows");
                return;
            case 7:
            case 8:
            default:
                G24 g24 = (G24) this.A00;
                ThreadParticipant threadParticipant = (ThreadParticipant) this.A01;
                C24750yX.A0G(threadParticipant, 0);
                EVc eVc = g24.A01;
                ThreadSummary threadSummary = g24.A02.A00;
                FbUserSession fbUserSession2 = g24.A00;
                C32805FcN c32805FcN = eVc.A04;
                C24750yX.A0F(c32805FcN);
                G4Q g4q = (G4Q) c32805FcN.A01.getValue();
                if (g4q != null) {
                    if (g4q.A03 == C0RG.A01) {
                        UserKey userKey = threadParticipant.A05.A0G;
                        C24750yX.A0B(userKey);
                        if (!userKey.equals(c32805FcN.A07.get())) {
                            return;
                        }
                    }
                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(eVc);
                    UserKey userKey2 = threadParticipant.A05.A0G;
                    C24750yX.A0B(userKey2);
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 16774);
                    C2BR c2br = (C2BR) AbstractC165617oR.A0l(eVc, 66826);
                    C2BT c2btA00 = c2br.A00(eVc.requireContext(), fbUserSession2, userKey2);
                    Lifecycle lifecycle = eVc.getLifecycle();
                    C24750yX.A0C(lifecycle);
                    c2btA00.A00 = lifecycle;
                    c2btA00.A02(new C35089GkP(1, c2br, threadSummary, fbUserSession2, c273418wA02, c0x0A0C, eVc));
                    return;
                }
                return;
            case 9:
                Context context2 = ((MsplitAccountSettings) this.A01).A00;
                HXU.A00(context2);
                GPN.A01(context2, AbstractC44889LAi.A00(context2, (FbUserSession) this.A00), AbstractC22351AkC.A00(226), null);
                return;
            case 10:
                HM2 hm2 = (HM2) this.A00;
                C32738FaX c32738FaX = (C32738FaX) this.A01;
                C35122Gkw c35122Gkw = (C35122Gkw) hm2;
                C32632FSf c32632FSf = c35122Gkw.A02;
                int i = c32738FaX.A00;
                c32632FSf.A00.A00.Bxp(i);
                FbUserSession fbUserSession3 = c35122Gkw.A00;
                C34662GdG c34662GdG = c35122Gkw.A01;
                ((C34221GDe) AbstractC29061Hl.A04(c34662GdG.A00, fbUserSession3, 99744)).A03(ECF.A1H(c35122Gkw.A03), i);
                c34662GdG.A01();
                return;
            case 11:
                C33757FvB c33757FvB = (C33757FvB) this.A00;
                User user = (User) this.A01;
                F0B f0b = c33757FvB.A00;
                FbUserSession fbUserSession4 = f0b.A01;
                if (fbUserSession4 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C34221GDe c34221GDe = (C34221GDe) C1C7.A05(fbUserSession4, 99744);
                String strA1H = ECF.A1H(user);
                if (c34221GDe.A05 != null || c34221GDe.A04 != null) {
                    C34221GDe.A00(FOD.ENTER_THREAD, c34221GDe, strA1H);
                }
                Fh4 fh4 = f0b.A0C;
                if (fh4 != null) {
                    fh4.A03.A00(user, f0b.A0K);
                    return;
                }
                return;
            case 12:
                FRXParams fRXParams = (FRXParams) this.A00;
                ThreadKey threadKey = fRXParams.A04;
                if (threadKey != null) {
                    FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A01;
                    C135286Vy c135286Vy = feedbackReportFragment.A06;
                    if (c135286Vy == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FbUserSession fbUserSession5 = feedbackReportFragment.A00;
                    if (fbUserSession5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    EnumC113335Tj enumC113335Tj = fRXParams.A00;
                    C24750yX.A0C(enumC113335Tj);
                    EnumC113315Th enumC113315Th = fRXParams.A09;
                    C24750yX.A0C(enumC113315Th);
                    c135286Vy.A05(fbUserSession5, enumC113335Tj, threadKey, enumC113315Th, C0RG.A01);
                    return;
                }
                return;
            case 13:
                AdditionalAction additionalAction = (AdditionalAction) this.A00;
                C24750yX.A0F(additionalAction);
                C33789Fvk c33789Fvk = (C33789Fvk) this.A01;
                if (additionalAction.A09) {
                    c33789Fvk.A00.A09(additionalAction);
                    return;
                }
                return;
            case 14:
                GQK gqk = (GQK) this.A00;
                FeedbackReportFragment feedbackReportFragment2 = gqk.A07;
                if (feedbackReportFragment2 == null) {
                    throw AnonymousClass001.A0O();
                }
                gqk.A06.A03("victim_search_started");
                feedbackReportFragment2.A1f(null, false);
                return;
            case 15:
                interfaceC36293HMu = ((F3P) this.A01).A02;
                if (interfaceC36293HMu == null) {
                    interfaceC36293HMu.C3m((User) this.A00, "search");
                    return;
                }
                return;
            case 16:
                interfaceC36293HMu = ((C35342GqO) this.A01).A02;
                if (interfaceC36293HMu == null) {
                }
                break;
            case 17:
                C31675Eqc c31675EqcA0w = ((C31647EqA) this.A01).A0w().A0w();
                F4D f4d = (F4D) this.A00;
                C24750yX.A0G(c31675EqcA0w, 0);
                if (c31675EqcA0w.A0v(GraphQLStringDefUtil.A00(), "GraphQLSupportInboxItemActionNameID", -193759674) == null || (strA10 = ECG.A10(c31675EqcA0w, "GraphQLSupportInboxItemActionNameID", -193759674)) == null) {
                    return;
                }
                switch (strA10.hashCode()) {
                    case -1717948993:
                        if (!strA10.equals("OPEN_MESSENGER_COMMUNITY_STANDARDS") || c31675EqcA0w.A0L(-1198256609, C31045EgA.class, 1771851964) == null) {
                            return;
                        }
                        C34400GPo c34400GPo = (C34400GPo) C273418w.A0D(f4d.A02);
                        HT4 ht4A0I = ECI.A0I(c31675EqcA0w, C31045EgA.class, -1198256609, 1771851964);
                        if (ht4A0I.A0t(951230092) != null && ECH.A1b(c34400GPo.A01) && ECH.A1b(c34400GPo.A02)) {
                            try {
                                Uri uriA04 = C0C4.A04(ht4A0I.A0t(951230092));
                                if (uriA04 != null) {
                                    F4D f4dA00 = C34400GPo.A00(c34400GPo);
                                    GTB gtbA0W = AbstractC22359AkK.A0W();
                                    FbUserSession fbUserSession6 = f4dA00.A00;
                                    if (fbUserSession6 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    gtbA0W.A0B(f4dA00.requireContext(), uriA04, fbUserSession6);
                                    ((C27570Cxo) c34400GPo.A04.get()).A01("OPEN_MESSENGER_COMMUNITY_STANDARDS", (String) Optional.fromNullable(c34400GPo.A02).get(), null);
                                    return;
                                }
                                return;
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                return;
                            }
                        }
                        return;
                    case -1104620311:
                        str = "MUTE_CONVERSATION";
                        if (!strA10.equals("MUTE_CONVERSATION") || c31675EqcA0w.A0x() == null) {
                            return;
                        }
                        C34400GPo c34400GPo2 = (C34400GPo) C273418w.A0D(f4d.A02);
                        if (f4d.A00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C31044Eg9 c31044Eg9A0x = c31675EqcA0w.A0x();
                        C24750yX.A0F(c31044Eg9A0x);
                        ThreadKey threadKeyA01 = C34400GPo.A01(c31044Eg9A0x, c34400GPo2);
                        if (threadKeyA01 != null && ECH.A1b(c34400GPo2.A01) && ECH.A1b(c34400GPo2.A02)) {
                            Fragment fragment = (Fragment) Optional.fromNullable(c34400GPo2.A01).get();
                            HNL hnl = c34400GPo2.A05;
                            C24750yX.A0G(hnl, 1);
                            C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(fragment, 100133);
                            EnumC32452FKu enumC32452FKu = EnumC32452FKu.A03;
                            C0X0 c0x0 = fragment.mFragmentManager;
                            C24750yX.A0C(c0x0);
                            c34203GCg.A02(c0x0, threadKeyA01, enumC32452FKu, hnl, "sinbox_mute_convo");
                            c27570Cxo = (C27570Cxo) c34400GPo2.A04.get();
                            str2 = (String) Optional.fromNullable(c34400GPo2.A02).get();
                            strA0t = c31044Eg9A0x.A0t(-226345212);
                            break;
                        } else {
                            return;
                        }
                        break;
                    case 892055203:
                        str = "MESSENGER_APPEAL_REPORT_DECISION";
                        if (strA10.equals("MESSENGER_APPEAL_REPORT_DECISION")) {
                            C34400GPo c34400GPo3 = (C34400GPo) C273418w.A0D(f4d.A02);
                            if (ECH.A1b(c34400GPo3.A01)) {
                                F4D f4dA002 = C34400GPo.A00(c34400GPo3);
                                if (c31675EqcA0w.A0L(-2026427773, C31043Eg8.class, -1238621234) != null && (bundle = f4dA002.mArguments) != null && (string = bundle.getString("item_id")) != null && string.length() != 0) {
                                    C34123G7z c34123G7z = new C34123G7z(f4dA002);
                                    HT4 ht4A0I2 = ECI.A0I(c31675EqcA0w, C31043Eg8.class, -2026427773, -1238621234);
                                    Bundle bundle2 = f4dA002.mArguments;
                                    if (bundle2 == null || (string2 = bundle2.getString("item_id")) == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    Bundle bundleA04 = ECH.A04("item_id", string2);
                                    bundleA04.putString(AbstractC22351AkC.A00(584), ht4A0I2.A0q());
                                    bundleA04.putStringArray(AbstractC22351AkC.A00(582), C18O.A1b(AbstractC29301Ir.A02(AbstractC93764aE.A0R(ht4A0I2, 292171393)), 0));
                                    bundleA04.putStringArray(AbstractC22351AkC.A00(583), C18O.A1b(AbstractC29301Ir.A02(AbstractC93764aE.A0R(ht4A0I2, -1002388554)), 0));
                                    bundleA04.putString(AbstractC22351AkC.A00(581), ht4A0I2.A0t(1285315495));
                                    C25705C6c c25705C6c = new C25705C6c();
                                    c25705C6c.setArguments(bundleA04);
                                    c25705C6c.A01 = c34123G7z;
                                    C0A7 c0a7A0F = ECF.A0F(f4dA002.mFragmentManager);
                                    c0a7A0F.A0T(c25705C6c, C25705C6c.__redex_internal_original_name, R.id._name_removed__res_0x7f0b08f6);
                                    c0a7A0F.A0X(C25705C6c.__redex_internal_original_name);
                                    c0a7A0F.A06();
                                }
                            }
                            c27570Cxo = (C27570Cxo) c34400GPo3.A04.get();
                            str2 = (String) Optional.fromNullable(c34400GPo3.A02).get();
                            strA0t = null;
                            break;
                        } else {
                            return;
                        }
                        break;
                    case 1801227357:
                        str = "BLOCK_USER";
                        if (!strA10.equals("BLOCK_USER") || c31675EqcA0w.A0w() == null) {
                            return;
                        }
                        C34400GPo c34400GPo4 = (C34400GPo) C273418w.A0D(f4d.A02);
                        FbUserSession fbUserSession7 = f4d.A00;
                        if (fbUserSession7 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C31041Eg6 c31041Eg6A0w = c31675EqcA0w.A0w();
                        C24750yX.A0F(c31041Eg6A0w);
                        if (ECH.A1b(c34400GPo4.A01) && ECH.A1b(c34400GPo4.A02) && c31041Eg6A0w.A0t(-226345212) != null && (userA0f = ECI.A0f(ECH.A0f(fbUserSession7), c31041Eg6A0w.A0t(-226345212))) != null) {
                            F4D f4dA003 = C34400GPo.A00(c34400GPo4);
                            InterfaceC36385HQk interfaceC36385HQk = c34400GPo4.A07;
                            HO9 ho9 = c34400GPo4.A06;
                            C18P.A1I(interfaceC36385HQk, ho9);
                            if (f4dA003.getActivity() != null) {
                                C34424GQq c34424GQq = (C34424GQq) AbstractC165617oR.A0l(f4dA003, 99573);
                                FbUserSession fbUserSession8 = f4dA003.A00;
                                if (fbUserSession8 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                FNA fna = FNA.A0a;
                                EnumC32502FMu enumC32502FMu = EnumC32502FMu.A0H;
                                C0X0 c0x02 = f4dA003.mFragmentManager;
                                C24750yX.A0C(c0x02);
                                c34424GQq.A08(c0x02, fbUserSession8, fna, enumC32502FMu, null, ho9, interfaceC36385HQk, userA0f);
                            }
                            c27570Cxo = (C27570Cxo) c34400GPo4.A04.get();
                            str2 = (String) Optional.fromNullable(c34400GPo4.A02).get();
                            strA0t = userA0f.A17;
                            break;
                        } else {
                            return;
                        }
                    default:
                        return;
                }
                c27570Cxo.A01(str, str2, strA0t);
                return;
            case 18:
                MessengerKidsProfileSetting messengerKidsProfileSetting = (MessengerKidsProfileSetting) this.A01;
                ((C32780Fbb) AbstractC29061Hl.A06(messengerKidsProfileSetting.A01, 99063)).A05 = true;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C33806Fw2) C273418w.A0D(messengerKidsProfileSetting.A05)).A00), "mk_messenger_me_tab");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("action", "mk_see_all_tapped");
                    c62112rgA0A.Beo();
                }
                ((InterfaceC36308HNj) this.A00).DJE();
                return;
            case 19:
                G66 g66 = (G66) this.A01;
                Fh8 fh8 = (Fh8) C273418w.A0D(g66.A0A);
                FbUserSession fbUserSession9 = g66.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A00;
                C24750yX.A0G(fbUserSession9, 0);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(fh8.A01);
                C28051Cd c28051Cd = C1DM.A08;
                C18N.A1I(C273418w.A0A(fh8.A01), C5S3.A02(threadKey2), !fbSharedPreferencesA0B.Ac7(C5S3.A02(threadKey2), false));
                ((C32930FfL) C273418w.A0D(fh8.A03)).A00(threadKey2, -1L);
                g66.A0F.A01.A1d();
                return;
            case 20:
                BusinessInboxToolsTabSetting businessInboxToolsTabSetting = (BusinessInboxToolsTabSetting) this.A00;
                Fragment fragmentA0X = businessInboxToolsTabSetting.A01.A0X(R.id._name_removed__res_0x7f0b0d67);
                if (fragmentA0X != null) {
                    AbstractC22359AkK.A1C(fragmentA0X);
                }
                FbUserSession fbUserSession10 = businessInboxToolsTabSetting.A02;
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC22354AkF.A04(fbUserSession10, 0), C18M.A00(1684));
                if (c62112rgA0A2.isSampled()) {
                    C62112rg.A06(c62112rgA0A2, "biim_tools_tab");
                    ES7 es7 = new ES7();
                    ECH.A1F(es7, false);
                    C62112rg.A03(es7, c62112rgA0A2, fbUserSession10);
                    return;
                }
                return;
            case 21:
                GLA gla = (GLA) this.A00;
                C33907Fxw c33907Fxw = (C33907Fxw) this.A01;
                gla.A02.onClick(view);
                ((C40371pX) c33907Fxw.A00.A03.get()).A00(AbstractC10760Rg.A0Z("Click on preference: ", gla.A08.toString()), C0RG.A0j);
                return;
            case 22:
                C31951EwH c31951EwH = (C31951EwH) this.A01;
                HR3 hr3 = c31951EwH.A08;
                InterfaceC36405HRf interfaceC36405HRf = c31951EwH.A07;
                SendState sendState = c31951EwH.A04;
                SendState sendState2 = SendState.CHECKED;
                if (sendState == sendState2) {
                    sendState2 = SendState.UNCHECKED;
                }
                String str3 = c31951EwH.A0C;
                ThreadKey threadKey3 = (ThreadKey) this.A00;
                GsO gsO = c31951EwH.A03;
                C24750yX.A0I(hr3, interfaceC36405HRf);
                InterfaceC36405HRf.A00(gsO, null, interfaceC36405HRf, hr3, str3);
                if (gsO != null) {
                    hr3.DIZ(threadKey3, sendState2, str3);
                    return;
                }
                return;
            case 23:
                C272118f.A01(68126);
                GQ0 gq0 = (GQ0) this.A01;
                FbUserSession fbUserSession11 = gq0.A02;
                C32980Fgb c32980Fgb = (C32980Fgb) this.A00;
                String str4 = c32980Fgb.A02;
                long jA09 = AbstractC93734aB.A09(str4);
                CO7 co7 = CO7.A0T;
                C24750yX.A0G(fbUserSession11, 0);
                C22369AkV.A02(co7, Long.valueOf(jA09), 215, 117, 2);
                C272118f.A01(69123);
                GFU.A00(gq0.A01, null, fbUserSession11, C0RG.A00, c32980Fgb.A04, c32980Fgb.A01, c32980Fgb.A03, str4, null, null, null, null, null, c32980Fgb.A00);
                return;
            case 24:
                C78643l3 c78643l3 = (C78643l3) AbstractC165617oR.A0o(this.A00);
                FNk fNk = FNk.START_GROUP_CREATION;
                FO5 fo5 = FO5.SHARE_SHEET;
                FOW fow = FOW.A01;
                C31938Ew4 c31938Ew4 = (C31938Ew4) this.A01;
                c78643l3.A06(fow, fo5, fNk, c31938Ew4.A01, null, null);
                c31938Ew4.A02.CfU(false);
                return;
            case 25:
                AbstractC272018e.A05(101331);
                FbUserSession fbUserSession12 = (FbUserSession) this.A00;
                LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment = (LifeEventsBottomSheetDialogFragment) this.A01;
                Context contextRequireContext = lifeEventsBottomSheetDialogFragment.requireContext();
                CHG chg = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey4 = lifeEventsBottomSheetDialogFragment.A00;
                if (threadKey4 == null) {
                    C24750yX.A0O("threadKey");
                    throw C0RU.createAndThrow();
                }
                C23112AxO c23112AxO = new C23112AxO(contextRequireContext, fbUserSession12, threadKey4, C0RG.A01);
                c23112AxO.observe(lifeEventsBottomSheetDialogFragment.getViewLifecycleOwner(), new C34559GbW(c23112AxO, lifeEventsBottomSheetDialogFragment, 17));
                return;
            case 26:
                C24750yX.A0G(view, 0);
                ((C6Y4) this.A00).A00();
                onClickListener = (View.OnClickListener) this.A01;
                onClickListener.onClick(view);
                return;
            case 27:
                C24750yX.A0G(view, 0);
                ((C6Y4) this.A00).A00();
                onClickListener = ((C27334Css) this.A01).A01;
                onClickListener.onClick(view);
                return;
            case 28:
                Map mapA0z = AbstractC165637oT.A0z("tss_type", null, C18N.A17("entrypoint", null), C18N.A17("msg_done_button_click_callback", null));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (AbstractC165637oT.A09(linkedHashMapA10, mapA0z) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34578Gbp.A00);
                }
                C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.well_being.youth.messenger_nido.teen_safety_settings_page", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 50L, true);
                Context context3 = ((TeenSafetySettingsSetting) this.A01).A00;
                HYA hya = (HYA) this.A00;
                LFO lfo = new LFO(null, null, null, null, null, false);
                C24750yX.A0G(context3, 0);
                C24750yX.A0G(hya, 1);
                c48944Ndo.A01(context3, lfo, hya);
                return;
            case 29:
                G5s g5s = (G5s) this.A01;
                User user2 = (User) this.A00;
                C180958fI c180958fI = (C180958fI) C273418w.A0D(g5s.A09);
                if (((C30341Nf) C273418w.A0D(c180958fI.A01)).A0E() && C18N.A1X(C180958fI.A00(c180958fI), 36316035842124297L)) {
                    C273418w.A0J(g5s.A0A, ED8.A00(g5s, user2, 69), ((C5Q4) C273418w.A0D(g5s.A03)).A08(new SingletonImmutableSet(user2), null));
                    return;
                } else {
                    EVW evw = g5s.A0B;
                    if (evw != null) {
                        evw.A1X(ECI.A0P(g5s.A01, AbstractC22358AkJ.A0B(user2)));
                        return;
                    }
                    return;
                }
            case 30:
                ((Function1) this.A00).invoke(this.A01);
                return;
            case 31:
                F3O f3o = (F3O) this.A00;
                f3o.A05.A00(f3o.A00, f3o.A01, f3o.A02, (User) this.A01);
                return;
        }
    }
}
