package p000X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.encryptedbackups.gdrive.activity.EncryptedBackupsGDriveActivity;
import com.facebook.messaging.encryptedbackups.networkverification.activity.NetworkVerificationActivity;
import com.facebook.messaging.encryptedbackups.nux.activity.EncryptedBackupsTltvFlowActivity;
import com.facebook.messaging.encryptedbackups.setting.autosync.activity.EncryptedBackupsAutoSyncActivity;
import com.facebook.messaging.encryptedbackups.setting.infiniteretroactivebackups.activity.EbIrbSettingsActivity;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwf */
/* loaded from: classes6.dex */
public final class C29686Dwf extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1516$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29686Dwf(Object obj, int i) {
        super(0);
        this.f1516$t = i;
        this.A00 = obj;
    }

    public static C25714C6l A00(C29686Dwf c29686Dwf) {
        return ((C25230Bsh) c29686Dwf.A00).A02.A00;
    }

    public static C29686Dwf A01(Object obj, int i) {
        return new C29686Dwf(obj, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x003c, code lost:
    
        if (r4 == null) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x01be, code lost:
    
        if (r4 == null) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x01c2, code lost:
    
        p000X.AbstractC42681u7.A02(null, null, new p000X.C22458Aly(r4, r5, null, 41), p000X.AbstractC93754aD.A10(), 3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:343:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x05b8  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        DGY dgy;
        C27446CvF c27446CvF;
        Context contextRequireContext;
        GTB gtb;
        FbUserSession fbUserSession;
        String str2;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData;
        Context contextRequireContext2;
        Intent intentA0E;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2;
        Context contextRequireContext3;
        CJR cjr;
        boolean z;
        String str3;
        C43081up c43081upA10;
        int i;
        C27643CzE c27643CzE;
        EnumC25999CMt enumC25999CMt;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData3;
        C27643CzE c27643CzE2;
        UserFlowLogger userFlowLoggerA0O;
        long j;
        long j2;
        UserFlowLogger userFlowLoggerA0O2;
        C27643CzE c27643CzE3;
        String str4;
        C27643CzE c27643CzE4;
        String str5;
        Object obj;
        switch (this.f1516$t) {
            case 0:
                c27446CvF = ((C25230Bsh) this.A00).A02;
                C25714C6l c25714C6l = c27446CvF.A00;
                c27643CzE = c25714C6l.A01;
                str3 = "settingFlowLogger";
                if (c27643CzE != null) {
                    c27643CzE.A00(C25714C6l.A01(c25714C6l));
                    C27643CzE c27643CzE5 = c25714C6l.A01;
                    if (c27643CzE5 != null) {
                        c27643CzE5.A01("DELETE_BACKUP_BUTTON_CLICK");
                        C29686Dwf c29686DwfA01 = A01(c25714C6l, 28);
                        C29686Dwf c29686DwfA012 = A01(c25714C6l, 29);
                        Context contextRequireContext4 = c25714C6l.requireContext();
                        Resources resourcesA0F = C18N.A0F(contextRequireContext4);
                        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c25714C6l);
                        C0DK c0dk = new C0DK(resourcesA0F);
                        c0dk.A05(new ForegroundColorSpan(migColorSchemeA0k.Amk()), 33);
                        c0dk.A02(2132022155);
                        c0dk.A01();
                        SpannableString spannableStringA00 = c0dk.A00();
                        if (c25714C6l.A05 != null) {
                            C23061AwO c23061AwO = new C23061AwO(contextRequireContext4, AbstractC22354AkF.A0k(c25714C6l));
                            c23061AwO.A0M(2132022157);
                            c23061AwO.A05(2132022156);
                            DDF.A01(c23061AwO, spannableStringA00, c29686DwfA01, 97);
                            DDF.A02(c23061AwO, c29686DwfA012, 98, 2132022154);
                            return C0Es.A00;
                        }
                        str3 = "migAlertDialogBuilderFactory";
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 1:
            case 15:
            case 16:
            case 17:
            default:
                ((C25230Bsh) this.A00).A02.A00();
                return C0Es.A00;
            case 2:
                C25714C6l c25714C6lA00 = A00(this);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData4 = c25714C6lA00.A03;
                if (encryptedBackupsSettingFragmentViewData4 != null) {
                    contextRequireContext = c25714C6lA00.requireContext();
                    gtb = (GTB) C273418w.A0D(encryptedBackupsSettingFragmentViewData4.A0C);
                    fbUserSession = encryptedBackupsSettingFragmentViewData4.A01;
                    str2 = "https://www.facebook.com/help/messenger-app/677912386869109/?ref=learn_more";
                    AbstractC22355AkG.A13(contextRequireContext, fbUserSession, gtb, str2);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                C25714C6l c25714C6lA002 = A00(this);
                encryptedBackupsSettingFragmentViewData = c25714C6lA002.A03;
                if (encryptedBackupsSettingFragmentViewData != null) {
                    contextRequireContext2 = c25714C6lA002.requireContext();
                    String string = EnumC25999CMt.A0Y.toString();
                    C24750yX.A0G(string, 1);
                    intentA0E = C18N.A0E(contextRequireContext2, EbIrbSettingsActivity.class);
                    intentA0E.putExtra("entry_point_key", string);
                    AbstractC22362AkN.A15(contextRequireContext2, intentA0E, encryptedBackupsSettingFragmentViewData.A0H);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 4:
                C23080Awl c23080Awl = A00(this).A02;
                if (c23080Awl != null) {
                    C22438Alc.A00(c23080Awl, null, AbstractC22361AkM.A0w(c23080Awl), 11, !AbstractC22359AkK.A1a(c23080Awl.A06));
                    return C0Es.A00;
                }
                str = "minosViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
                C23080Awl c23080Awl2 = A00(this).A02;
                if (c23080Awl2 != null) {
                    ((GTB) C273418w.A0D(c23080Awl2.A04)).A0E(c23080Awl2.A00, AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/820525008940780/?ref=learn_more"), c23080Awl2.A02, new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, null, null, null, null, null, null, null, false, false));
                    return C0Es.A00;
                }
                str = "minosViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 6:
                C25714C6l c25714C6lA003 = A00(this);
                encryptedBackupsSettingFragmentViewData = c25714C6lA003.A03;
                if (encryptedBackupsSettingFragmentViewData != null) {
                    contextRequireContext2 = c25714C6lA003.requireContext();
                    intentA0E = C18N.A0E(contextRequireContext2, EncryptedBackupsAutoSyncActivity.class);
                    AbstractC22362AkN.A15(contextRequireContext2, intentA0E, encryptedBackupsSettingFragmentViewData.A0H);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                C25714C6l c25714C6lA004 = A00(this);
                encryptedBackupsSettingFragmentViewData2 = c25714C6lA004.A03;
                if (encryptedBackupsSettingFragmentViewData2 != null) {
                    contextRequireContext3 = c25714C6lA004.requireContext();
                    cjr = CJR.A02;
                    z = true;
                    enumC25999CMt = encryptedBackupsSettingFragmentViewData2.A0K;
                    if (enumC25999CMt == null) {
                        AbstractC22362AkN.A15(contextRequireContext3, AbstractC26378CcU.A00(contextRequireContext3, enumC25999CMt, cjr, z, false), encryptedBackupsSettingFragmentViewData2.A0H);
                        return C0Es.A00;
                    }
                    str = "entryPoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                C25714C6l c25714C6lA005 = A00(this);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData5 = c25714C6lA005.A03;
                if (encryptedBackupsSettingFragmentViewData5 != null) {
                    Context contextRequireContext5 = c25714C6lA005.requireContext();
                    if (encryptedBackupsSettingFragmentViewData5.A0K != null) {
                        AbstractC22362AkN.A15(contextRequireContext5, AbstractC26372CcO.A00(contextRequireContext5, EnumC25999CMt.A0Y, true, true, false), encryptedBackupsSettingFragmentViewData5.A0H);
                        return C0Es.A00;
                    }
                    str3 = "entryPoint";
                } else {
                    str3 = "viewData";
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 9:
                C25714C6l c25714C6lA006 = A00(this);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData6 = c25714C6lA006.A03;
                if (encryptedBackupsSettingFragmentViewData6 != null) {
                    Context contextRequireContext6 = c25714C6lA006.requireContext();
                    AbstractC22362AkN.A15(contextRequireContext6, AbstractC26372CcO.A00(contextRequireContext6, EnumC25999CMt.A0Y, false, true, false), encryptedBackupsSettingFragmentViewData6.A0H);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 10:
            case 19:
                C25714C6l c25714C6lA007 = A00(this);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData7 = c25714C6lA007.A03;
                if (encryptedBackupsSettingFragmentViewData7 != null) {
                    contextRequireContext = c25714C6lA007.requireContext();
                    gtb = (GTB) C273418w.A0D(encryptedBackupsSettingFragmentViewData7.A0C);
                    fbUserSession = encryptedBackupsSettingFragmentViewData7.A01;
                    str2 = "https://www.facebook.com/help/messenger-app/820525008940780/?ref=learn_more";
                    AbstractC22355AkG.A13(contextRequireContext, fbUserSession, gtb, str2);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                C27446CvF c27446CvF2 = ((C25230Bsh) this.A00).A02;
                c43081upA10 = AbstractC93754aD.A10();
                Object obj2 = c27446CvF2.A00;
                i = 4;
                obj = obj2;
                C22494AmY.A02(obj, c43081upA10, i);
                return C0Es.A00;
            case 12:
                C25714C6l c25714C6lA008 = A00(this);
                encryptedBackupsSettingFragmentViewData = c25714C6lA008.A03;
                if (encryptedBackupsSettingFragmentViewData != null) {
                    contextRequireContext2 = c25714C6lA008.requireContext();
                    intentA0E = C18N.A0E(contextRequireContext2, NetworkVerificationActivity.class);
                    intentA0E.putExtra("is_education_flow", false);
                    AbstractC22362AkN.A15(contextRequireContext2, intentA0E, encryptedBackupsSettingFragmentViewData.A0H);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                C25230Bsh c25230Bsh = (C25230Bsh) this.A00;
                boolean z2 = c25230Bsh.A01.A05;
                c27446CvF = c25230Bsh.A02;
                if (z2) {
                    C25714C6l c25714C6l2 = c27446CvF.A00;
                    EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData8 = c25714C6l2.A03;
                    if (encryptedBackupsSettingFragmentViewData8 != null) {
                        CPT cpt = (CPT) AbstractC22357AkI.A0U(encryptedBackupsSettingFragmentViewData8.A0J).A04.getValue();
                        if (cpt instanceof C469324p) {
                            Set set = ((C469324p) cpt).A00;
                            if (set.contains(CLS.A06) && set.size() == 1) {
                                C25714C6l c25714C6l3 = c27446CvF.A00;
                                c27643CzE = c25714C6l3.A01;
                                str3 = "settingFlowLogger";
                                if (c27643CzE != null) {
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                        C27643CzE c27643CzE6 = c25714C6l2.A01;
                        str3 = "settingFlowLogger";
                        if (c27643CzE6 != null) {
                            EnumC25999CMt enumC25999CMtA01 = C25714C6l.A01(c25714C6l2);
                            UserFlowLogger userFlowLoggerA0O3 = AbstractC93744aC.A0O(c27643CzE6.A06);
                            long j3 = c27643CzE6.A03;
                            String string2 = enumC25999CMtA01.toString();
                            AbstractC22355AkG.A1T(userFlowLoggerA0O3, string2, j3, false);
                            AbstractC93744aC.A0O(c27643CzE6.A06).flowAnnotateWithCrucialData(j3, "ENTRY_POINT", string2);
                            C27643CzE c27643CzE7 = c25714C6l2.A01;
                            if (c27643CzE7 != null) {
                                AbstractC93744aC.A0O(c27643CzE7.A06).flowMarkPoint(c27643CzE7.A03, "SETTING_GOOGLE_STORAGE_TURN_OFF_BUTTON_CLICK");
                                C25714C6l.A02(c25714C6l2, A01(c25714C6l2, 32), A01(c25714C6l2, 33), 2132022208, 2132022207, 2132022205, 2132022206);
                                return C0Es.A00;
                            }
                        }
                    }
                } else {
                    C25714C6l c25714C6l4 = c27446CvF.A00;
                    encryptedBackupsSettingFragmentViewData = c25714C6l4.A03;
                    if (encryptedBackupsSettingFragmentViewData != null) {
                        contextRequireContext2 = c25714C6l4.requireContext();
                        if (EncryptedBackupsSettingFragmentViewData.A03((CPT) AbstractC22357AkI.A0U(encryptedBackupsSettingFragmentViewData.A0J).A04.getValue(), encryptedBackupsSettingFragmentViewData)) {
                            intentA0E = C18N.A0E(contextRequireContext2, EncryptedBackupsGDriveActivity.class);
                            intentA0E.putExtra("flow_type", EnumC25941CKn.A03.value);
                            intentA0E.putExtra("from_setting_toggle", true);
                            AbstractC22362AkN.A15(contextRequireContext2, intentA0E, encryptedBackupsSettingFragmentViewData.A0H);
                        }
                        return C0Es.A00;
                    }
                    str3 = "viewData";
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 14:
                C27446CvF c27446CvF3 = ((C25230Bsh) this.A00).A02;
                C19p c19pA0L = AbstractC165627oS.A0L();
                C25714C6l c25714C6l5 = c27446CvF3.A00;
                FbUserSession fbUserSessionA05 = c19pA0L.A05(c25714C6l5);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData9 = c25714C6l5.A03;
                if (encryptedBackupsSettingFragmentViewData9 != null) {
                    Context contextRequireContext7 = c25714C6l5.requireContext();
                    LifecycleOwner viewLifecycleOwner = c25714C6l5.getViewLifecycleOwner();
                    C24750yX.A0G(fbUserSessionA05, 1);
                    C273418w.A0G(encryptedBackupsSettingFragmentViewData9.A0E);
                    new C27611CyZ(fbUserSessionA05, contextRequireContext7).A01(viewLifecycleOwner, null, CJU.A02);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 18:
                C27446CvF c27446CvF4 = ((C25230Bsh) this.A00).A02;
                GDO gdo = (GDO) AbstractC272018e.A05(100494);
                Intent intent = new Intent();
                intent.putExtra(C18M.A00(2024), true);
                intent.putExtra("entry_point_key", "SETTING");
                gdo.A02(intent);
                C25714C6l c25714C6l6 = c27446CvF4.A00;
                FbUserSession fbUserSession2 = c25714C6l6.A00;
                str3 = "fbUserSession";
                if (fbUserSession2 != null) {
                    String str6 = ((FbUserSessionImpl) fbUserSession2).A01;
                    Context contextRequireContext8 = c25714C6l6.requireContext();
                    String str7 = EEG.A07.sourceName;
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    C2N6.A07(str6, "userId");
                    gdo.A01(contextRequireContext8, fbUserSession2, new MessengerAccountSwitchUiInfo(EnumC32451FKt.A05, "", null, str6, AbstractC93764aE.A0e(ECE.A00(89), hashSetA0x, hashSetA0x)), str6, str7);
                    return C0Es.A00;
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 20:
            case 21:
                C25714C6l c25714C6lA009 = A00(this);
                encryptedBackupsSettingFragmentViewData2 = c25714C6lA009.A03;
                if (encryptedBackupsSettingFragmentViewData2 != null) {
                    contextRequireContext3 = c25714C6lA009.requireContext();
                    if (AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(encryptedBackupsSettingFragmentViewData2.A0G)) == C21n.A06) {
                        Integer num = C0RG.A0C;
                        C24750yX.A0G(num, 1);
                        Intent intentA0E2 = C18N.A0E(contextRequireContext3, EncryptedBackupsTltvFlowActivity.class);
                        intentA0E2.putExtra("USER_FLOW_ARG", 2 - num.intValue() != 0 ? "PIN" : "SETUP_BACKUP_SETTING");
                        AbstractC22362AkN.A15(contextRequireContext3, intentA0E2, encryptedBackupsSettingFragmentViewData2.A0H);
                        DMU dmuA0T = AbstractC22357AkI.A0T(encryptedBackupsSettingFragmentViewData2.A05);
                        FbUserSession fbUserSession3 = encryptedBackupsSettingFragmentViewData2.A01;
                        EnumC25999CMt enumC25999CMt2 = EnumC25999CMt.A0Y;
                        C24750yX.A0G(fbUserSession3, 0);
                        DMU.A01(fbUserSession3, dmuA0T, enumC25999CMt2, null, null);
                    } else {
                        C21n c21n = (C21n) AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(encryptedBackupsSettingFragmentViewData2.A0G));
                        if (c21n != null) {
                            int iOrdinal = c21n.ordinal();
                            if (iOrdinal == 0) {
                                cjr = CJR.A04;
                            } else if (iOrdinal == 2) {
                                cjr = CJR.A03;
                            }
                            z = false;
                            enumC25999CMt = encryptedBackupsSettingFragmentViewData2.A0K;
                            if (enumC25999CMt == null) {
                            }
                        }
                    }
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
                return new C27446CvF((C25714C6l) this.A00);
            case 23:
            case 44:
                return this.A00;
            case 24:
            case 45:
                return AbstractC22353AkE.A0t(this.A00);
            case 25:
            case 46:
                return AbstractC22360AkL.A0I(this.A00);
            case 26:
                C25714C6l c25714C6l7 = (C25714C6l) this.A00;
                Application applicationA07 = AbstractC22355AkG.A07(c25714C6l7);
                C24750yX.A0C(applicationA07);
                FbUserSession fbUserSession4 = c25714C6l7.A00;
                if (fbUserSession4 != null) {
                    DGY dgy2 = new DGY();
                    dgy2.A00 = applicationA07;
                    dgy2.A01 = fbUserSession4;
                    dgy = dgy2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return dgy;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 27:
                return new C26883Cl7((C25714C6l) this.A00);
            case 28:
                C25714C6l c25714C6l8 = (C25714C6l) this.A00;
                C27643CzE c27643CzE8 = c25714C6l8.A01;
                str3 = "settingFlowLogger";
                if (c27643CzE8 != null) {
                    c27643CzE8.A01("DELETE_BACKUP_CONFIRM_TURN_OFF");
                    encryptedBackupsSettingFragmentViewData3 = c25714C6l8.A03;
                    if (encryptedBackupsSettingFragmentViewData3 != null) {
                        c27643CzE2 = c25714C6l8.A01;
                        break;
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 29:
                C27643CzE c27643CzE9 = ((C25714C6l) this.A00).A01;
                if (c27643CzE9 != null) {
                    c27643CzE9.A01("DELETE_BACKUP_CONFIRM_CANCEL");
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27643CzE9.A06);
                    j = c27643CzE9.A02;
                    userFlowLoggerA0O.flowEndCancel(j, CancelReason.USER_CANCELLED);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 30:
                C25714C6l c25714C6l9 = (C25714C6l) this.A00;
                C27643CzE c27643CzE10 = c25714C6l9.A01;
                str3 = "settingFlowLogger";
                if (c27643CzE10 != null) {
                    boolean zIsOngoingFlow = AbstractC93744aC.A0O(c27643CzE10.A06).isOngoingFlow(c27643CzE10.A02);
                    C27643CzE c27643CzE11 = c25714C6l9.A01;
                    if (zIsOngoingFlow) {
                        if (c27643CzE11 != null) {
                            c27643CzE11.A01("DELETE_BACKUP_TRY_LATER");
                            userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27643CzE11.A06);
                            j2 = c27643CzE11.A02;
                            userFlowLoggerA0O2.flowEndFail(j2, "DELETE_BACKUP_TRY_LATER", null);
                            return C0Es.A00;
                        }
                    } else if (c27643CzE11 != null) {
                        UserFlowLogger userFlowLoggerA0O4 = AbstractC93744aC.A0O(c27643CzE11.A06);
                        j2 = c27643CzE11.A05;
                        userFlowLoggerA0O4.flowMarkPoint(j2, "DELETE_BACKUP_TRY_LATER");
                        userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27643CzE11.A06);
                        userFlowLoggerA0O2.flowEndFail(j2, "DELETE_BACKUP_TRY_LATER", null);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 31:
                C25714C6l c25714C6l10 = (C25714C6l) this.A00;
                C27643CzE c27643CzE12 = c25714C6l10.A01;
                str = "settingFlowLogger";
                if (c27643CzE12 != null) {
                    boolean zIsOngoingFlow2 = AbstractC93744aC.A0O(c27643CzE12.A06).isOngoingFlow(c27643CzE12.A02);
                    str3 = "viewData";
                    C27643CzE c27643CzE13 = c25714C6l10.A01;
                    if (zIsOngoingFlow2) {
                        if (c27643CzE13 != null) {
                            c27643CzE13.A01("DELETE_BACKUP_RETRY");
                            encryptedBackupsSettingFragmentViewData3 = c25714C6l10.A03;
                            if (encryptedBackupsSettingFragmentViewData3 != null) {
                                c27643CzE2 = c25714C6l10.A01;
                                break;
                            }
                            C24750yX.A0O(str3);
                        }
                    } else if (c27643CzE13 != null) {
                        AbstractC93744aC.A0O(c27643CzE13.A06).flowMarkPoint(c27643CzE13.A05, "DELETE_BACKUP_RETRY");
                        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData10 = c25714C6l10.A03;
                        if (encryptedBackupsSettingFragmentViewData10 != null) {
                            Context contextRequireContext9 = c25714C6l10.requireContext();
                            C27643CzE c27643CzE14 = c25714C6l10.A01;
                            if (c27643CzE14 != null) {
                                AbstractC42681u7.A02(null, null, new C22378Ake(contextRequireContext9, c27643CzE14, encryptedBackupsSettingFragmentViewData10, (InterfaceC09350Kg) null, 12), AbstractC93754aD.A10(), 3);
                                return C0Es.A00;
                            }
                        }
                        C24750yX.A0O(str3);
                    }
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 32:
                C25714C6l c25714C6l11 = (C25714C6l) this.A00;
                C27643CzE c27643CzE15 = c25714C6l11.A01;
                if (c27643CzE15 != null) {
                    AbstractC93744aC.A0O(c27643CzE15.A06).flowMarkPoint(c27643CzE15.A03, "SETTING_GOOGLE_STORAGE_TURN_OFF_CONFIRM");
                    c43081upA10 = AbstractC93754aD.A10();
                    i = 5;
                    obj = c25714C6l11;
                    C22494AmY.A02(obj, c43081upA10, i);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c27643CzE3 = ((C25714C6l) this.A00).A01;
                if (c27643CzE3 != null) {
                    str4 = "SETTING_GOOGLE_STORAGE_TURN_OFF_CANCEL";
                    AbstractC93744aC.A0O(c27643CzE3.A06).flowEndCancel(c27643CzE3.A03, str4);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 34:
                c27643CzE3 = ((C25714C6l) this.A00).A01;
                if (c27643CzE3 != null) {
                    str4 = "SETTING_GOOGLE_STORAGE_TURN_OFF_TRY_LATER";
                    AbstractC93744aC.A0O(c27643CzE3.A06).flowEndCancel(c27643CzE3.A03, str4);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C25714C6l c25714C6l12 = (C25714C6l) this.A00;
                C27643CzE c27643CzE16 = c25714C6l12.A01;
                if (c27643CzE16 != null) {
                    AbstractC93744aC.A0O(c27643CzE16.A06).flowMarkPoint(c27643CzE16.A03, "SETTING_GOOGLE_STORAGE_TURN_OFF_RETRY");
                    c43081upA10 = AbstractC93754aD.A10();
                    i = 6;
                    obj = c25714C6l12;
                    C22494AmY.A02(obj, c43081upA10, i);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 36:
                C25714C6l c25714C6l13 = (C25714C6l) this.A00;
                C27643CzE c27643CzE17 = c25714C6l13.A01;
                if (c27643CzE17 != null) {
                    AbstractC93744aC.A0O(c27643CzE17.A06).flowMarkPoint(c27643CzE17.A04, "OPTOUT_BACKUP_CONFIRM_TURN_OFF");
                    c43081upA10 = AbstractC93754aD.A10();
                    i = 7;
                    obj = c25714C6l13;
                    C22494AmY.A02(obj, c43081upA10, i);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c27643CzE4 = ((C25714C6l) this.A00).A01;
                if (c27643CzE4 != null) {
                    str5 = "OPTOUT_BACKUP_CONFIRM_CANCEL";
                    UserFlowLogger userFlowLoggerA0O5 = AbstractC93744aC.A0O(c27643CzE4.A06);
                    j = c27643CzE4.A04;
                    userFlowLoggerA0O5.flowMarkPoint(j, str5);
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27643CzE4.A06);
                    userFlowLoggerA0O.flowEndCancel(j, CancelReason.USER_CANCELLED);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c27643CzE4 = ((C25714C6l) this.A00).A01;
                if (c27643CzE4 != null) {
                    str5 = "OPTOUT_BACKUP_TRY_LATER";
                    UserFlowLogger userFlowLoggerA0O52 = AbstractC93744aC.A0O(c27643CzE4.A06);
                    j = c27643CzE4.A04;
                    userFlowLoggerA0O52.flowMarkPoint(j, str5);
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27643CzE4.A06);
                    userFlowLoggerA0O.flowEndCancel(j, CancelReason.USER_CANCELLED);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25714C6l c25714C6l14 = (C25714C6l) this.A00;
                C27643CzE c27643CzE18 = c25714C6l14.A01;
                if (c27643CzE18 != null) {
                    AbstractC93744aC.A0O(c27643CzE18.A06).flowMarkPoint(c27643CzE18.A04, "OPTOUT_BACKUP_RETRY");
                    c43081upA10 = AbstractC93754aD.A10();
                    i = 8;
                    obj = c25714C6l14;
                    C22494AmY.A02(obj, c43081upA10, i);
                    return C0Es.A00;
                }
                str3 = "settingFlowLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c43081upA10 = AbstractC93754aD.A10();
                i = 9;
                obj = this.A00;
                C22494AmY.A02(obj, c43081upA10, i);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25714C6l c25714C6l15 = (C25714C6l) this.A00;
                D9I d9i = c25714C6l15.A04;
                str = "messageExpirationLogger";
                if (d9i != null) {
                    d9i.A07("SETTINGS_TOGGLE_DISABLE_CANCELLED");
                    D9I d9i2 = c25714C6l15.A04;
                    if (d9i2 != null) {
                        d9i2.A02();
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C26884Cl8((C6G) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C26885Cl9((C6G) this.A00);
            case 47:
                AbstractC272018e.A05(147781);
                C6G c6g = (C6G) this.A00;
                Application applicationA072 = AbstractC22355AkG.A07(c6g);
                FbUserSession fbUserSession5 = c6g.A00;
                if (fbUserSession5 != null) {
                    C24750yX.A0G(applicationA072, 1);
                    DGZ dgz = new DGZ();
                    dgz.A00 = applicationA072;
                    dgz.A01 = fbUserSession5;
                    dgy = dgz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return dgy;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC272018e.A05(67911);
                return new C471725o(((EncryptedBackupsSettingFragmentViewData) this.A00).A01, FbInjector.A00());
        }
    }
}
