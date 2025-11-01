package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.endtoendchats.PrivacySettingsEndToEndChats;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.improvedsecurityalerts.PrivacySettingsImprovedSecurityAlertsRow;
import com.facebook.messaging.authapplock.plugins.core.privacysettings.AppLockPrivacySettings;
import com.facebook.messaging.privacycheckup.plugins.privacysection.permanent.PrivacyCheckupPermanentEntrypointRow;
import com.facebook.messaging.wellbeing.harmfulcontent.safewebsitebrowsing.plugins.privacysettings.safewebsitebrowsingprivacysettings.SafeWebsiteBrowsingPrivacySettings;
import com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.plugins.privacysettings.scamsafetydetection.ScamSafetyDetectionPrivacySettings;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tdl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58852Tdl implements EAS {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public C1YE A05;
    public InterfaceC36308HNj A06;
    public String A07;
    public PrivacySettingsEndToEndChats A08;
    public PrivacySettingsImprovedSecurityAlertsRow A09;
    public AppLockPrivacySettings A0A;
    public PrivacyCheckupPermanentEntrypointRow A0B;
    public SafeWebsiteBrowsingPrivacySettings A0C;
    public ScamSafetyDetectionPrivacySettings A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:19:0x003d, B:21:0x004b, B:22:0x0064, B:18:0x003a, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:34:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC93724aA.A00(4);
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.endtoendchats.PrivacySettingsEndToEndChats");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC124295tE.A00 != i || (bool = AbstractC124295tE.A01) == null) ? AbstractC124295tE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (ECJ.A0F(fbUserSession).A03(fbUserSession, 79)) {
                            Context context = this.A01;
                            String str = this.A07;
                            C24750yX.A0J(context, str);
                            PrivacySettingsEndToEndChats privacySettingsEndToEndChats = new PrivacySettingsEndToEndChats();
                            privacySettingsEndToEndChats.A01 = fbUserSession;
                            privacySettingsEndToEndChats.A00 = context;
                            privacySettingsEndToEndChats.A02 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = privacySettingsEndToEndChats;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0E = obj;
                    }
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061 A[Catch: Exception -> 0x0066, all -> 0x006c, TryCatch #0 {Exception -> 0x0066, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:17:0x0039, B:19:0x004a, B:21:0x005c, B:23:0x0063, B:22:0x0061, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:35:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            String strA00 = AbstractC93724aA.A00(4);
            c1ye.A02("messaging.advancedcrypto.core.privacysettings.improvedsecurityalerts.PrivacySettingsImprovedSecurityAlertsRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC124295tE.A00 != i || (bool = AbstractC124295tE.A01) == null) ? AbstractC124295tE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        if (C18N.A1X(C1CO.A05(fbUserSession), 72341869333716813L)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, 2);
                            PrivacySettingsImprovedSecurityAlertsRow privacySettingsImprovedSecurityAlertsRow = new PrivacySettingsImprovedSecurityAlertsRow();
                            privacySettingsImprovedSecurityAlertsRow.A01 = fbUserSession;
                            privacySettingsImprovedSecurityAlertsRow.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A09 = privacySettingsImprovedSecurityAlertsRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0F = obj;
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0040, B:21:0x004f, B:23:0x0056, B:22:0x0054, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:35:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.authapplock.core.privacysettings.AppLockPrivacySettings");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.authapplock.plugins.core.AuthapplockCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58295T8g.A00 != i || (bool = AbstractC58295T8g.A01) == null) ? AbstractC58295T8g.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        if (Fi4.A00(context, fbUserSession)) {
                            C24750yX.A0H(context, 1, fbUserSession);
                            AppLockPrivacySettings appLockPrivacySettings = new AppLockPrivacySettings();
                            appLockPrivacySettings.A00 = context;
                            appLockPrivacySettings.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0A = appLockPrivacySettings;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078 A[Catch: Exception -> 0x007d, all -> 0x0083, TryCatch #1 {Exception -> 0x007d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:19:0x0051, B:21:0x0060, B:23:0x0073, B:25:0x007a, B:24:0x0078, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:37:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.privacycheckup.privacysection.permanent.PrivacyCheckupPermanentEntrypointRow");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.privacycheckup.plugins.privacysection.PrivacycheckupPrivacysectionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58308T8v.A00 != i || (bool = AbstractC58308T8v.A01) == null) ? AbstractC58308T8v.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(this.A03, 0);
                        AbstractC272018e.A05(68005);
                        if (C18N.A1X(C1CO.A08(), 36324428207969839L) && C18N.A1X(C1CO.A08(), 36324428208690742L)) {
                            Context context = this.A01;
                            String str = this.A07;
                            C24750yX.A0H(context, 1, str);
                            PrivacyCheckupPermanentEntrypointRow privacyCheckupPermanentEntrypointRow = new PrivacyCheckupPermanentEntrypointRow();
                            privacyCheckupPermanentEntrypointRow.A00 = context;
                            privacyCheckupPermanentEntrypointRow.A01 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0B = privacyCheckupPermanentEntrypointRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    private boolean A04() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.wellbeing.harmfulcontent.safewebsitebrowsing.privacysettings.safewebsitebrowsingprivacysettings.SafeWebsiteBrowsingPrivacySettings");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.harmfulcontent.safewebsitebrowsing.plugins.privacysettings.SafeBrowsingPrivacySettingsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57084Sdb.A00;
                        if (i2 != i || (bool = AbstractC57084Sdb.A01) == null) {
                            if (AbstractC57084Sdb.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.harmfulcontent.safewebsitebrowsing.privacysettings.SafeBrowsingPrivacySettingsKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(101287);
                                        AbstractC57084Sdb.A01 = Boolean.valueOf(C18N.A1X(C1CO.A0B(C18P.A0K(), 0), 36319480405572942L) || C18N.A1X(C1CO.A08(), 36319480405638479L));
                                        AbstractC57084Sdb.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57084Sdb.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue && (!C18P.A1O())) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0H(context, 1, fbUserSession);
                        SafeWebsiteBrowsingPrivacySettings safeWebsiteBrowsingPrivacySettings = new SafeWebsiteBrowsingPrivacySettings();
                        safeWebsiteBrowsingPrivacySettings.A00 = context;
                        safeWebsiteBrowsingPrivacySettings.A01 = fbUserSession;
                        safeWebsiteBrowsingPrivacySettings.A02 = C273318u.A00(81925);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0C = safeWebsiteBrowsingPrivacySettings;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0I = obj;
                } catch (Exception e2) {
                    this.A0I = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    private boolean A05() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A05;
            c1ye.A02("messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.privacysettings.scamsafetydetection.ScamSafetyDetectionPrivacySettings");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.plugins.privacysettings.OnDeviceSafetyDetectionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57086Sdd.A00;
                        if (i2 != i || (bool = AbstractC57086Sdd.A01) == null) {
                            if (AbstractC57086Sdd.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.privacysettings.OnDeviceSafetyDetectionKillSwitch");
                                try {
                                    try {
                                        C272118f.A01(68360);
                                        AbstractC57086Sdd.A01 = Boolean.valueOf(C18N.A1V(C1DO.A0A, C1CO.A05(C18P.A0K()), 72343368277239699L));
                                        AbstractC57086Sdd.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57086Sdd.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        C24750yX.A0G(context, 1);
                        ScamSafetyDetectionPrivacySettings scamSafetyDetectionPrivacySettings = new ScamSafetyDetectionPrivacySettings();
                        scamSafetyDetectionPrivacySettings.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0D = scamSafetyDetectionPrivacySettings;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0J = obj;
                } catch (Exception e2) {
                    this.A0J = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    @Override // p000X.EAS
    public List ALS(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A05;
        String strA0h = AbstractC56224RyX.A0h(c1ye);
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
                int i3 = A1N;
                if (A01()) {
                    i3 = A1N + 1;
                }
                int i4 = i3;
                if (A00()) {
                    i4 = i3 + 1;
                }
                int i5 = i4;
                if (A04()) {
                    i5 = i4 + 1;
                }
                int i6 = i5;
                if (A05()) {
                    i6 = i5 + 1;
                }
                int i7 = i6;
                if (A03()) {
                    i7 = i6 + 1;
                }
                this.A00 = i7;
                i2 = i7;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.authapplock.core.privacysettings.AppLockPrivacySettings", strA0h);
                    try {
                        ECI.A1E(c0Kf, this.A0A.A00(), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.advancedcrypto.core.privacysettings.improvedsecurityalerts.PrivacySettingsImprovedSecurityAlertsRow", strA0h);
                    PrivacySettingsImprovedSecurityAlertsRow privacySettingsImprovedSecurityAlertsRow = this.A09;
                    AbstractC272018e.A05(99787);
                    Context context = privacySettingsImprovedSecurityAlertsRow.A00;
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context), C58983TgB.A00, C18N.A0t(context, 2132030656), C18N.A0t(context, 2132030655), "improved_security_alerts"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.advancedcrypto.core.privacysettings.endtoendchats.PrivacySettingsEndToEndChats", strA0h);
                    PrivacySettingsEndToEndChats privacySettingsEndToEndChats = this.A08;
                    AbstractC272018e.A05(99787);
                    Context context2 = privacySettingsEndToEndChats.A00;
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context2), new C58984TgD(privacySettingsEndToEndChats, 0), C18N.A0t(context2, 2132030977), C18N.A0t(context2, 2132030976), "e2ee_chats"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.harmfulcontent.safewebsitebrowsing.privacysettings.safewebsitebrowsingprivacysettings.SafeWebsiteBrowsingPrivacySettings", strA0h);
                    SafeWebsiteBrowsingPrivacySettings safeWebsiteBrowsingPrivacySettings = this.A0C;
                    AbstractC272018e.A05(99787);
                    AbstractC272018e.A05(82248);
                    FbUserSession fbUserSession = safeWebsiteBrowsingPrivacySettings.A01;
                    boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession), 72341985297637469L);
                    Context context3 = safeWebsiteBrowsingPrivacySettings.A00;
                    String string = context3.getString(zA1X ? 2132030974 : 2132030981);
                    C24750yX.A0F(string);
                    String string2 = context3.getString(C18N.A1X(C1CO.A05(fbUserSession), 72341985297637469L) ? 2132030973 : 2132030980);
                    C24750yX.A0F(string2);
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context3), new C58984TgD(safeWebsiteBrowsingPrivacySettings, 5), string, string2, "safe_website_browsing"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                if (A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.safetyecosystem.authenticinteractions.ondevicesafetydetection.privacysettings.scamsafetydetection.ScamSafetyDetectionPrivacySettings", strA0h);
                    ScamSafetyDetectionPrivacySettings scamSafetyDetectionPrivacySettings = this.A0D;
                    AbstractC272018e.A05(99787);
                    Context context4 = scamSafetyDetectionPrivacySettings.A00;
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context4), Gv1.A00, C18N.A0t(context4, 2132032960), C18N.A0t(context4, 2132032959), "scam_detection"), arrayListA0u);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.privacycheckup.privacysection.permanent.PrivacyCheckupPermanentEntrypointRow", strA0h);
                    PrivacyCheckupPermanentEntrypointRow privacyCheckupPermanentEntrypointRow = this.A0B;
                    C271918d c271918dA00 = C271918d.A00(99787);
                    Context context5 = privacyCheckupPermanentEntrypointRow.A00;
                    String strA0t = C18N.A0t(context5, 2132027457);
                    String strA0t2 = C18N.A0t(context5, 2132027456);
                    c271918dA00.get();
                    ECI.A1E(c0Kf, C34350GJk.A00(TRw.A00(context5), new C58984TgD(privacyCheckupPermanentEntrypointRow, 4), strA0t, strA0t2, "privacy_checkups"), arrayListA0u);
                    C18P.A18(c1ye);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.EAS
    public void Bh9() {
        C18N.A19();
        AbstractC56225RyY.A1E(this.A05);
    }

    @Override // p000X.EAS
    public void DDt() {
        C18N.A19();
        AbstractC56224RyX.A0v(this.A05);
    }

    @Override // p000X.EAS
    public void DHE() {
        C18N.A19();
        AbstractC56224RyX.A0w(this.A05);
    }
}
