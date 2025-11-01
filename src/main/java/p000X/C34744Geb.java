package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.archivedchats.plugins.archivedchats.archivedchatsitem.ArchivedChatsSetting;
import com.facebook.messaging.facebookentrypoint.plugins.fbentrypoint.entrypoint.FacebookEntrypointImplementation;
import com.facebook.messaging.nativepagereply.plugins.homescreenshortcut.mesettings.HomeScreenShortcutMeSetting;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mesetting.pendingchatssetting.PendingChatsSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Geb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34744Geb implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public FacebookEntrypointImplementation A06;
    public HomeScreenShortcutMeSetting A07;
    public C1YE A08;
    public InterfaceC36308HNj A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public ArchivedChatsSetting A0E;
    public PendingChatsSetting A0F;
    public Object A0G;
    public Object A0H;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(157);
            c1ye.A02("messaging.archivedchats.archivedchats.archivedchatsitem.ArchivedChatsSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33564Fri.A00 != i || (bool = AbstractC33564Fri.A01) == null) ? AbstractC33564Fri.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && (!((C41121qz) C272118f.A01(83029)).A02())) {
                        Context context = this.A00;
                        InterfaceC36308HNj interfaceC36308HNj = this.A09;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93764aE.A0j(1, context, interfaceC36308HNj, fbUserSession);
                        ArchivedChatsSetting archivedChatsSetting = new ArchivedChatsSetting();
                        archivedChatsSetting.A00 = context;
                        archivedChatsSetting.A05 = interfaceC36308HNj;
                        archivedChatsSetting.A01 = fbUserSession;
                        archivedChatsSetting.A03 = C273318u.A00(147667);
                        archivedChatsSetting.A02 = AbstractC29061Hl.A02(fbUserSession, 99140);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0E = archivedChatsSetting;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0G = obj;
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

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[Catch: Exception -> 0x00aa, all -> 0x00b0, TRY_ENTER, TryCatch #2 {Exception -> 0x00aa, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:26:0x0066, B:28:0x006e, B:30:0x0097, B:34:0x00a0, B:39:0x00a9, B:33:0x009e, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:38:0x00a6), top: B:51:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.mesetting.pendingchatssetting.PendingChatsSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mesetting.WellbeingUnknowncontactMessagerequestsMesettingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FS5.A00;
                        if (i2 != i || (bool = FS5.A01) == null) {
                            if (FS5.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.wellbeing.unknowncontact.messagerequests.mesetting.WellbeingUnknowncontactMessagerequestsMesettingKillSwitch");
                                try {
                                    try {
                                        FS5.A01 = true;
                                        FS5.A00 = i;
                                        c1ye.A01();
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    c1ye.A01();
                                    throw th;
                                }
                            }
                            zBooleanValue = FS5.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A00;
                        if (ECJ.A0F(fbUserSession).A03(fbUserSession, 1)) {
                            try {
                                if (((C41121qz) C272118f.A01(83029)).A04()) {
                                    obj = C1Y5.A03;
                                } else {
                                    InterfaceC36308HNj interfaceC36308HNj = this.A09;
                                    InterfaceC875145m interfaceC875145m = this.A05;
                                    AbstractC93764aE.A0j(1, context, interfaceC36308HNj, interfaceC875145m);
                                    PendingChatsSetting pendingChatsSetting = new PendingChatsSetting();
                                    pendingChatsSetting.A00 = context;
                                    pendingChatsSetting.A07 = interfaceC36308HNj;
                                    pendingChatsSetting.A02 = interfaceC875145m;
                                    pendingChatsSetting.A01 = fbUserSession;
                                    pendingChatsSetting.A04 = AbstractC29061Hl.A02(fbUserSession, 99138);
                                    pendingChatsSetting.A03 = C273318u.A00(147498);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0F = pendingChatsSetting;
                                    obj = C1Y5.A02;
                                }
                                this.A0H = obj;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Exception e2) {
                    this.A0H = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0334 A[Catch: all -> 0x03b5, TryCatch #11 {all -> 0x03b5, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:150:0x0316, B:152:0x031e, B:193:0x03a2, B:196:0x03ad, B:197:0x03b0, B:26:0x00a9, B:28:0x00b1, B:30:0x00b7, B:36:0x00f6, B:39:0x0100, B:41:0x0108, B:43:0x010d, B:65:0x0197, B:81:0x01bc, B:78:0x01b2, B:82:0x01bf, B:84:0x01c5, B:90:0x0220, B:93:0x022a, B:95:0x0232, B:97:0x0237, B:132:0x02a3, B:129:0x0299, B:133:0x02a6, B:135:0x02ac, B:147:0x030d, B:158:0x032b, B:161:0x0334, B:163:0x033c, B:165:0x0340, B:184:0x0381, B:181:0x0375, B:185:0x0384, B:187:0x038a, B:8:0x0021, B:10:0x0031, B:11:0x0033, B:13:0x0039, B:14:0x004d, B:19:0x0066, B:20:0x0071, B:24:0x0083, B:25:0x00a0, B:23:0x007e, B:15:0x005e, B:191:0x03a0, B:31:0x00bf, B:33:0x00e6, B:34:0x00ec, B:85:0x01cd, B:88:0x0202, B:89:0x021b, B:188:0x0392, B:189:0x039e, B:136:0x02b4, B:146:0x02e9, B:142:0x02dd, B:143:0x02e1, B:156:0x0329, B:44:0x0119, B:46:0x011d, B:48:0x0123, B:62:0x0158, B:64:0x0172, B:66:0x019a, B:68:0x01a1, B:67:0x019f, B:49:0x0128, B:51:0x012e, B:53:0x0132, B:54:0x0137, B:60:0x0150, B:57:0x013d, B:59:0x014d, B:72:0x01a7, B:73:0x01aa, B:75:0x01ac, B:76:0x01b0, B:166:0x0350, B:168:0x0354, B:170:0x035a, B:171:0x035f, B:173:0x0365, B:176:0x036a, B:178:0x036f, B:179:0x0373, B:98:0x0243, B:100:0x0247, B:102:0x024d, B:118:0x0286, B:119:0x0288, B:117:0x0283, B:103:0x0252, B:105:0x0258, B:107:0x025c, B:108:0x0261, B:114:0x027a, B:111:0x0267, B:113:0x0277, B:123:0x028e, B:124:0x0291, B:126:0x0293, B:127:0x0297), top: B:215:0x000b, inners: #0, #5, #8, #10, #13 }] */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        int i2;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        int i3;
        GLA glaA00;
        long j2;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj;
        Boolean boolBZU2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = this.A08;
        String strA1F = ECF.A1F(c1ye2);
        try {
            try {
                try {
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                th = th;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                }
                i = 820237276;
                C0CT.A00(j, i);
                throw th;
            }
        } finally {
        }
        if (str.equals("PendingChatsSetting") && A01()) {
            atomicIntegerA15.getAndIncrement();
            c1ye2.A04("messaging.wellbeing.unknowncontact.messagerequests.mesetting.pendingchatssetting.PendingChatsSetting", strA1F);
            PendingChatsSetting pendingChatsSetting = this.A0F;
            C24750yX.A0G(migColorScheme, 0);
            C124095sq c124095sq = (C124095sq) C273418w.A0D(pendingChatsSetting.A04);
            C42271tO c42271tO = c124095sq != null ? ((C4C0) c124095sq).A00 : C42271tO.A02;
            int i4 = c42271tO.A00;
            G01 g01 = pendingChatsSetting.A06;
            if (g01 != null) {
                C24750yX.A0G(pendingChatsSetting.A01, 0);
                ((C2GA) C273418w.A0D(g01.A00)).A01(C2GJ.SETTINGS, C2GH.MESSAGE_REQUESTS, c42271tO);
            }
            GRY gryA00 = GRY.A00();
            Context context = pendingChatsSetting.A00;
            GRY.A01(context, gryA00, 2132025945);
            gryA00.A00 = EnumC34131dQ.A52;
            gryA00.A03 = i4 > 0 ? AbstractC157487a7.A01(migColorScheme, context.getString(2132030298), i4) : null;
            gryA00.A02 = new C35578Guf(i4, 3, pendingChatsSetting, c42271tO);
            gryA00.A06 = i4 != 0 ? AbstractC10760Rg.A0k(context.getString(2132025945), ", ", context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120140, i4, Integer.valueOf(i4))) : AbstractC22353AkE.A0v(context, 2132025945);
            glaA00 = new GLA(gryA00);
            j2 = c1ye2.A00;
            if (Systrace.A0F(j2)) {
                C0CT.A00(j2, 820237276);
            }
        } else {
            if (!str.equals("ArchiveChats") || !A00()) {
                if (str.equals("FacebookEntrypoint")) {
                    if (this.A0B == null) {
                        try {
                            atomicIntegerA15.getAndIncrement();
                            c1ye = this.A08;
                            c1ye.A02("messaging.facebookentrypoint.fbentrypoint.entrypoint.FacebookEntrypointImplementation");
                            try {
                                C4H2 c4h2 = this.A04;
                                if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.facebookentrypoint.plugins.fbentrypoint.FacebookentrypointFbentrypointKillSwitch")) == null) {
                                    int i5 = C1Y5.A00;
                                    int i6 = FRM.A00;
                                    if (i6 != i5 || (bool2 = FRM.A01) == null) {
                                        if (FRM.A01 == null || i6 != i5) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A03("messaging.facebookentrypoint.fbentrypoint.FacebookentrypointFbentrypointKillSwitch");
                                            try {
                                                try {
                                                    FRM.A01 = true;
                                                    FRM.A00 = i5;
                                                } catch (Exception e2) {
                                                    throw e2;
                                                }
                                            } finally {
                                            }
                                        }
                                        zBooleanValue2 = FRM.A01.booleanValue();
                                    } else {
                                        zBooleanValue2 = bool2.booleanValue();
                                    }
                                } else {
                                    zBooleanValue2 = boolBZU2.booleanValue();
                                }
                                if (zBooleanValue2) {
                                    FbUserSession fbUserSession = this.A03;
                                    AbstractC272018e.A05(67717);
                                    C1BN.A0A();
                                    if (C18N.A1X(C1CO.A08(), 36318337944270574L)) {
                                        Context context2 = this.A00;
                                        C24750yX.A0H(context2, 1, fbUserSession);
                                        FacebookEntrypointImplementation facebookEntrypointImplementation = new FacebookEntrypointImplementation();
                                        facebookEntrypointImplementation.A00 = context2;
                                        facebookEntrypointImplementation.A01 = fbUserSession;
                                        facebookEntrypointImplementation.A03 = C273318u.A00(67716);
                                        facebookEntrypointImplementation.A04 = AbstractC22358AkJ.A0f();
                                        facebookEntrypointImplementation.A02 = (C57602i2) AbstractC272018e.A05(67717);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A06 = facebookEntrypointImplementation;
                                        obj = C1Y5.A02;
                                    }
                                    this.A0B = obj;
                                    C18P.A17(c1ye);
                                }
                                obj = C1Y5.A03;
                                this.A0B = obj;
                                C18P.A17(c1ye);
                            } catch (Exception e3) {
                                this.A0B = C1Y5.A03;
                                throw e3;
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
                    if (this.A0B != C1Y5.A03) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye2.A04("messaging.facebookentrypoint.fbentrypoint.entrypoint.FacebookEntrypointImplementation", strA1F);
                        FacebookEntrypointImplementation facebookEntrypointImplementation2 = this.A06;
                        C24750yX.A0G(migColorScheme, 0);
                        int i7 = ((C4C0) AbstractC29061Hl.A06(facebookEntrypointImplementation2.A01, 68111)).A00.A00;
                        GRY gryA002 = GRY.A00();
                        Context context3 = facebookEntrypointImplementation2.A00;
                        GRY.A01(context3, gryA002, 2132022457);
                        gryA002.A00 = EnumC34131dQ.A0J;
                        gryA002.A02 = Gv5.A03(facebookEntrypointImplementation2, 24);
                        if (C57602i2.A01() && i7 > 0) {
                            gryA002.A03 = AbstractC157487a7.A01(migColorScheme, context3.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120064, i7, Integer.valueOf(i7)), i7);
                        }
                        glaA00 = new GLA(gryA002);
                        j2 = c1ye2.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    }
                }
                if (!str.equals("DarkModeSetting")) {
                    if (str.equals("ActiveStatusSetting")) {
                        if (this.A0D == null) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2 = this.A08;
                            String strA00 = C18M.A00(80);
                            c1ye2.A02("messaging.presence.core.activestatussettingsrowtop.ActiveStatusSettingsRowTop");
                            try {
                                try {
                                    C4H2 c4h22 = this.A04;
                                    if ((c4h22 == null || c4h22.BZU(strA00) == null) && (C2PP.A00 != (i2 = C1Y5.A00) || C2PP.A01 == null)) {
                                        C2PP.A00(c1ye2, atomicIntegerA15, i2);
                                    }
                                    this.A0D = C1Y5.A03;
                                    C18P.A17(c1ye2);
                                } finally {
                                    th = th;
                                    j = c1ye2.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                this.A0D = C1Y5.A03;
                                throw e4;
                            }
                        }
                        if (this.A0D != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye2.A04("messaging.presence.core.activestatussettingsrowtop.ActiveStatusSettingsRowTop", strA1F);
                            C24750yX.A0G(this.A00, 0);
                            throw AnonymousClass001.A0R("rowCreator$delegate");
                        }
                    }
                    return null;
                }
                if (this.A0A == null) {
                    try {
                        atomicIntegerA15.getAndIncrement();
                        c1ye = this.A08;
                        c1ye.A02("messaging.apptheme.darkmode.mesettings.DarkModeSetting");
                        try {
                            C4H2 c4h23 = this.A04;
                            if (c4h23 == null || (boolBZU = c4h23.BZU("com.facebook.messaging.apptheme.plugins.darkmode.AppthemeDarkmodeKillSwitch")) == null) {
                                int i8 = C1Y5.A00;
                                int i9 = AbstractC32600FQy.A00;
                                if (i9 != i8 || (bool = AbstractC32600FQy.A01) == null) {
                                    if (AbstractC32600FQy.A01 == null || i9 != i8) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A03("messaging.apptheme.darkmode.AppthemeDarkmodeKillSwitch");
                                        try {
                                            try {
                                                AbstractC32600FQy.A01 = true;
                                                AbstractC32600FQy.A00 = i8;
                                            } finally {
                                            }
                                        } catch (Exception e5) {
                                            throw e5;
                                        }
                                    }
                                    zBooleanValue = AbstractC32600FQy.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            this.A0A = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                            C18P.A17(c1ye);
                        } catch (Exception e6) {
                            this.A0A = C1Y5.A03;
                            throw e6;
                        }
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
                }
                if (this.A0A != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye2.A04("messaging.apptheme.darkmode.mesettings.DarkModeSetting", strA1F);
                    try {
                        try {
                            Context context4 = this.A00;
                            InterfaceC875145m interfaceC875145m = this.A05;
                            FbUserSession fbUserSession2 = this.A03;
                            C24750yX.A0G(context4, 0);
                            AbstractC93764aE.A0j(1, interfaceC875145m, fbUserSession2, migColorScheme);
                            int iIntValue = C33171bQ.A00((C33171bQ) C1C7.A02(context4, fbUserSession2, 67554), true).intValue();
                            if (iIntValue == 1) {
                                i3 = 2132021320;
                            } else if (iIntValue == 0) {
                                i3 = 2132021319;
                            } else {
                                if (iIntValue != 2) {
                                    throw C18N.A16();
                                }
                                i3 = 2132021321;
                            }
                            GRY gryA003 = GRY.A00();
                            GRY.A01(context4, gryA003, 2132021322);
                            gryA003.A07 = context4.getString(i3);
                            gryA003.A01 = AbstractC27822D5y.A01(EnumC34131dQ.A5B, migColorScheme, "");
                            glaA00 = GLA.A00(gryA003, new Gv2(interfaceC875145m, fbUserSession2, 5));
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } catch (Exception e7) {
                            throw e7;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                c1ye2.A00();
                C0CT.A00(j, i);
                throw th;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye2.A04("messaging.archivedchats.archivedchats.archivedchatsitem.ArchivedChatsSetting", strA1F);
            ArchivedChatsSetting archivedChatsSetting = this.A0E;
            C24750yX.A0G(migColorScheme, 0);
            C42271tO c42271tO2 = ((C4C0) AbstractC29061Hl.A06(archivedChatsSetting.A01, 99140)).A00;
            GRY gryA004 = GRY.A00();
            GRY.A01(archivedChatsSetting.A00, gryA004, 2132018711);
            gryA004.A00 = EnumC34131dQ.A1G;
            int i10 = c42271tO2.A00;
            gryA004.A03 = i10 > 0 ? AbstractC157487a7.A01(migColorScheme, "", i10) : null;
            glaA00 = Gv5.A02(gryA004, archivedChatsSetting, 7);
            if (zA0F) {
                C0CT.A00(j2, 820237276);
            }
        }
        return glaA00;
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItems");
        try {
            if (str.equals("HomeScreenShortcutSetting")) {
                if (this.A0C == null) {
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = this.A08;
                    c1ye2.A02("messaging.nativepagereply.homescreenshortcut.mesettings.HomeScreenShortcutMeSetting");
                    try {
                        try {
                            C4H2 c4h2 = this.A04;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.homescreenshortcut.BusinessInboxHomeScreenShortcutKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                zA00 = (AbstractC33593FsB.A00 != i2 || (bool = AbstractC33593FsB.A01) == null) ? AbstractC33593FsB.A00(c1ye2, atomicIntegerA15, i2) : bool.booleanValue();
                            } else {
                                zA00 = boolBZU.booleanValue();
                            }
                            if (zA00) {
                                C272118f.A01(66068);
                                if (!C2AO.A03()) {
                                    Context context = this.A00;
                                    C24750yX.A0G(context, 1);
                                    HomeScreenShortcutMeSetting homeScreenShortcutMeSetting = new HomeScreenShortcutMeSetting();
                                    homeScreenShortcutMeSetting.A00 = context;
                                    homeScreenShortcutMeSetting.A01 = C273318u.A01(context, 98801);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A07 = homeScreenShortcutMeSetting;
                                    obj = C1Y5.A02;
                                }
                                this.A0C = obj;
                                C18P.A17(c1ye2);
                            }
                            obj = C1Y5.A03;
                            this.A0C = obj;
                            C18P.A17(c1ye2);
                        } catch (Exception e) {
                            this.A0C = C1Y5.A03;
                            throw e;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (this.A0C != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.homescreenshortcut.mesettings.HomeScreenShortcutMeSetting", "createSettingsRowItems");
                    try {
                        try {
                            HomeScreenShortcutMeSetting homeScreenShortcutMeSetting2 = this.A07;
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0G(fbUserSession, 0);
                            FgK fgK = (FgK) C273418w.A0D(homeScreenShortcutMeSetting2.A01);
                            Context context2 = homeScreenShortcutMeSetting2.A00;
                            ImmutableList immutableListM411of = fgK.A01(context2, fbUserSession) ? ImmutableList.m411of((Object) ((FgK) C273418w.A0D(homeScreenShortcutMeSetting2.A01)).A00(context2, fbUserSession)) : ImmutableList.m410of();
                            C24750yX.A0C(immutableListM411of);
                            C18P.A18(c1ye);
                            return immutableListM411of;
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            }
            return null;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void dispose() {
        C124135su c124135su;
        C124095sq c124095sq;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.mesetting.pendingchatssetting.PendingChatsSetting", "dispose");
                    try {
                        PendingChatsSetting pendingChatsSetting = this.A0F;
                        C4FL c4fl = pendingChatsSetting.A05;
                        if (c4fl != null && (c124095sq = (C124095sq) C273418w.A0D(pendingChatsSetting.A04)) != null) {
                            c124095sq.A03(pendingChatsSetting.A01, c4fl);
                        }
                        pendingChatsSetting.A05 = null;
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.archivedchats.archivedchats.archivedchatsitem.ArchivedChatsSetting", "dispose");
                    ArchivedChatsSetting archivedChatsSetting = this.A0E;
                    C4FL c4fl2 = archivedChatsSetting.A04;
                    if (c4fl2 != null && (c124135su = (C124135su) C273418w.A0D(archivedChatsSetting.A02)) != null) {
                        c124135su.A03(archivedChatsSetting.A01, c4fl2);
                    }
                    archivedChatsSetting.A04 = null;
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "init");
        try {
            try {
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.mesetting.pendingchatssetting.PendingChatsSetting", "init");
                    try {
                        PendingChatsSetting pendingChatsSetting = this.A0F;
                        pendingChatsSetting.A05 = new C35001Git(pendingChatsSetting, 7);
                        pendingChatsSetting.A06 = (G01) C272118f.A01(101230);
                        C124095sq c124095sq = (C124095sq) C273418w.A0D(pendingChatsSetting.A04);
                        if (c124095sq != null) {
                            FbUserSession fbUserSession = pendingChatsSetting.A01;
                            C4FL c4fl = pendingChatsSetting.A05;
                            if (c4fl == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c124095sq.A04(fbUserSession, c4fl);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.archivedchats.archivedchats.archivedchatsitem.ArchivedChatsSetting", "init");
                    ArchivedChatsSetting archivedChatsSetting = this.A0E;
                    archivedChatsSetting.A04 = new C35001Git(archivedChatsSetting, 1);
                    C124135su c124135su = (C124135su) C273418w.A0D(archivedChatsSetting.A02);
                    if (c124135su != null) {
                        FbUserSession fbUserSession2 = archivedChatsSetting.A01;
                        C4FL c4fl2 = archivedChatsSetting.A04;
                        if (c4fl2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c124135su.A04(fbUserSession2, c4fl2);
                    }
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
