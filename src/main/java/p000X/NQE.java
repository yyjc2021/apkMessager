package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.messaging.health.lowdiskspaceblockpage.LowDiskSpaceBlockPageFragment;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreFragment;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreViewModel;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.messaging.neue.nux.businessrtc.CallSummarizationNuxFragment;
import com.facebook.messaging.neue.nux.businessrtc.NeueNuxBusinessRTCNuxFragment;
import com.facebook.messaging.neue.nux.messenger.NeuNuxLoggedInPasswordResetFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxCaaLoginSaveCredentialsFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxDeactivationsFragment;
import com.facebook.messaging.neue.nux.messenger.NuxAccountSwitchCompleteFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxConfirmPictureFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxProfilePicFragment;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.AndroidTNotificationPermissionPostPromptNuxFragment;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxFragment;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.NeueNuxProfessionalModeBusinessToolsNuxFragment;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NQE {
    public static final Map A0D = new LGT(6);
    public Context A00;
    public C34421dv A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public Class A09;
    public String A0A;
    public String A0B;
    public String A0C;

    public static Intent A00(Bundle bundle, NQE nqe, Class cls, boolean z, boolean z2) {
        NEZ nez = new NEZ(cls);
        nez.A01(R.anim._name_removed__res_0x7f010037, R.anim._name_removed__res_0x7f010039, R.anim._name_removed__res_0x7f010037, R.anim._name_removed__res_0x7f010039);
        if (z) {
            nez.A00.putExtra("com.facebook.fragment.PUSH_BACK_STACK", true);
        }
        if (z2) {
            nez.A00.putExtra("com.facebook.fragment.CLEAR_BACK_STACK", true);
        }
        if (bundle != null) {
            nez.A00.putExtra(AbstractC22351AkC.A00(477), bundle);
        }
        if (INeueNuxMilestoneFragment.class.isAssignableFrom(cls)) {
            nqe.A09 = cls;
        }
        return nez.A00;
    }

    public static Intent A01(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        NeueNuxLearnMoreViewModel neueNuxLearnMoreViewModel;
        Bundle bundle = c48098Mtf.A00;
        if (bundle != null) {
            neueNuxLearnMoreViewModel = (NeueNuxLearnMoreViewModel) bundle.getParcelable(AbstractC22351AkC.A00(107));
            if (neueNuxLearnMoreViewModel != null && C0RG.A00 == neueNuxLearnMoreViewModel.A00) {
                return A02(fbUserSession, c48098Mtf, nqe);
            }
        } else {
            neueNuxLearnMoreViewModel = null;
        }
        throw C18P.A0d(neueNuxLearnMoreViewModel, "The entry point could not be found. the NeueNuxLearnMoreViewModel found was: ", AnonymousClass001.A0k());
    }

    public static Intent A02(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        return (!((C34331dm) nqe.A02.get()).A03(fbUserSession, 9) || C18N.A1X(C1CO.A08(), 36322585667456135L)) ? AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE") : A0A(c48098Mtf, nqe, NeueNuxContactImportFragment.class);
    }

    public static Intent A03(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        if ("open_learn_more".equals(c48098Mtf.A03)) {
            return A0A(c48098Mtf, nqe, NeueNuxLearnMoreFragment.class);
        }
        if (AbstractC272018e.A05(66265) == null || ((User) AbstractC272018e.A05(66265)).A03() == null || !((User) AbstractC272018e.A05(66265)).A03().A01.asBoolean()) {
            C0M4 c0m4 = nqe.A04;
            if (((C1A9) c0m4.get()).A03(23).asBoolean(false)) {
                int iA02 = ((C44955LEa) nqe.A07.get()).A02(MJG.A0W, ((FbUserSessionImpl) fbUserSession).A00);
                boolean zAsBoolean = ((C1A9) c0m4.get()).A03(31).asBoolean(false);
                if (iA02 == 1 || zAsBoolean) {
                    return A08(fbUserSession, c48098Mtf, nqe);
                }
            }
        }
        return AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
    }

    public static Intent A04(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        Fragment fragment = c48098Mtf.A01;
        if (fragment == null) {
            return A0A(c48098Mtf, nqe, NeueNuxCaaLoginSaveCredentialsFragment.class);
        }
        if (!(fragment instanceof NeueNuxCaaLoginSaveCredentialsFragment)) {
            throw A0B(nqe, fragment);
        }
        return A05(fbUserSession, new C48098Mtf(c48098Mtf.A00, null, c48098Mtf.A02, "skip_caa_login_save_credentials"), nqe);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A05(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        Intent intentA09;
        Intent intentA00;
        Fragment fragment = c48098Mtf.A01;
        if (fragment == null) {
            C0M4 c0m4 = nqe.A03;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28051Cd c28051Cd = C1YC.A0j;
            if (fbSharedPreferencesA0Q.Ac7(c28051Cd, false)) {
                AbstractC22354AkF.A1X(C18P.A0V(c0m4), c28051Cd, false);
                return A06(fbUserSession, c48098Mtf, nqe);
            }
        }
        if (!C18N.A1V((fragment == null || (fragment instanceof NeuNuxLoggedInPasswordResetFragment)) ? C1DO.A07 : C1DO.A0A.A02(), C1CO.A08(), 2342163636375601777L)) {
            intentA09 = A09(fbUserSession, nqe);
            if (A0D(fbUserSession, c48098Mtf, nqe)) {
                intentA00 = A00(c48098Mtf.A00, nqe, NeueNuxCaaLoginSaveCredentialsFragment.class, false, true);
            }
            if (intentA09 == null) {
                intentA09 = intentA00;
            }
            D54 d54 = (D54) C1C7.A04(fbUserSession, 82179);
            if (fragment != null) {
                return intentA09;
            }
            List list = d54.A07;
            Class<?> cls = fragment.getClass();
            if (list.contains(cls)) {
                String str = c48098Mtf.A03;
                Bundle bundle = c48098Mtf.A00;
                C06D.A02(bundle);
                C46093Lq2 c46093Lq2A02 = d54.A02(bundle, fragment, str);
                if (c46093Lq2A02 == null) {
                    if (!d54.A03()) {
                        return intentA00;
                    }
                    AbstractC22354AkF.A1X(C18P.A0V(nqe.A03), C1DM.A7K, false);
                    return intentA00;
                }
                Bundle bundleA0G = C18N.A0G();
                if (bundle != null) {
                    bundleA0G.putAll(bundle);
                }
                Bundle bundle2 = c46093Lq2A02.A00;
                if (bundle2 != null) {
                    bundleA0G.putAll(bundle2);
                }
                return A00(bundleA0G, nqe, c46093Lq2A02.A01, c46093Lq2A02.A03, c46093Lq2A02.A02);
            }
            if (fragment instanceof NeuNuxLoggedInPasswordResetFragment) {
                return A06(fbUserSession, c48098Mtf, nqe);
            }
            if (fragment instanceof NeueNuxContactImportFragment) {
                return A03(fbUserSession, c48098Mtf, nqe);
            }
            if (fragment instanceof RequestCodeFragment) {
                if (!"RequestCodeFragment.action_skip".equals(c48098Mtf.A03)) {
                    return A00(c48098Mtf.A00, nqe, ConfirmPhoneFragment.class, true, false);
                }
            } else {
                if (!(fragment instanceof ConfirmPhoneFragment)) {
                    if (fragment instanceof NeueNuxLearnMoreFragment) {
                        return A01(fbUserSession, c48098Mtf, nqe);
                    }
                    if (fragment instanceof NeueNuxCaaLoginSaveCredentialsFragment) {
                        return A04(fbUserSession, c48098Mtf, nqe);
                    }
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("No next NUX step defined for fragment: ", cls.getName(), " in flow ", nqe.A0A));
                }
                if ("go_back_to_phone_confirmation".equals(c48098Mtf.A03)) {
                    return A00(c48098Mtf.A00, nqe, RequestCodeFragment.class, false, true);
                }
            }
            return AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
        }
        intentA09 = A0D(fbUserSession, c48098Mtf, nqe) ? A00(c48098Mtf.A00, nqe, NeueNuxCaaLoginSaveCredentialsFragment.class, false, true) : A09(fbUserSession, nqe);
        intentA00 = A02(fbUserSession, c48098Mtf, nqe);
        if (AnonymousClass001.A1W("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE", intentA00)) {
            intentA00 = A03(fbUserSession, c48098Mtf, nqe);
        }
        if (intentA09 == null) {
        }
        D54 d542 = (D54) C1C7.A04(fbUserSession, 82179);
        if (fragment != null) {
        }
    }

    public static Intent A06(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        Fragment fragment = c48098Mtf.A01;
        if (fragment == null) {
            return A0A(c48098Mtf, nqe, NeuNuxLoggedInPasswordResetFragment.class);
        }
        if (!(fragment instanceof NeuNuxLoggedInPasswordResetFragment)) {
            throw A0B(nqe, fragment);
        }
        return A05(fbUserSession, new C48098Mtf(c48098Mtf.A00, null, c48098Mtf.A02, null), nqe);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static Intent A07(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        String strA0w;
        Class cls;
        Set set;
        Set set2 = C48637NDp.A09;
        String str = c48098Mtf.A03;
        if (set2.contains(str)) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1442370171:
                        if (str.equals("open_learn_more")) {
                            cls = NeueNuxLearnMoreFragment.class;
                            break;
                        }
                        break;
                    case 460195105:
                        if (str.equals("back_to_learn_more_entrypoint")) {
                            return A01(fbUserSession, c48098Mtf, nqe);
                        }
                        break;
                    case 1067506697:
                        if (str.equals("go_back_to_phone_confirmation")) {
                            cls = RequestCodeFragment.class;
                            break;
                        }
                        break;
                    case 1980674541:
                        if (str.equals("RequestCodeFragment.phone_confirm")) {
                            cls = ConfirmPhoneFragment.class;
                            break;
                        }
                        break;
                }
            }
            return AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
        }
        C48637NDp c48637NDp = (C48637NDp) nqe.A06.get();
        int iIntValue = c48637NDp.A01.intValue();
        while (true) {
            iIntValue++;
            ImmutableList immutableList = c48637NDp.A00;
            immutableList.getClass();
            if (iIntValue >= immutableList.size()) {
                strA0w = "com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE";
                break;
            }
            strA0w = C18N.A0w(c48637NDp.A00, iIntValue);
            c48637NDp.A01 = Integer.valueOf(iIntValue);
            if (c48637NDp.A00 != null) {
                set = c48637NDp.A06;
                if (!set.contains(strA0w)) {
                    Map map = C48637NDp.A08;
                    if ((map.containsKey(strA0w) && map.get(strA0w) != null) || strA0w.equals("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE")) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        set.add(strA0w);
        if (strA0w.equals("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE")) {
            return AnonymousClass001.A08(strA0w);
        }
        cls = (Class) C48637NDp.A08.get(strA0w);
        cls.getClass();
        return A0A(c48098Mtf, nqe, cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0032, code lost:
    
        if ("go_back_to_phone_confirmation".equals(r4.A03) != false) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A08(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        Class cls;
        Bundle bundle;
        boolean z;
        boolean z2;
        Fragment fragment = c48098Mtf.A01;
        if (fragment != null) {
            if (fragment instanceof RequestCodeFragment) {
                if (!"RequestCodeFragment.action_skip".equals(c48098Mtf.A03)) {
                    cls = ConfirmPhoneFragment.class;
                    bundle = c48098Mtf.A00;
                    z = true;
                    z2 = false;
                }
            } else {
                if (fragment instanceof NeueNuxLearnMoreFragment) {
                    return A01(fbUserSession, c48098Mtf, nqe);
                }
                if (!(fragment instanceof ConfirmPhoneFragment)) {
                    if (!(fragment instanceof NeueNuxContactImportFragment)) {
                        throw A0B(nqe, fragment);
                    }
                }
                cls = RequestCodeFragment.class;
                bundle = c48098Mtf.A00;
                z = false;
                z2 = true;
            }
            return AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
        }
        cls = RequestCodeFragment.class;
        bundle = c48098Mtf.A00;
        z = false;
        z2 = true;
        return A00(bundle, nqe, cls, z, z2);
    }

    public static Intent A09(FbUserSession fbUserSession, NQE nqe) {
        C468224d c468224d = (C468224d) nqe.A08.get();
        C24750yX.A0G(fbUserSession, 0);
        if (!AbstractC93744aC.A1X(c468224d.A03(fbUserSession), C0RG.A02) || !((AnonymousClass223) C273418w.A0D(((D54) C1C7.A04(fbUserSession, 82179)).A01)).A0G()) {
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("is_nux_flow", true);
        bundleA0G.putString(AbstractC22351AkC.A00(669), AbstractC26381CcX.A00(c468224d.A03(fbUserSession)));
        bundleA0G.putBoolean(AbstractC22351AkC.A00(576), true);
        C77473il c77473il = (C77473il) C273418w.A0D(c468224d.A01);
        c77473il.A01 = Long.valueOf(C273418w.A00(c77473il.A02));
        return A00(bundleA0G, nqe, NuxLoadingFragment.class, false, true);
    }

    public static Intent A0A(C48098Mtf c48098Mtf, NQE nqe, Class cls) {
        return A00(c48098Mtf.A00, nqe, cls, false, true);
    }

    public static IllegalStateException A0B(NQE nqe, Object obj) {
        return new IllegalStateException(AbstractC10760Rg.A0x("No next NUX step defined for fragment: ", obj.getClass().getName(), " in flow ", nqe.A0A));
    }

    public static IllegalStateException A0C(Object obj, String str) {
        return new IllegalStateException(AbstractC10760Rg.A0x("No next NUX step defined for fragment: ", obj.getClass().getName(), " in flow ", str));
    }

    public static boolean A0D(FbUserSession fbUserSession, C48098Mtf c48098Mtf, NQE nqe) {
        boolean z;
        if (C18N.A1X(C1CO.A08(), 36322585667062914L) || nqe.A01.A01()) {
            return false;
        }
        AbstractC272018e.A05(115611);
        L8B l8b = (L8B) AbstractC272018e.A05(131826);
        if ("skip_caa_login_save_credentials".equals(c48098Mtf.A03)) {
            z = false;
        } else {
            C1YE c1yeA00 = NCD.A00();
            c1yeA00.A05("messaging.accountlogin.accesstoken.AccessTokenRetrieverSpec", "shouldSkipSavingAccount");
            c1yeA00.A00();
            z = true;
        }
        boolean zAc7 = C18N.A0Q(nqe.A03).Ac7(C18N.A0S(C1YB.A02, ((FbUserSessionImpl) fbUserSession).A00), false);
        if (!z) {
            return false;
        }
        l8b.A05();
        return !zAc7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:369:0x01e6, code lost:
    
        if (com.google.common.base.Objects.equal(r1, "action_confirm_picture") != false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x01e8, code lost:
    
        r3 = com.facebook.messaging.neue.nux.profilepic.PartialNuxConfirmPictureFragment.class;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x01fe, code lost:
    
        if (com.google.common.base.Objects.equal(r9.A03, "action_take_picture") != false) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x020c, code lost:
    
        if (com.google.common.base.Objects.equal(r9.A03, "action_confirm_picture") != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x02c4, code lost:
    
        if (com.google.common.base.Objects.equal(r1, "action_confirm_picture") != false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x030a, code lost:
    
        if (com.google.common.base.Objects.equal(r9.A03, "action_take_picture") != false) goto L447;
     */
    /* JADX WARN: Removed duplicated region for block: B:330:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x02cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A0E(FbUserSession fbUserSession, C48098Mtf c48098Mtf) {
        Class cls;
        Class cls2;
        Intent intentA01;
        Bundle bundle;
        boolean z;
        boolean z2;
        Fragment fragment = c48098Mtf.A01;
        if (fragment != null) {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
            if (!fbUserSessionImpl.A04 && this.A00 != null) {
                C48c c48cEdit = ECH.A0W().edit();
                c48cEdit.Co4(C18N.A0S(C1YB.A04, fbUserSessionImpl.A00));
                c48cEdit.commit();
            }
        }
        if (fragment != null || (cls = this.A09) == null) {
            String str = this.A0A;
            if ("full_nux_flow".equals(str)) {
                intentA01 = A05(fbUserSession, c48098Mtf, this);
            } else if ("ndx_flow".equals(str)) {
                intentA01 = A07(fbUserSession, c48098Mtf, this);
            } else if ("ndx_flow_internal".equals(str)) {
                C0M4 c0m4 = this.A06;
                C48637NDp c48637NDp = (C48637NDp) c0m4.get();
                if (!c48637NDp.A03) {
                    c48637NDp.A03 = true;
                    c48637NDp.A01 = AbstractC22354AkF.A0r();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    String strBGI = C18N.A0Q(c48637NDp.A04).BGI(C1DM.A7P, "");
                    if (strBGI.equals("")) {
                        int i = 0;
                        while (true) {
                            ImmutableList immutableList = C48637NDp.A07;
                            if (i >= immutableList.size()) {
                                break;
                            }
                            builder.add(immutableList.get(i));
                            i++;
                        }
                    } else {
                        builder.add((Object) strBGI);
                    }
                    c48637NDp.A00 = builder.build();
                    c48637NDp.A06.clear();
                }
                intentA01 = A07(fbUserSession, c48098Mtf, this);
                if (intentA01.getAction() != null && intentA01.getAction().equals("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE")) {
                    C48637NDp c48637NDp2 = (C48637NDp) c0m4.get();
                    if (c48637NDp2.A03) {
                        c48637NDp2.A03 = false;
                    }
                }
            } else if ("low_disk_space_warning_flow".equals(str)) {
                if (fragment == null) {
                    cls = LowDiskSpaceBlockPageFragment.class;
                    intentA01 = A0A(c48098Mtf, this, cls);
                } else {
                    if (!(fragment instanceof LowDiskSpaceBlockPageFragment)) {
                        throw A0C(fragment, str);
                    }
                    intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
                }
            } else if ("professional_mode_business_tools_nux_flow".equals(str)) {
                if (fragment == null) {
                    cls = NeueNuxProfessionalModeBusinessToolsNuxFragment.class;
                    intentA01 = A0A(c48098Mtf, this, cls);
                } else {
                    if (!(fragment instanceof NeueNuxProfessionalModeBusinessToolsNuxFragment)) {
                        throw A0C(fragment, str);
                    }
                    intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
                }
            } else if ("encrypted_backups_nux_flow".equals(str)) {
                D54 d54 = (D54) C1C7.A04(fbUserSession, 82179);
                if (fragment == null) {
                    intentA01 = A09(fbUserSession, this);
                    if (intentA01 == null) {
                        intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
                    }
                } else {
                    if (d54.A07.contains(fragment.getClass())) {
                        String str2 = c48098Mtf.A03;
                        Bundle bundle2 = c48098Mtf.A00;
                        C06D.A02(bundle2);
                        C46093Lq2 c46093Lq2A02 = d54.A02(bundle2, fragment, str2);
                        if (c46093Lq2A02 != null) {
                            intentA01 = A00(bundle2, this, c46093Lq2A02.A01, c46093Lq2A02.A03, c46093Lq2A02.A02);
                            Bundle bundle3 = c46093Lq2A02.A00;
                            if (bundle3 != null) {
                                intentA01.putExtras(bundle3);
                            }
                        } else {
                            intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
                            if (d54.A03()) {
                                AbstractC22354AkF.A1X(C18P.A0V(this.A03), C1DM.A7K, false);
                            }
                        }
                    } else {
                        intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
                    }
                    C468224d.A00((C468224d) this.A08.get()).A0F();
                }
            } else if ("phone_number_flow".equals(str)) {
                intentA01 = A08(fbUserSession, c48098Mtf, this);
            } else if ("caa_login_save_credentials_flow".equals(str)) {
                intentA01 = A04(fbUserSession, c48098Mtf, this);
            } else if ("contact_import_flow".equals(str)) {
                if (fragment == null) {
                    intentA01 = A02(fbUserSession, c48098Mtf, this);
                } else if (!(fragment instanceof NeueNuxContactImportFragment)) {
                    if (!(fragment instanceof NeueNuxLearnMoreFragment)) {
                        throw A0C(fragment, str);
                    }
                    intentA01 = A02(fbUserSession, c48098Mtf, this);
                } else if ("open_learn_more".equals(c48098Mtf.A03)) {
                    intentA01 = A0A(c48098Mtf, this, NeueNuxLearnMoreFragment.class);
                }
            } else if ("partial_account_flow".equals(str)) {
                if (fragment != null) {
                    if (fragment instanceof PartialNuxProfilePicFragment) {
                        String str3 = c48098Mtf.A03;
                        if (!Objects.equal(str3, "action_take_picture")) {
                        }
                        cls2 = PartialNuxCameraFragment.class;
                        bundle = c48098Mtf.A00;
                        z = true;
                        z2 = false;
                        intentA01 = A00(bundle, this, cls2, z, z2);
                    } else if (!(fragment instanceof PartialNuxConfirmPictureFragment)) {
                        if (!(fragment instanceof PartialNuxCameraFragment)) {
                            if (fragment instanceof NeueNuxContactImportFragment) {
                                if ("open_learn_more".equals(c48098Mtf.A03)) {
                                    cls2 = NeueNuxLearnMoreFragment.class;
                                }
                                intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
                            } else {
                                if (!(fragment instanceof NeueNuxLearnMoreFragment)) {
                                    throw A0C(fragment, str);
                                }
                                intentA01 = A01(fbUserSession, c48098Mtf, this);
                            }
                        }
                    }
                    intentA01 = A02(fbUserSession, c48098Mtf, this);
                } else {
                    cls2 = PartialNuxProfilePicFragment.class;
                }
                bundle = c48098Mtf.A00;
                z = false;
                z2 = true;
                intentA01 = A00(bundle, this, cls2, z, z2);
            } else if ("profile_photo_flow".equals(str)) {
                if (!C18N.A1X(C1CO.A08(), 36322585666997377L)) {
                    if (fragment == null) {
                        cls = PartialNuxCameraFragment.class;
                        intentA01 = A0A(c48098Mtf, this, cls);
                    } else if (fragment instanceof PartialNuxCameraFragment) {
                        if (Objects.equal(c48098Mtf.A03, "action_confirm_picture")) {
                            cls = PartialNuxConfirmPictureFragment.class;
                            intentA01 = A0A(c48098Mtf, this, cls);
                        }
                    } else if (!(fragment instanceof PartialNuxConfirmPictureFragment)) {
                        throw A0B(this, fragment);
                    }
                }
                intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
            } else if ("account_switch_flow".equals(str)) {
                String strBGI2 = C18N.A0Q(this.A03).BGI(((C30721Ph) this.A05.get()).A00(), null);
                if (!"auth_messenger_page_account_switch".equals(strBGI2) && !"auth_messenger_page_to_admin_account_switch".equals(strBGI2) && !"auth_messenger_soap_account_switch".equals(strBGI2) && !"open_id_auth_switch_accounts_auto_login".equals(strBGI2) && !C18N.A1X(C1CO.A08(), 36322585666931840L)) {
                    if (fragment != null) {
                        if (!(fragment instanceof NuxAccountSwitchCompleteFragment)) {
                            throw A0B(this, fragment);
                        }
                    }
                    intentA01 = A0A(c48098Mtf, this, cls);
                }
                intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
            } else {
                if ("switch_to_new_partial_acc_flow".equals(str)) {
                    if (fragment != null) {
                        if (fragment instanceof PartialNuxProfilePicFragment) {
                            String str4 = c48098Mtf.A03;
                            if (!Objects.equal(str4, "action_take_picture")) {
                            }
                            cls2 = PartialNuxCameraFragment.class;
                            bundle = c48098Mtf.A00;
                            z = true;
                            z2 = false;
                            intentA01 = A00(bundle, this, cls2, z, z2);
                        } else if (fragment instanceof PartialNuxConfirmPictureFragment) {
                            if (Objects.equal(c48098Mtf.A03, "action_take_picture")) {
                                cls2 = PartialNuxCameraFragment.class;
                            }
                        } else if (fragment instanceof PartialNuxCameraFragment) {
                            if (Objects.equal(c48098Mtf.A03, "action_confirm_picture")) {
                                cls2 = PartialNuxConfirmPictureFragment.class;
                            }
                        } else if (!(fragment instanceof NuxAccountSwitchCompleteFragment)) {
                            throw A0C(fragment, str);
                        }
                        cls2 = NuxAccountSwitchCompleteFragment.class;
                    }
                    bundle = c48098Mtf.A00;
                    z = false;
                    z2 = true;
                    intentA01 = A00(bundle, this, cls2, z, z2);
                } else if ("deactivations_flow".equals(str)) {
                    if (fragment == null) {
                        cls = NeueNuxDeactivationsFragment.class;
                        intentA01 = A0A(c48098Mtf, this, cls);
                    } else if (!(fragment instanceof NeueNuxDeactivationsFragment)) {
                        throw A0C(fragment, str);
                    }
                } else if ("post_phone_reconfirmation_nux_flow".equals(str)) {
                    if (fragment != null) {
                        if (fragment instanceof NeueNuxContactImportFragment) {
                            cls = "open_learn_more".equals(c48098Mtf.A03) ? NeueNuxLearnMoreFragment.class : NuxAccountSwitchCompleteFragment.class;
                            intentA01 = A0A(c48098Mtf, this, cls);
                        } else {
                            if (!(fragment instanceof NeueNuxLearnMoreFragment)) {
                                if (!(fragment instanceof NuxAccountSwitchCompleteFragment)) {
                                    throw A0C(fragment, str);
                                }
                            }
                            intentA01 = A01(fbUserSession, c48098Mtf, this);
                        }
                    }
                    intentA01 = A02(fbUserSession, c48098Mtf, this);
                } else if ("contact_import_setting_flow".equals(str) || "contact_import_qp_flow".equals(str) || "contact_import_connections_tab_flow".equals(str)) {
                    if (!"open_learn_more".equals(c48098Mtf.A03)) {
                        if (fragment != null) {
                            if (fragment instanceof NeueNuxLearnMoreFragment) {
                                intentA01 = A01(fbUserSession, c48098Mtf, this);
                            }
                        }
                        intentA01 = A02(fbUserSession, c48098Mtf, this);
                    }
                    intentA01 = A0A(c48098Mtf, this, cls);
                } else if ("sessionless_flow".equals(str)) {
                    if (fragment != null) {
                        throw A0C(fragment, str);
                    }
                } else if ("business_rtc_flow".equals(str)) {
                    if (fragment == null) {
                        cls = NeueNuxBusinessRTCNuxFragment.class;
                        intentA01 = A0A(c48098Mtf, this, cls);
                    } else if (!(fragment instanceof NeueNuxBusinessRTCNuxFragment)) {
                        throw A0C(fragment, str);
                    }
                } else if ("business_rtc_call_summary_flow".equals(str)) {
                    if (fragment == null) {
                        cls = CallSummarizationNuxFragment.class;
                        intentA01 = A0A(c48098Mtf, this, cls);
                    } else if (!(fragment instanceof CallSummarizationNuxFragment)) {
                        throw A0C(fragment, str);
                    }
                } else if ("notifications_permission_nux_flow".equals(str)) {
                    if (fragment == null) {
                        cls = AndroidTNotificationPermissionPostPromptNuxFragment.class;
                        intentA01 = A0A(c48098Mtf, this, cls);
                    } else if (!(fragment instanceof AndroidTNotificationPermissionPostPromptNuxFragment)) {
                        throw A0C(fragment, str);
                    }
                } else {
                    if (!"background_account_notification_nux_flow".equals(str)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("No transition logic defined for flow ");
                        sbA0k.append(str);
                        throw C18P.A0d(fragment, " fragment: ", sbA0k);
                    }
                    if (fragment == null) {
                        cls = BackgroundAccountNotificationNuxFragment.class;
                        intentA01 = A0A(c48098Mtf, this, cls);
                    } else if (!(fragment instanceof BackgroundAccountNotificationNuxFragment)) {
                        throw A0C(fragment, str);
                    }
                }
                intentA01 = AnonymousClass001.A08("com.facebook.messenger.neue.nux.NeueNuxActivity.NUX_COMPLETE");
            }
        } else {
            intentA01 = A0A(c48098Mtf, this, cls);
        }
        intentA01.putExtra("navigation_logs", c48098Mtf.A02);
        String str5 = this.A0A;
        if (str5 == null) {
            return intentA01;
        }
        intentA01.putExtra("nux_flow_context", str5);
        return intentA01;
    }

    public void A0F(String str) {
        C18960nH.A0N("NeueNuxNextStepManager", "Flow set to :  %1$s", str);
        this.A0A = str;
        this.A09 = null;
    }

    public boolean A0G() {
        String str = this.A0A;
        return "deactivations_flow".equals(str) || "encrypted_backups_nux_flow".equals(str) || "low_disk_space_warning_flow".equals(str) || "professional_mode_business_tools_nux_flow".equals(str);
    }

    public boolean A0H() {
        String str = this.A0A;
        return "full_nux_flow".equals(str) || "ndx_flow".equals(str) || "ndx_flow_internal".equals(str) || "partial_account_flow".equals(str) || "account_switch_flow".equals(str) || "switch_to_new_partial_acc_flow".equals(str) || "post_phone_reconfirmation_nux_flow".equals(str) || "sessionless_flow".equals(str) || A0G();
    }
}
