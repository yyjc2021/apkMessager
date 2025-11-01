package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.business.plugins.automations.mesettings.BusinessAutomationSettings;
import com.facebook.messaging.business.plugins.leadoutcomes.leadformsettings.LeadFormSettings;
import com.facebook.messaging.business.plugins.responsivenesstracker.mesettings.ResponsivenessTrackerSetting;
import com.facebook.messaging.business.plugins.suggestedreply.settings.mesettings.SuggestedReplyMeSettings;
import com.facebook.messaging.business.plugins.suggestedreply.settings.mesettings.SuggestedReplySettingsActivity;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSettingActivity;
import com.facebook.messaging.nativepagereply.plugins.datapermissions.mesettings.BusinessInboxDataPermissionsSetting;
import com.facebook.messaging.nativepagereply.plugins.faq.mesettings.BusinessInboxFAQSetting;
import com.facebook.messaging.nativepagereply.plugins.savedreplies.mesettings.BusinessInboxSavedRepliesSetting;
import com.facebook.messaging.nativepagereply.plugins.toolstab.mesettings.BusinessInboxToolsTabSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34738GeV implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public BusinessAutomationSettings A06;
    public LeadFormSettings A07;
    public ResponsivenessTrackerSetting A08;
    public SuggestedReplyMeSettings A09;
    public BusinessInboxDataPermissionsSetting A0A;
    public BusinessInboxFAQSetting A0B;
    public BusinessInboxSavedRepliesSetting A0C;
    public BusinessInboxToolsTabSetting A0D;
    public C1YE A0E;
    public InterfaceC36308HNj A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0824 A[Catch: Exception -> 0x0835, all -> 0x083b, TRY_ENTER, TryCatch #10 {all -> 0x083b, blocks: (B:370:0x07c0, B:372:0x07c4, B:374:0x07ca, B:388:0x07ff, B:390:0x0814, B:393:0x0827, B:394:0x082b, B:392:0x0824, B:375:0x07cf, B:377:0x07d5, B:379:0x07d9, B:380:0x07de, B:386:0x07f7, B:383:0x07e4, B:385:0x07f4, B:398:0x0831, B:399:0x0834, B:401:0x0836, B:402:0x083a), top: B:447:0x07b4, outer: #1, inners: #5 }] */
    /* JADX WARN: Type inference failed for: r8v10, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r8v11, types: [int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v24, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v43, types: [X.G7d] */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r8v75 */
    /* JADX WARN: Type inference failed for: r8v76 */
    /* JADX WARN: Type inference failed for: r8v77 */
    /* JADX WARN: Type inference failed for: r8v8, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r8v95 */
    /* JADX WARN: Type inference failed for: r8v96 */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        C1YE c1ye;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        GLA glaA02;
        long j2;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        Boolean boolBZU2;
        boolean zBooleanValue3;
        Boolean bool3;
        InterfaceC90164Io interfaceC90164IoA08;
        Object obj3;
        InterfaceC90164Io interfaceC90164Io;
        Boolean boolBZU3;
        boolean zA00;
        Boolean bool4;
        ?? r8;
        Object obj4;
        InterfaceC90164Io interfaceC90164Io2;
        Boolean boolBZU4;
        boolean zA002;
        Boolean bool5;
        Object obj5;
        InterfaceC90164Io interfaceC90164Io3;
        Boolean boolBZU5;
        boolean zBooleanValue4;
        Boolean bool6;
        InterfaceC90164Io interfaceC90164IoA082;
        Object obj6;
        InterfaceC90164Io interfaceC90164Io4;
        Boolean boolBZU6;
        boolean zA003;
        Boolean bool7;
        ?? r82;
        Object obj7;
        ?? r83;
        Boolean boolBZU7;
        ?? r84;
        boolean zBooleanValue5;
        Boolean bool8;
        Object obj8;
        Boolean boolBZU8;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = this.A0E;
        String strA1F = ECF.A1F(c1ye2);
        try {
            try {
                try {
                    if (str.equals("SuggestedReply")) {
                        if (this.A0J == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A0E;
                            c1ye.A02("messaging.business.suggestedreply.settings.mesettings.SuggestedReplyMeSettings");
                            try {
                                try {
                                    C4H2 c4h2 = this.A04;
                                    if (c4h2 == null || (boolBZU8 = c4h2.BZU("com.facebook.messaging.business.plugins.suggestedreply.settings.SuggestedReplySettingsKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        int i3 = FR9.A00;
                                        if (i3 != i2 || (bool8 = FR9.A01) == null) {
                                            if (FR9.A01 == null || i3 != i2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.business.suggestedreply.settings.SuggestedReplySettingsKillSwitch");
                                                try {
                                                    try {
                                                        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                                                        r84 = (G7d) C272118f.A01(101350);
                                                        FR9.A01 = Boolean.valueOf(((G6L) C272118f.A01(100668)).A00(fbUserSessionA06, false) || r84.A00(fbUserSessionA06));
                                                        FR9.A00 = i2;
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue5 = FR9.A01.booleanValue();
                                        } else {
                                            zBooleanValue5 = bool8.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue5 = boolBZU8.booleanValue();
                                    }
                                    if (zBooleanValue5) {
                                        r84 = this.A03;
                                        AbstractC272018e.A05(68105);
                                        if (!C34601eJ.A00(r84)) {
                                            SuggestedReplyMeSettings suggestedReplyMeSettings = new SuggestedReplyMeSettings();
                                            suggestedReplyMeSettings.A01 = C271918d.A00(99786);
                                            suggestedReplyMeSettings.A00 = r84;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A09 = suggestedReplyMeSettings;
                                            obj8 = C1Y5.A02;
                                            r82 = r84;
                                        }
                                        this.A0J = obj8;
                                        C18P.A17(c1ye);
                                    }
                                    obj8 = C1Y5.A03;
                                    r82 = r84;
                                    this.A0J = obj8;
                                    C18P.A17(c1ye);
                                } catch (Exception e2) {
                                    this.A0J = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0J != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.business.suggestedreply.settings.mesettings.SuggestedReplyMeSettings", strA1F);
                            SuggestedReplyMeSettings suggestedReplyMeSettings2 = this.A09;
                            Context context = this.A00;
                            suggestedReplyMeSettings2.A01.get();
                            String string = context.getString(2132033718);
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6J;
                            Intent intentA0E = C18N.A0E(context, SuggestedReplySettingsActivity.class);
                            intentA0E.putExtra(AbstractC36434HSp.A00(56), EnumC40056IzW.PREFERENCES);
                            glaA02 = GPK.A00(intentA0E, enumC34131dQ, Gv5.A03(suggestedReplyMeSettings2, 18), string);
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    InterfaceC90164Io interfaceC90164Io5 = r82;
                    if (str.equals("BusinessInboxFAQ")) {
                        InterfaceC90164Io interfaceC90164Io6 = r82;
                        if (this.A0L == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A0E;
                            c1ye.A02("messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSetting");
                            try {
                                try {
                                    C4H2 c4h22 = this.A04;
                                    if (c4h22 == null || (boolBZU7 = c4h22.BZU("com.facebook.messaging.nativepagereply.plugins.faq.NativepagereplyFaqKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        zA003 = (AnonymousClass236.A00 != i4 || (bool7 = AnonymousClass236.A01) == null) ? AnonymousClass236.A00(c1ye, atomicIntegerA15, i4) : bool7.booleanValue();
                                    } else {
                                        zA003 = boolBZU7.booleanValue();
                                    }
                                    if (zA003) {
                                        Context context2 = this.A00;
                                        FbUserSession fbUserSession = this.A03;
                                        C24750yX.A0G(fbUserSession, 1);
                                        r82 = 68091;
                                        r83 = 68091;
                                        r82 = 68091;
                                        C271918d c271918dA00 = C271918d.A00(68091);
                                        AbstractC272018e.A05(68105);
                                        if (!C34601eJ.A00(fbUserSession)) {
                                            c271918dA00.get();
                                            if (AnonymousClass237.A00()) {
                                                InterfaceC36308HNj interfaceC36308HNj = this.A0F;
                                                C24750yX.A0H(context2, 1, interfaceC36308HNj);
                                                BusinessInboxFAQSetting businessInboxFAQSetting = new BusinessInboxFAQSetting();
                                                businessInboxFAQSetting.A00 = context2;
                                                businessInboxFAQSetting.A05 = interfaceC36308HNj;
                                                businessInboxFAQSetting.A01 = fbUserSession;
                                                businessInboxFAQSetting.A04 = C273318u.A01(context2, 66270);
                                                businessInboxFAQSetting.A03 = C18N.A0L();
                                                businessInboxFAQSetting.A02 = C273318u.A00(68091);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0B = businessInboxFAQSetting;
                                                obj7 = C1Y5.A02;
                                            }
                                            this.A0L = obj7;
                                            C18P.A17(c1ye);
                                            interfaceC90164Io6 = r83;
                                        }
                                    }
                                    obj7 = C1Y5.A03;
                                    r83 = r82;
                                    this.A0L = obj7;
                                    C18P.A17(c1ye);
                                    interfaceC90164Io6 = r83;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                this.A0L = C1Y5.A03;
                                throw e3;
                            }
                        }
                        interfaceC90164Io5 = interfaceC90164Io6;
                        if (this.A0L != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSetting", strA1F);
                            BusinessInboxFAQSetting businessInboxFAQSetting2 = this.A0B;
                            AbstractC272018e.A05(99786);
                            FbUserSession fbUserSession2 = businessInboxFAQSetting2.A01;
                            GE2 ge2 = (GE2) AbstractC29061Hl.A06(fbUserSession2, 67625);
                            C179398by c179398by = (C179398by) AbstractC29061Hl.A06(fbUserSession2, 66612);
                            ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
                            String str2 = viewerContext != null ? viewerContext.mUserId : null;
                            AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = c179398by.A00().A01;
                            boolean z = automatedResponseCustomQuestionSettingModel != null ? automatedResponseCustomQuestionSettingModel.A02 : false;
                            boolean zA004 = BusinessInboxFAQSetting.A00(businessInboxFAQSetting2, str2);
                            FbUserSession fbUserSession3 = ge2.A00;
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1648));
                            if (c62112rgA0A.isSampled()) {
                                C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                                C30531ERk c30531ERk = new C30531ERk();
                                c30531ERk.A03("is_faq_turned_on", Boolean.valueOf(z));
                                ECH.A1F(c30531ERk, zA004);
                                C62112rg.A03(c30531ERk, c62112rgA0A, fbUserSession3);
                            }
                            String strA0t = C18N.A0t(businessInboxFAQSetting2.A00, 2132022538);
                            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A28;
                            Intent intentPutExtra = C18N.A0E(businessInboxFAQSetting2.A00, BusinessInboxFAQSettingActivity.class).putExtra("faq_creation_activity_entry_point", "me_settings");
                            C24750yX.A0C(intentPutExtra);
                            C109295Ay c109295AyA00 = BusinessInboxFAQSetting.A00(businessInboxFAQSetting2, str2) ? C109295Ay.A00((MigColorScheme) C273318u.A05(businessInboxFAQSetting2.A00, 66203)) : null;
                            C35581Gui c35581Gui = new C35581Gui(ge2, businessInboxFAQSetting2, str2, z, zA004);
                            Integer num = C0RG.A00;
                            GRY gryA00 = GRY.A00();
                            gryA00.A02(strA0t);
                            gryA00.A00 = enumC34131dQ2;
                            gryA00.A03 = c109295AyA00;
                            gryA00.A09 = null;
                            glaA02 = GLA.A00(gryA00, new Gv3(14, c35581Gui, intentPutExtra, num));
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    InterfaceC90164Io interfaceC90164IoA083 = interfaceC90164Io5;
                    if (str.equals("ResponsivenessTracker")) {
                        InterfaceC90164Io interfaceC90164Io7 = interfaceC90164Io5;
                        if (this.A0I == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A0E;
                            c1ye.A02("messaging.business.responsivenesstracker.mesettings.ResponsivenessTrackerSetting");
                            try {
                                try {
                                    C4H2 c4h23 = this.A04;
                                    if (c4h23 == null || (boolBZU6 = c4h23.BZU("com.facebook.messaging.business.plugins.responsivenesstracker.BusinessResponsivenesstrackerKillSwitch")) == null) {
                                        int i5 = C1Y5.A00;
                                        int i6 = FR8.A00;
                                        if (i6 != i5 || (bool6 = FR8.A01) == null) {
                                            InterfaceC90164Io interfaceC90164Io8 = interfaceC90164Io5;
                                            if (FR8.A01 == null || i6 != i5) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.business.responsivenesstracker.BusinessResponsivenesstrackerKillSwitch");
                                                try {
                                                    try {
                                                        InterfaceC90164Io interfaceC90164IoA084 = C1CO.A08();
                                                        FR8.A01 = C18P.A0b(interfaceC90164IoA084, 36317487540744796L);
                                                        FR8.A00 = i5;
                                                    } catch (Exception e4) {
                                                        throw e4;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue4 = FR8.A01.booleanValue();
                                            interfaceC90164IoA082 = interfaceC90164Io8;
                                        } else {
                                            zBooleanValue4 = bool6.booleanValue();
                                            interfaceC90164IoA082 = interfaceC90164Io5;
                                        }
                                    } else {
                                        zBooleanValue4 = boolBZU6.booleanValue();
                                        interfaceC90164IoA082 = interfaceC90164Io5;
                                    }
                                    if (zBooleanValue4) {
                                        Context context3 = this.A00;
                                        FbUserSession fbUserSession4 = this.A03;
                                        C24750yX.A0G(fbUserSession4, 1);
                                        boolean zA1O = C18P.A1O();
                                        C271918d c271918dA002 = C271918d.A00(68105);
                                        if (zA1O) {
                                            c271918dA002.get();
                                            if (!C34601eJ.A00(fbUserSession4)) {
                                                interfaceC90164IoA082 = C1CO.A08();
                                                if (C18N.A1X(interfaceC90164IoA082, 36317487540744796L)) {
                                                    C24750yX.A0G(context3, 1);
                                                    ResponsivenessTrackerSetting responsivenessTrackerSetting = new ResponsivenessTrackerSetting();
                                                    responsivenessTrackerSetting.A00 = context3;
                                                    responsivenessTrackerSetting.A01 = fbUserSession4;
                                                    responsivenessTrackerSetting.A02 = ((FbUserSessionImpl) fbUserSession4).A00;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A08 = responsivenessTrackerSetting;
                                                    obj6 = C1Y5.A02;
                                                    interfaceC90164Io4 = interfaceC90164IoA082;
                                                }
                                                this.A0I = obj6;
                                                C18P.A17(c1ye);
                                                interfaceC90164Io7 = interfaceC90164Io4;
                                            }
                                        }
                                    }
                                    obj6 = C1Y5.A03;
                                    interfaceC90164Io4 = interfaceC90164IoA082;
                                    this.A0I = obj6;
                                    C18P.A17(c1ye);
                                    interfaceC90164Io7 = interfaceC90164Io4;
                                } catch (Exception e5) {
                                    this.A0I = C1Y5.A03;
                                    throw e5;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        interfaceC90164IoA083 = interfaceC90164Io7;
                        if (this.A0I != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.business.responsivenesstracker.mesettings.ResponsivenessTrackerSetting", strA1F);
                            ResponsivenessTrackerSetting responsivenessTrackerSetting2 = this.A08;
                            AbstractC272018e.A05(99786);
                            glaA02 = GPK.A00(C18Q.A07(AbstractC10760Rg.A0k(AbstractC93724aA.A00(341), "responsive_tracker?page_id=", responsivenessTrackerSetting2.A02)), EnumC34131dQ.A6q, null, C18N.A0t(responsivenessTrackerSetting2.A00, 2132031737));
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    InterfaceC90164Io interfaceC90164Io9 = interfaceC90164IoA083;
                    if (str.equals("BusinessInboxSavedReplies")) {
                        InterfaceC90164Io interfaceC90164Io10 = interfaceC90164IoA083;
                        if (this.A0M == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A0E;
                            String strA00 = AbstractC165597oP.A00(88);
                            c1ye.A02("messaging.nativepagereply.savedreplies.mesettings.BusinessInboxSavedRepliesSetting");
                            try {
                                try {
                                    C4H2 c4h24 = this.A04;
                                    if (c4h24 == null || (boolBZU5 = c4h24.BZU(strA00)) == null) {
                                        int i7 = C1Y5.A00;
                                        zA002 = (AbstractC180108dR.A00 != i7 || (bool5 = AbstractC180108dR.A01) == null) ? AbstractC180108dR.A00(c1ye, atomicIntegerA15, i7) : bool5.booleanValue();
                                    } else {
                                        zA002 = boolBZU5.booleanValue();
                                    }
                                    if (zA002) {
                                        Context context4 = this.A00;
                                        FbUserSession fbUserSession5 = this.A03;
                                        C24750yX.A0G(fbUserSession5, 1);
                                        AbstractC272018e.A05(68105);
                                        if (!C34601eJ.A00(fbUserSession5)) {
                                            C272118f.A01(100696);
                                            if (C18P.A1O()) {
                                                interfaceC90164IoA083 = C1CO.A08();
                                                if (C18N.A1X(interfaceC90164IoA083, 36315245568861785L)) {
                                                    C24750yX.A0G(context4, 1);
                                                    BusinessInboxSavedRepliesSetting businessInboxSavedRepliesSetting = new BusinessInboxSavedRepliesSetting();
                                                    businessInboxSavedRepliesSetting.A00 = context4;
                                                    businessInboxSavedRepliesSetting.A01 = fbUserSession5;
                                                    businessInboxSavedRepliesSetting.A02 = C273318u.A00(100695);
                                                    businessInboxSavedRepliesSetting.A04 = C273518x.A00(100955);
                                                    businessInboxSavedRepliesSetting.A03 = C18N.A0L();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A0C = businessInboxSavedRepliesSetting;
                                                    obj5 = C1Y5.A02;
                                                    interfaceC90164Io3 = interfaceC90164IoA083;
                                                }
                                                this.A0M = obj5;
                                                C18P.A17(c1ye);
                                                interfaceC90164Io10 = interfaceC90164Io3;
                                            }
                                        }
                                    }
                                    obj5 = C1Y5.A03;
                                    interfaceC90164Io3 = interfaceC90164IoA083;
                                    this.A0M = obj5;
                                    C18P.A17(c1ye);
                                    interfaceC90164Io10 = interfaceC90164Io3;
                                } catch (Exception e6) {
                                    this.A0M = C1Y5.A03;
                                    throw e6;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        interfaceC90164Io9 = interfaceC90164Io10;
                        if (this.A0M != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.nativepagereply.savedreplies.mesettings.BusinessInboxSavedRepliesSetting", strA1F);
                            BusinessInboxSavedRepliesSetting businessInboxSavedRepliesSetting2 = this.A0C;
                            FbUserSession fbUserSession6 = businessInboxSavedRepliesSetting2.A01;
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession6;
                            C28051Cd c28051CdA01 = C23A.A01(fbUserSessionImpl.A00, fbUserSessionImpl.A01);
                            C24750yX.A0C(c28051CdA01);
                            C272118f.A01(100696);
                            if (C18P.A1O()) {
                                boolean z2 = C18N.A1X(C1CO.A08(), 36318711606491205L);
                                boolean z3 = false;
                                if (z2 && !C273418w.A0B(businessInboxSavedRepliesSetting2.A03).Ac7(c28051CdA01, false)) {
                                    z3 = true;
                                }
                                C273418w.A0G(businessInboxSavedRepliesSetting2.A04);
                                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_save_reply_setting_impression");
                                if (c62112rgA0A2.isSampled()) {
                                    C62112rg.A06(c62112rgA0A2, "business__inbox__saved__replies");
                                    ES5 es5 = new ES5();
                                    ECH.A1F(es5, z3);
                                    C34419GQl.A01(es5, c62112rgA0A2, fbUserSession6);
                                }
                                GRY gryA002 = GRY.A00();
                                GRY.A01(businessInboxSavedRepliesSetting2.A00, gryA002, 2132032588);
                                gryA002.A00 = EnumC34131dQ.A52;
                                gryA002.A03 = !z3 ? null : C109295Ay.A00((MigColorScheme) C273318u.A05(businessInboxSavedRepliesSetting2.A00, 66203));
                                glaA02 = GLA.A00(gryA002, new C35575Guc(3, businessInboxSavedRepliesSetting2, z3));
                                j2 = c1ye2.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                        }
                        return glaA02;
                    }
                    InterfaceC90164Io interfaceC90164Io11 = interfaceC90164Io9;
                    if (str.equals("ToolsTab")) {
                        InterfaceC90164Io interfaceC90164Io12 = interfaceC90164Io9;
                        if (this.A0N == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A0E;
                            String strA002 = C18M.A00(20);
                            c1ye.A02("messaging.nativepagereply.toolstab.mesettings.BusinessInboxToolsTabSetting");
                            try {
                                try {
                                    C4H2 c4h25 = this.A04;
                                    if (c4h25 == null || (boolBZU4 = c4h25.BZU(strA002)) == null) {
                                        int i8 = C1Y5.A00;
                                        if (AbstractC34591eI.A00 != i8 || (bool4 = AbstractC34591eI.A01) == null) {
                                            zA00 = AbstractC34591eI.A00(c1ye, atomicIntegerA15, i8);
                                            r8 = i8;
                                        } else {
                                            zA00 = bool4.booleanValue();
                                            r8 = i8;
                                        }
                                    } else {
                                        zA00 = boolBZU4.booleanValue();
                                        r8 = c4h25;
                                    }
                                    if (zA00) {
                                        Context context5 = this.A00;
                                        r8 = this.A03;
                                        C24750yX.A0G(r8, 1);
                                        AbstractC272018e.A05(68105);
                                        if (C34601eJ.A00(r8)) {
                                            C0X0 c0x0 = this.A01;
                                            C24750yX.A0H(context5, 1, c0x0);
                                            BusinessInboxToolsTabSetting businessInboxToolsTabSetting = new BusinessInboxToolsTabSetting();
                                            businessInboxToolsTabSetting.A00 = context5;
                                            businessInboxToolsTabSetting.A01 = c0x0;
                                            businessInboxToolsTabSetting.A02 = r8;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0D = businessInboxToolsTabSetting;
                                            obj4 = C1Y5.A02;
                                            interfaceC90164Io2 = r8;
                                        }
                                        this.A0N = obj4;
                                        C18P.A17(c1ye);
                                        interfaceC90164Io12 = interfaceC90164Io2;
                                    }
                                    obj4 = C1Y5.A03;
                                    interfaceC90164Io2 = r8;
                                    this.A0N = obj4;
                                    C18P.A17(c1ye);
                                    interfaceC90164Io12 = interfaceC90164Io2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e7) {
                                this.A0N = C1Y5.A03;
                                throw e7;
                            }
                        }
                        interfaceC90164Io11 = interfaceC90164Io12;
                        if (this.A0N != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.nativepagereply.toolstab.mesettings.BusinessInboxToolsTabSetting", strA1F);
                            BusinessInboxToolsTabSetting businessInboxToolsTabSetting2 = this.A0D;
                            AbstractC272018e.A05(99786);
                            C34390GLn c34390GLn = (C34390GLn) AbstractC272018e.A05(101357);
                            FbUserSession fbUserSession7 = businessInboxToolsTabSetting2.A02;
                            C62112rg c62112rgA0A3 = C18O.A0A(AbstractC22354AkF.A04(fbUserSession7, 0), C18M.A00(1685));
                            if (c62112rgA0A3.isSampled()) {
                                C62112rg.A06(c62112rgA0A3, "biim_tools_tab");
                                ES8 es8 = new ES8();
                                ECH.A1F(es8, false);
                                C62112rg.A03(es8, c62112rgA0A3, fbUserSession7);
                            }
                            glaA02 = GPK.A00(C18Q.A07(AbstractC76793hO.A00(158)), EnumC34131dQ.A1I, new Gv2(businessInboxToolsTabSetting2, c34390GLn, 20), C18N.A0t(businessInboxToolsTabSetting2.A00, 2132034643));
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    InterfaceC90164Io interfaceC90164Io13 = interfaceC90164Io11;
                    if (str.equals("BusinessInboxDataPermissions")) {
                        InterfaceC90164Io interfaceC90164Io14 = interfaceC90164Io11;
                        if (this.A0K == null) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1ye = this.A0E;
                                c1ye.A02("messaging.nativepagereply.datapermissions.mesettings.BusinessInboxDataPermissionsSetting");
                                try {
                                    C4H2 c4h26 = this.A04;
                                    if (c4h26 == null || (boolBZU3 = c4h26.BZU("com.facebook.messaging.nativepagereply.plugins.datapermissions.NativepagereplyDatapermissionsKillSwitch")) == null) {
                                        ?? r85 = C1Y5.A00;
                                        int i9 = AbstractC32602FRa.A00;
                                        if (i9 != r85 || (bool3 = AbstractC32602FRa.A01) == null) {
                                            if (AbstractC32602FRa.A01 == null || i9 != r85) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A03("messaging.nativepagereply.datapermissions.NativepagereplyDatapermissionsKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC32602FRa.A01 = true;
                                                        AbstractC32602FRa.A00 = r85;
                                                    } finally {
                                                    }
                                                } catch (Exception e8) {
                                                    throw e8;
                                                }
                                            }
                                            zBooleanValue3 = AbstractC32602FRa.A01.booleanValue();
                                            interfaceC90164IoA08 = r85;
                                        } else {
                                            zBooleanValue3 = bool3.booleanValue();
                                            interfaceC90164IoA08 = r85;
                                        }
                                    } else {
                                        zBooleanValue3 = boolBZU3.booleanValue();
                                        interfaceC90164IoA08 = interfaceC90164Io11;
                                    }
                                    if (zBooleanValue3) {
                                        Context context6 = this.A00;
                                        FbUserSession fbUserSession8 = this.A03;
                                        C24750yX.A0G(fbUserSession8, 1);
                                        AbstractC272018e.A05(147897);
                                        if (C18P.A1O()) {
                                            interfaceC90164IoA08 = C1CO.A08();
                                            if (C18N.A1X(interfaceC90164IoA08, 36320768895763238L)) {
                                                C24750yX.A0G(context6, 1);
                                                BusinessInboxDataPermissionsSetting businessInboxDataPermissionsSetting = new BusinessInboxDataPermissionsSetting();
                                                businessInboxDataPermissionsSetting.A00 = context6;
                                                businessInboxDataPermissionsSetting.A01 = fbUserSession8;
                                                businessInboxDataPermissionsSetting.A02 = C273318u.A00(147904);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0A = businessInboxDataPermissionsSetting;
                                                obj3 = C1Y5.A02;
                                                interfaceC90164Io = interfaceC90164IoA08;
                                            }
                                            this.A0K = obj3;
                                            C18P.A17(c1ye);
                                            interfaceC90164Io14 = interfaceC90164Io;
                                        }
                                    }
                                    obj3 = C1Y5.A03;
                                    interfaceC90164Io = interfaceC90164IoA08;
                                    this.A0K = obj3;
                                    C18P.A17(c1ye);
                                    interfaceC90164Io14 = interfaceC90164Io;
                                } catch (Exception e9) {
                                    this.A0K = C1Y5.A03;
                                    throw e9;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        interfaceC90164Io13 = interfaceC90164Io14;
                        if (this.A0K != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.nativepagereply.datapermissions.mesettings.BusinessInboxDataPermissionsSetting", strA1F);
                            BusinessInboxDataPermissionsSetting businessInboxDataPermissionsSetting2 = this.A0A;
                            GRY gryA003 = GRY.A00();
                            GRY.A01(businessInboxDataPermissionsSetting2.A00, gryA003, 2132021326);
                            gryA003.A00 = EnumC34131dQ.A4P;
                            glaA02 = Gv5.A02(gryA003, businessInboxDataPermissionsSetting2, 65);
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    ?? r86 = interfaceC90164Io13;
                    if (str.equals("BusinessAutomations")) {
                        InterfaceC90164Io interfaceC90164Io15 = interfaceC90164Io13;
                        if (this.A0G == null) {
                            atomicIntegerA15.getAndIncrement();
                            ?? r87 = this.A0E;
                            r87.A02("messaging.business.automations.mesettings.BusinessAutomationSettings");
                            try {
                                try {
                                    C4H2 c4h27 = this.A04;
                                    if (c4h27 == null || (boolBZU2 = c4h27.BZU("com.facebook.messaging.business.plugins.automations.BusinessAutomationsKillSwitch")) == null) {
                                        int i10 = C1Y5.A00;
                                        int i11 = FR6.A00;
                                        if (i11 != i10 || (bool2 = FR6.A01) == null) {
                                            if (FR6.A01 == null || i11 != i10) {
                                                atomicIntegerA15.getAndIncrement();
                                                r87.A03("messaging.business.automations.BusinessAutomationsKillSwitch");
                                                try {
                                                    try {
                                                        FR6.A01 = true;
                                                        FR6.A00 = i10;
                                                    } finally {
                                                    }
                                                } catch (Exception e10) {
                                                    throw e10;
                                                }
                                            }
                                            zBooleanValue2 = FR6.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool2.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU2.booleanValue();
                                    }
                                    if (zBooleanValue2) {
                                        Context context7 = this.A00;
                                        FbUserSession fbUserSession9 = this.A03;
                                        if (C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession9, 1), 36322126105430610L)) {
                                            C24750yX.A0G(context7, 1);
                                            BusinessAutomationSettings businessAutomationSettings = new BusinessAutomationSettings();
                                            businessAutomationSettings.A00 = context7;
                                            businessAutomationSettings.A01 = fbUserSession9;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A06 = businessAutomationSettings;
                                            obj2 = C1Y5.A02;
                                        }
                                        this.A0G = obj2;
                                        C18P.A17(r87);
                                        interfaceC90164Io15 = r87;
                                    }
                                    obj2 = C1Y5.A03;
                                    this.A0G = obj2;
                                    C18P.A17(r87);
                                    interfaceC90164Io15 = r87;
                                } catch (Exception e11) {
                                    this.A0G = C1Y5.A03;
                                    throw e11;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j = r87.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        r86 = interfaceC90164Io15;
                        if (this.A0G != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.business.automations.mesettings.BusinessAutomationSettings", strA1F);
                            BusinessAutomationSettings businessAutomationSettings2 = this.A06;
                            GRY gryA004 = GRY.A00();
                            GRY.A01(businessAutomationSettings2.A00, gryA004, 2132019528);
                            gryA004.A00 = EnumC34131dQ.A28;
                            glaA02 = Gv5.A02(gryA004, businessAutomationSettings2, 16);
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return glaA02;
                    }
                    if (str.equals("lead_forms")) {
                        if (this.A0H == null) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                r86 = this.A0E;
                                r86.A02("messaging.business.leadoutcomes.leadformsettings.LeadFormSettings");
                                try {
                                    C4H2 c4h28 = this.A04;
                                    if (c4h28 == null || (boolBZU = c4h28.BZU("com.facebook.messaging.business.plugins.leadoutcomes.BusinessLeadoutcomesKillSwitch")) == null) {
                                        int i12 = C1Y5.A00;
                                        int i13 = FR7.A00;
                                        if (i13 != i12 || (bool = FR7.A01) == null) {
                                            if (FR7.A01 == null || i13 != i12) {
                                                atomicIntegerA15.getAndIncrement();
                                                r86.A03("messaging.business.leadoutcomes.BusinessLeadoutcomesKillSwitch");
                                                try {
                                                    try {
                                                        FR7.A01 = true;
                                                        FR7.A00 = i12;
                                                    } finally {
                                                    }
                                                } catch (Exception e12) {
                                                    throw e12;
                                                }
                                            }
                                            zBooleanValue = FR7.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU.booleanValue();
                                    }
                                    if (zBooleanValue) {
                                        Context context8 = this.A00;
                                        FbUserSession fbUserSession10 = this.A03;
                                        if (C18N.A1V(C1DO.A07, C1CO.A0B(fbUserSession10, 1), 36323470430195944L)) {
                                            C24750yX.A0G(context8, 1);
                                            LeadFormSettings leadFormSettings = new LeadFormSettings();
                                            leadFormSettings.A00 = context8;
                                            leadFormSettings.A01 = fbUserSession10;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A07 = leadFormSettings;
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0H = obj;
                                        C18P.A17(r86);
                                    }
                                    return glaA02;
                                } catch (Exception e13) {
                                    this.A0H = C1Y5.A03;
                                    throw e13;
                                }
                            } finally {
                                th = th;
                                if (!zA0F) {
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (this.A0H != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.business.leadoutcomes.leadformsettings.LeadFormSettings", strA1F);
                            LeadFormSettings leadFormSettings2 = this.A07;
                            GRY gryA005 = GRY.A00();
                            GRY.A01(leadFormSettings2.A00, gryA005, 2132019553);
                            gryA005.A00 = EnumC34131dQ.A2k;
                            glaA02 = Gv5.A02(gryA005, leadFormSettings2, 17);
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            return glaA02;
                        }
                    }
                    return null;
                } catch (Throwable th8) {
                    th = th8;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = 820237276;
                }
            } catch (Exception e14) {
                throw e14;
            }
        } finally {
            c1ye2.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A0E);
    }

    @Override // p000X.HQR
    public void dispose() {
        C18N.A19();
        ECI.A1R(this.A0E);
    }

    @Override // p000X.HQR
    public void init() {
        C18N.A19();
        ECI.A1Q(this.A0E);
    }
}
