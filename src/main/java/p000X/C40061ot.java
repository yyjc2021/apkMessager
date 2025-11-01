package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.pinreset.bottomsheet.EbPinResetSuccessBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.bottomsheet.comprehension.EbRestoreComprehensionBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileResetSuccessBottomSheetFragment;
import com.facebook.messaging.storagemanagement.upsells.bottomsheet.StorageManagementUpsellBottomSheetFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40061ot implements InterfaceC30531Og {
    public C4EB A00;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05 = C273518x.A00(67922);
    public boolean A01 = true;

    public C40061ot(FbUserSession fbUserSession, Context context) {
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A04 = C27791Ba.A00(context, 65619);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x031e  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        FragmentActivity fragmentActivity;
        C469124m c469124m;
        String str2;
        C09Z ebRestoreComprehensionBottomSheetFragment;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -1261602635) {
            if (iHashCode != -1027586847) {
                if (iHashCode == 1942735149 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    Context context = this.A02;
                    if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
                        return;
                    }
                    FbUserSession fbUserSession = this.A03;
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82261);
                    C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 68191);
                    C273418w c273418wA023 = AbstractC29061Hl.A02(fbUserSession, 67924);
                    C273418w c273418wA00 = C273518x.A00(67915);
                    if (AbstractC68833Dg.A00()) {
                        return;
                    }
                    C462021k c462021k = (C462021k) c273418wA02.A00.get();
                    C21n c21nA01 = ((C462121l) c273418wA00.A00.get()).A01();
                    if ((c21nA01 == null || c21nA01.equals(C21n.A04)) && !c462021k.A00 && ((C462321o) c462021k.A05.A00.get()).A00 && C462021k.A02(c462021k).A0A()) {
                        C462021k.A01(c462021k).A0B();
                        if (C462021k.A01(c462021k).A08() != 0 || C462021k.A01(c462021k).A06() != 0 || C462021k.A01(c462021k).A07() != 0) {
                            if (C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A03()) && C462021k.A01(c462021k).A06() == 0 && C462021k.A01(c462021k).A07() == 1 && C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A03()) && C462021k.A01(c462021k).A06() == 0 && C462021k.A01(c462021k).A07() == 1) {
                                C462021k.A01(c462021k).A09();
                            } else if ((!C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A04()) || C462021k.A01(c462021k).A06() != 1 || C462021k.A01(c462021k).A07() != 1 || !C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A04()) || C462021k.A01(c462021k).A06() != 1 || C462021k.A01(c462021k).A07() != 1) && (!C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A04()) || C462021k.A01(c462021k).A06() != 2 || C462021k.A01(c462021k).A07() != 1 || !C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A04()) || C462021k.A01(c462021k).A06() != 2 || C462021k.A01(c462021k).A07() != 1)) {
                                if (C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A04()) && C462021k.A01(c462021k).A06() >= 3 && C462021k.A04(c462021k, C462021k.A01(c462021k).A08(), C462021k.A02(c462021k).A04()) && C462021k.A01(c462021k).A06() >= 3) {
                                    C462021k.A01(c462021k).A0C();
                                }
                                ((InterfaceC17960lN) c462021k.A03.A00.get()).now();
                                C462021k.A01(c462021k).A08();
                                C462021k.A01(c462021k).A06();
                                C462021k.A01(c462021k).A07();
                            }
                            c469124m = (C469124m) AbstractC29061Hl.A06(fbUserSession, 82162);
                            if (c469124m.A02 == null) {
                                new PinReminderBottomSheetFragment().A0x(fragmentActivity.BH4(), "PinReminderBottomSheetFragment");
                                return;
                            } else {
                                if (this.A01) {
                                    this.A01 = false;
                                    c469124m.A02();
                                    c469124m.A04.observe(fragmentActivity, new ECN(new C22549AnT(4, fragmentActivity, c469124m, this), 2));
                                    return;
                                }
                                return;
                            }
                        }
                        InterfaceC90164Io interfaceC90164IoA06 = C462021k.A02(c462021k).A06();
                        C1DO c1do = C1DO.A07;
                        C24750yX.A0D(c1do);
                        boolean zAcD = ((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726622238812L);
                        NP1 np1A01 = C462021k.A01(c462021k);
                        long jA08 = C462021k.A01(c462021k).A08();
                        int iA06 = C462021k.A01(c462021k).A06();
                        if (zAcD) {
                            np1A01.A0E(jA08, iA06, 2);
                            ((InterfaceC17960lN) c462021k.A03.A00.get()).now();
                            C462021k.A01(c462021k).A08();
                            C462021k.A01(c462021k).A06();
                            C462021k.A01(c462021k).A07();
                        } else {
                            np1A01.A0E(jA08, iA06, 1);
                            c469124m = (C469124m) AbstractC29061Hl.A06(fbUserSession, 82162);
                            if (c469124m.A02 == null) {
                            }
                        }
                    }
                    C462421p c462421p = (C462421p) c273418wA022.A00.get();
                    C0M4 c0m4 = c462421p.A04.A00;
                    c0m4.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323852682285826L)) {
                        c0m4.get();
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323852683268872L) && ((C462321o) c462421p.A05.A00.get()).A00) {
                            C0M4 c0m42 = c462421p.A06.A00;
                            C22M c22m = (C22M) c0m42.get();
                            if (C22M.A01(c22m).AxM(AbstractC462821t.A01(C22M.A00(c22m), C1DM.A7g), 0L) <= 0 && !C24750yX.areEqual(((C462121l) c462421p.A01.A00.get()).A03(), true)) {
                                double dA01 = ((C119605kR) c462421p.A03.A00.get()).A01();
                                c0m4.get();
                                if (dA01 < ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37168277613445882L) * 1.0E9d && ((C22M) c0m42.get()).A04()) {
                                    C0X0 c0x0BH4 = fragmentActivity.BH4();
                                    C24750yX.A0C(c0x0BH4);
                                    str2 = "StorageManagementUpsellBottomSheetFragment";
                                    if (c0x0BH4.A0a("StorageManagementUpsellBottomSheetFragment") != null) {
                                        return;
                                    } else {
                                        ebRestoreComprehensionBottomSheetFragment = new StorageManagementUpsellBottomSheetFragment();
                                    }
                                }
                            }
                        } else {
                            C0M4 c0m43 = this.A05.A00;
                            C462621r c462621r = (C462621r) c0m43.get();
                            if (((FbSharedPreferences) c462621r.A01.A00.get()).Ac7(AbstractC462821t.A01((C462721s) c462621r.A02.A00.get(), C1DM.A6A), false)) {
                                C0X0 c0x0BH42 = fragmentActivity.BH4();
                                C24750yX.A0C(c0x0BH42);
                                if (c0x0BH42.A0a("EbPinResetSuccessBottomSheetFragment") == null) {
                                    new EbPinResetSuccessBottomSheetFragment().A0x(fragmentActivity.BH4(), "EbPinResetSuccessBottomSheetFragment");
                                }
                                ((C462621r) c0m43.get()).A00(false);
                                return;
                            }
                            C21u c21u = (C21u) c273418wA023.A00.get();
                            if (C21u.A00(c21u) || !C24750yX.areEqual(((C462121l) c21u.A01.A00.get()).A02(), true) || !((C462321o) c21u.A07.A00.get()).A00 || !((AnonymousClass223) c21u.A04.A00.get()).A0J(fbUserSession)) {
                                if (((C462621r) c0m43.get()).A00) {
                                    C0X0 c0x0BH43 = fragmentActivity.BH4();
                                    C24750yX.A0C(c0x0BH43);
                                    if (c0x0BH43.A0a("Web2MobileResetSuccessBottomSheetFragment") == null) {
                                        new Web2MobileResetSuccessBottomSheetFragment().A0x(fragmentActivity.BH4(), "Web2MobileResetSuccessBottomSheetFragment");
                                    }
                                    ((C462621r) c0m43.get()).A00 = false;
                                    return;
                                }
                                return;
                            }
                            C0X0 c0x0BH44 = fragmentActivity.BH4();
                            C24750yX.A0C(c0x0BH44);
                            str2 = "EbRestoreComprehensionBottomSheetFragment";
                            if (c0x0BH44.A0a("EbRestoreComprehensionBottomSheetFragment") != null) {
                                return;
                            } else {
                                ebRestoreComprehensionBottomSheetFragment = new EbRestoreComprehensionBottomSheetFragment();
                            }
                        }
                    }
                    ebRestoreComprehensionBottomSheetFragment.A0x(fragmentActivity.BH4(), str2);
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A04.A00.get()));
                c1Dq.A05(new C62222rs(this, 6), "com.facebook.orca.ACTION_SHOW_PASSKEY_CREATION_SUCCESS_SNACKBAR");
                C28301Dr c28301DrA02 = c1Dq.A02();
                this.A00 = c28301DrA02;
                c28301DrA02.Cm1();
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
            C4EB c4eb = this.A00;
            if (c4eb != null) {
                c4eb.DGl();
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
