package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.about.plugins.settings.mesetting.AboutMeSetting;
import com.facebook.messaging.about.preference.NeueAboutPreferenceActivity;
import com.facebook.messaging.accountsettings.plugins.settings.mesetting.AccountSettingsSetting;
import com.facebook.messaging.accountswitch.plugins.settings.mesetting.uprankdisabled.UprankDisabledAccountSwitchSetting;
import com.facebook.messaging.help.plugins.helpcenter.mesetting.HelpSetting;
import com.facebook.messaging.passwordsetup.plugins.passwordsetupitem.passwordsetupsetting.PasswordSetupSettingImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34742GeZ implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public AboutMeSetting A06;
    public AccountSettingsSetting A07;
    public HelpSetting A08;
    public PasswordSetupSettingImplementation A09;
    public C1YE A0A;
    public InterfaceC36308HNj A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public UprankDisabledAccountSwitchSetting A0H;
    public Object A0I;

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #0 {Exception -> 0x0087, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:17:0x0036, B:20:0x0046, B:24:0x0054, B:26:0x005a, B:31:0x0080, B:32:0x0084, B:29:0x007c, B:30:0x007d, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:44:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0A;
            c1ye.A02("messaging.accountswitch.settings.mesetting.uprankdisabled.UprankDisabledAccountSwitchSetting");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.accountswitch.plugins.settings.AccountswitchSettingsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33561Frf.A00 != i || (bool = AbstractC33561Frf.A01) == null) ? AbstractC33561Frf.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && C18P.A1P(82118)) {
                        Object objA01 = C272118f.A01(66068);
                        if (!((C2AO) objA01).A09()) {
                            if (objA01 == null) {
                                C272118f.A01(66068);
                            }
                            if (!C2AO.A03()) {
                                InterfaceC36308HNj interfaceC36308HNj = this.A0B;
                                FbUserSession fbUserSession = this.A03;
                                C24750yX.A0H(interfaceC36308HNj, 1, fbUserSession);
                                UprankDisabledAccountSwitchSetting uprankDisabledAccountSwitchSetting = new UprankDisabledAccountSwitchSetting();
                                uprankDisabledAccountSwitchSetting.A02 = interfaceC36308HNj;
                                uprankDisabledAccountSwitchSetting.A00 = fbUserSession;
                                ECG.A19(147636);
                                uprankDisabledAccountSwitchSetting.A01 = new GKJ(fbUserSession, interfaceC36308HNj);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0H = uprankDisabledAccountSwitchSetting;
                                obj = C1Y5.A02;
                            }
                            this.A0I = obj;
                        }
                    } else {
                        obj = C1Y5.A03;
                        this.A0I = obj;
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:262:0x0467, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r2) != false) goto L263;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020a A[Catch: all -> 0x0489, PHI: r3 r5
      0x020a: PHI (r3v1 X.1YE) = (r3v32 X.1YE), (r3v33 X.1YE) binds: [B:66:0x010c, B:111:0x01d7] A[DONT_GENERATE, DONT_INLINE]
      0x020a: PHI (r5v1 X.1YE) = (r5v24 X.1YE), (r5v25 X.1YE) binds: [B:66:0x010c, B:111:0x01d7] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {all -> 0x0489, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:261:0x0461, B:263:0x0469, B:12:0x0035, B:272:0x0481, B:273:0x0484, B:15:0x003f, B:17:0x0047, B:19:0x004c, B:41:0x00ac, B:57:0x00d1, B:54:0x00c7, B:58:0x00d4, B:60:0x00da, B:62:0x00fc, B:269:0x0476, B:65:0x0106, B:67:0x010e, B:69:0x0113, B:93:0x01aa, B:109:0x01d0, B:106:0x01c6, B:110:0x01d3, B:112:0x01d9, B:114:0x0200, B:117:0x020a, B:119:0x0212, B:121:0x0217, B:141:0x0272, B:157:0x0297, B:154:0x028d, B:158:0x029a, B:160:0x02a0, B:162:0x02e1, B:165:0x02eb, B:167:0x02f3, B:169:0x02f8, B:203:0x0363, B:200:0x0359, B:204:0x0366, B:206:0x036c, B:208:0x038e, B:211:0x0398, B:213:0x03a0, B:215:0x03a5, B:237:0x0405, B:253:0x042c, B:250:0x0420, B:254:0x042f, B:256:0x0435, B:258:0x0458, B:8:0x0021, B:10:0x0033, B:61:0x00e2, B:267:0x0474, B:113:0x01e1, B:161:0x02a8, B:207:0x0374, B:257:0x043d, B:70:0x011f, B:72:0x0123, B:74:0x0129, B:88:0x015e, B:90:0x016c, B:92:0x017b, B:95:0x01b1, B:96:0x01b5, B:94:0x01ae, B:75:0x012e, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:86:0x0156, B:83:0x0143, B:85:0x0153, B:100:0x01bb, B:101:0x01be, B:103:0x01c0, B:104:0x01c4, B:20:0x0058, B:22:0x005c, B:24:0x0062, B:38:0x0097, B:40:0x00a0, B:42:0x00af, B:44:0x00b6, B:43:0x00b4, B:25:0x0067, B:27:0x006d, B:29:0x0071, B:30:0x0076, B:36:0x008f, B:33:0x007c, B:35:0x008c, B:48:0x00bc, B:49:0x00bf, B:51:0x00c1, B:52:0x00c5, B:122:0x0223, B:124:0x0227, B:126:0x022d, B:140:0x0262, B:142:0x0275, B:144:0x027c, B:143:0x027a, B:127:0x0232, B:129:0x0238, B:131:0x023c, B:132:0x0241, B:138:0x025a, B:135:0x0247, B:137:0x0257, B:148:0x0282, B:149:0x0285, B:151:0x0287, B:152:0x028b, B:170:0x0304, B:172:0x0308, B:174:0x030e, B:188:0x0343, B:190:0x0348, B:189:0x0346, B:175:0x0313, B:177:0x0319, B:179:0x031d, B:180:0x0322, B:186:0x033b, B:183:0x0328, B:185:0x0338, B:194:0x034e, B:195:0x0351, B:197:0x0353, B:198:0x0357, B:216:0x03b1, B:218:0x03b5, B:220:0x03bb, B:234:0x03f0, B:236:0x03fe, B:238:0x0408, B:240:0x040f, B:239:0x040d, B:221:0x03c0, B:223:0x03c6, B:225:0x03ca, B:226:0x03cf, B:232:0x03e8, B:229:0x03d5, B:231:0x03e5, B:244:0x0415, B:245:0x0418, B:247:0x041a, B:248:0x041e), top: B:296:0x000b, inners: #3, #4, #10, #11, #13, #22, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02eb A[Catch: all -> 0x0489, PHI: r3 r5
      0x02eb: PHI (r3v2 X.1YE) = (r3v41 X.1YE), (r3v42 X.1YE) binds: [B:118:0x0210, B:159:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02eb: PHI (r5v2 X.1YE) = (r5v28 X.1YE), (r5v29 X.1YE) binds: [B:118:0x0210, B:159:0x029e] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {all -> 0x0489, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:261:0x0461, B:263:0x0469, B:12:0x0035, B:272:0x0481, B:273:0x0484, B:15:0x003f, B:17:0x0047, B:19:0x004c, B:41:0x00ac, B:57:0x00d1, B:54:0x00c7, B:58:0x00d4, B:60:0x00da, B:62:0x00fc, B:269:0x0476, B:65:0x0106, B:67:0x010e, B:69:0x0113, B:93:0x01aa, B:109:0x01d0, B:106:0x01c6, B:110:0x01d3, B:112:0x01d9, B:114:0x0200, B:117:0x020a, B:119:0x0212, B:121:0x0217, B:141:0x0272, B:157:0x0297, B:154:0x028d, B:158:0x029a, B:160:0x02a0, B:162:0x02e1, B:165:0x02eb, B:167:0x02f3, B:169:0x02f8, B:203:0x0363, B:200:0x0359, B:204:0x0366, B:206:0x036c, B:208:0x038e, B:211:0x0398, B:213:0x03a0, B:215:0x03a5, B:237:0x0405, B:253:0x042c, B:250:0x0420, B:254:0x042f, B:256:0x0435, B:258:0x0458, B:8:0x0021, B:10:0x0033, B:61:0x00e2, B:267:0x0474, B:113:0x01e1, B:161:0x02a8, B:207:0x0374, B:257:0x043d, B:70:0x011f, B:72:0x0123, B:74:0x0129, B:88:0x015e, B:90:0x016c, B:92:0x017b, B:95:0x01b1, B:96:0x01b5, B:94:0x01ae, B:75:0x012e, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:86:0x0156, B:83:0x0143, B:85:0x0153, B:100:0x01bb, B:101:0x01be, B:103:0x01c0, B:104:0x01c4, B:20:0x0058, B:22:0x005c, B:24:0x0062, B:38:0x0097, B:40:0x00a0, B:42:0x00af, B:44:0x00b6, B:43:0x00b4, B:25:0x0067, B:27:0x006d, B:29:0x0071, B:30:0x0076, B:36:0x008f, B:33:0x007c, B:35:0x008c, B:48:0x00bc, B:49:0x00bf, B:51:0x00c1, B:52:0x00c5, B:122:0x0223, B:124:0x0227, B:126:0x022d, B:140:0x0262, B:142:0x0275, B:144:0x027c, B:143:0x027a, B:127:0x0232, B:129:0x0238, B:131:0x023c, B:132:0x0241, B:138:0x025a, B:135:0x0247, B:137:0x0257, B:148:0x0282, B:149:0x0285, B:151:0x0287, B:152:0x028b, B:170:0x0304, B:172:0x0308, B:174:0x030e, B:188:0x0343, B:190:0x0348, B:189:0x0346, B:175:0x0313, B:177:0x0319, B:179:0x031d, B:180:0x0322, B:186:0x033b, B:183:0x0328, B:185:0x0338, B:194:0x034e, B:195:0x0351, B:197:0x0353, B:198:0x0357, B:216:0x03b1, B:218:0x03b5, B:220:0x03bb, B:234:0x03f0, B:236:0x03fe, B:238:0x0408, B:240:0x040f, B:239:0x040d, B:221:0x03c0, B:223:0x03c6, B:225:0x03ca, B:226:0x03cf, B:232:0x03e8, B:229:0x03d5, B:231:0x03e5, B:244:0x0415, B:245:0x0418, B:247:0x041a, B:248:0x041e), top: B:296:0x000b, inners: #3, #4, #10, #11, #13, #22, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0398 A[Catch: all -> 0x0489, PHI: r5
      0x0398: PHI (r5v3 X.1YE) = (r5v35 X.1YE), (r5v36 X.1YE) binds: [B:166:0x02f1, B:205:0x036a] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {all -> 0x0489, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:261:0x0461, B:263:0x0469, B:12:0x0035, B:272:0x0481, B:273:0x0484, B:15:0x003f, B:17:0x0047, B:19:0x004c, B:41:0x00ac, B:57:0x00d1, B:54:0x00c7, B:58:0x00d4, B:60:0x00da, B:62:0x00fc, B:269:0x0476, B:65:0x0106, B:67:0x010e, B:69:0x0113, B:93:0x01aa, B:109:0x01d0, B:106:0x01c6, B:110:0x01d3, B:112:0x01d9, B:114:0x0200, B:117:0x020a, B:119:0x0212, B:121:0x0217, B:141:0x0272, B:157:0x0297, B:154:0x028d, B:158:0x029a, B:160:0x02a0, B:162:0x02e1, B:165:0x02eb, B:167:0x02f3, B:169:0x02f8, B:203:0x0363, B:200:0x0359, B:204:0x0366, B:206:0x036c, B:208:0x038e, B:211:0x0398, B:213:0x03a0, B:215:0x03a5, B:237:0x0405, B:253:0x042c, B:250:0x0420, B:254:0x042f, B:256:0x0435, B:258:0x0458, B:8:0x0021, B:10:0x0033, B:61:0x00e2, B:267:0x0474, B:113:0x01e1, B:161:0x02a8, B:207:0x0374, B:257:0x043d, B:70:0x011f, B:72:0x0123, B:74:0x0129, B:88:0x015e, B:90:0x016c, B:92:0x017b, B:95:0x01b1, B:96:0x01b5, B:94:0x01ae, B:75:0x012e, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:86:0x0156, B:83:0x0143, B:85:0x0153, B:100:0x01bb, B:101:0x01be, B:103:0x01c0, B:104:0x01c4, B:20:0x0058, B:22:0x005c, B:24:0x0062, B:38:0x0097, B:40:0x00a0, B:42:0x00af, B:44:0x00b6, B:43:0x00b4, B:25:0x0067, B:27:0x006d, B:29:0x0071, B:30:0x0076, B:36:0x008f, B:33:0x007c, B:35:0x008c, B:48:0x00bc, B:49:0x00bf, B:51:0x00c1, B:52:0x00c5, B:122:0x0223, B:124:0x0227, B:126:0x022d, B:140:0x0262, B:142:0x0275, B:144:0x027c, B:143:0x027a, B:127:0x0232, B:129:0x0238, B:131:0x023c, B:132:0x0241, B:138:0x025a, B:135:0x0247, B:137:0x0257, B:148:0x0282, B:149:0x0285, B:151:0x0287, B:152:0x028b, B:170:0x0304, B:172:0x0308, B:174:0x030e, B:188:0x0343, B:190:0x0348, B:189:0x0346, B:175:0x0313, B:177:0x0319, B:179:0x031d, B:180:0x0322, B:186:0x033b, B:183:0x0328, B:185:0x0338, B:194:0x034e, B:195:0x0351, B:197:0x0353, B:198:0x0357, B:216:0x03b1, B:218:0x03b5, B:220:0x03bb, B:234:0x03f0, B:236:0x03fe, B:238:0x0408, B:240:0x040f, B:239:0x040d, B:221:0x03c0, B:223:0x03c6, B:225:0x03ca, B:226:0x03cf, B:232:0x03e8, B:229:0x03d5, B:231:0x03e5, B:244:0x0415, B:245:0x0418, B:247:0x041a, B:248:0x041e), top: B:296:0x000b, inners: #3, #4, #10, #11, #13, #22, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x040d A[Catch: Exception -> 0x0419, all -> 0x041f, TryCatch #5 {Exception -> 0x0419, blocks: (B:216:0x03b1, B:218:0x03b5, B:220:0x03bb, B:234:0x03f0, B:236:0x03fe, B:238:0x0408, B:240:0x040f, B:239:0x040d, B:221:0x03c0, B:223:0x03c6, B:225:0x03ca, B:226:0x03cf, B:232:0x03e8, B:229:0x03d5, B:231:0x03e5, B:244:0x0415, B:245:0x0418), top: B:288:0x03b1, outer: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0106 A[Catch: all -> 0x0489, TryCatch #12 {all -> 0x0489, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0019, B:261:0x0461, B:263:0x0469, B:12:0x0035, B:272:0x0481, B:273:0x0484, B:15:0x003f, B:17:0x0047, B:19:0x004c, B:41:0x00ac, B:57:0x00d1, B:54:0x00c7, B:58:0x00d4, B:60:0x00da, B:62:0x00fc, B:269:0x0476, B:65:0x0106, B:67:0x010e, B:69:0x0113, B:93:0x01aa, B:109:0x01d0, B:106:0x01c6, B:110:0x01d3, B:112:0x01d9, B:114:0x0200, B:117:0x020a, B:119:0x0212, B:121:0x0217, B:141:0x0272, B:157:0x0297, B:154:0x028d, B:158:0x029a, B:160:0x02a0, B:162:0x02e1, B:165:0x02eb, B:167:0x02f3, B:169:0x02f8, B:203:0x0363, B:200:0x0359, B:204:0x0366, B:206:0x036c, B:208:0x038e, B:211:0x0398, B:213:0x03a0, B:215:0x03a5, B:237:0x0405, B:253:0x042c, B:250:0x0420, B:254:0x042f, B:256:0x0435, B:258:0x0458, B:8:0x0021, B:10:0x0033, B:61:0x00e2, B:267:0x0474, B:113:0x01e1, B:161:0x02a8, B:207:0x0374, B:257:0x043d, B:70:0x011f, B:72:0x0123, B:74:0x0129, B:88:0x015e, B:90:0x016c, B:92:0x017b, B:95:0x01b1, B:96:0x01b5, B:94:0x01ae, B:75:0x012e, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:86:0x0156, B:83:0x0143, B:85:0x0153, B:100:0x01bb, B:101:0x01be, B:103:0x01c0, B:104:0x01c4, B:20:0x0058, B:22:0x005c, B:24:0x0062, B:38:0x0097, B:40:0x00a0, B:42:0x00af, B:44:0x00b6, B:43:0x00b4, B:25:0x0067, B:27:0x006d, B:29:0x0071, B:30:0x0076, B:36:0x008f, B:33:0x007c, B:35:0x008c, B:48:0x00bc, B:49:0x00bf, B:51:0x00c1, B:52:0x00c5, B:122:0x0223, B:124:0x0227, B:126:0x022d, B:140:0x0262, B:142:0x0275, B:144:0x027c, B:143:0x027a, B:127:0x0232, B:129:0x0238, B:131:0x023c, B:132:0x0241, B:138:0x025a, B:135:0x0247, B:137:0x0257, B:148:0x0282, B:149:0x0285, B:151:0x0287, B:152:0x028b, B:170:0x0304, B:172:0x0308, B:174:0x030e, B:188:0x0343, B:190:0x0348, B:189:0x0346, B:175:0x0313, B:177:0x0319, B:179:0x031d, B:180:0x0322, B:186:0x033b, B:183:0x0328, B:185:0x0338, B:194:0x034e, B:195:0x0351, B:197:0x0353, B:198:0x0357, B:216:0x03b1, B:218:0x03b5, B:220:0x03bb, B:234:0x03f0, B:236:0x03fe, B:238:0x0408, B:240:0x040f, B:239:0x040d, B:221:0x03c0, B:223:0x03c6, B:225:0x03ca, B:226:0x03cf, B:232:0x03e8, B:229:0x03d5, B:231:0x03e5, B:244:0x0415, B:245:0x0418, B:247:0x041a, B:248:0x041e), top: B:296:0x000b, inners: #3, #4, #10, #11, #13, #22, #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ae A[Catch: Exception -> 0x01bf, all -> 0x01c5, TRY_ENTER, TryCatch #19 {Exception -> 0x01bf, blocks: (B:70:0x011f, B:72:0x0123, B:74:0x0129, B:88:0x015e, B:90:0x016c, B:92:0x017b, B:95:0x01b1, B:96:0x01b5, B:94:0x01ae, B:75:0x012e, B:77:0x0134, B:79:0x0138, B:80:0x013d, B:86:0x0156, B:83:0x0143, B:85:0x0153, B:100:0x01bb, B:101:0x01be), top: B:294:0x011f, outer: #10 }] */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v17, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        GLA glaA0S;
        long j2;
        boolean zBooleanValue2;
        Boolean bool2;
        C1YE c1ye;
        Boolean boolBZU2;
        boolean zBooleanValue3;
        Boolean bool3;
        C1YE c1ye2;
        Object obj2;
        C1YE c1ye3;
        Boolean boolBZU3;
        boolean zBooleanValue4;
        Boolean bool4;
        C1YE c1ye4;
        Object obj3;
        C1YE c1ye5;
        Boolean boolBZU4;
        int i;
        C1YE c1ye6;
        boolean zBooleanValue5;
        Boolean bool5;
        C1YE c1ye7;
        Object obj4;
        Boolean boolBZU5;
        boolean zA0F2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye8 = this.A0A;
        String strA1F = ECF.A1F(c1ye8);
        try {
            if (!str.equals("AccountSwitchSetting") || !A00()) {
                try {
                    try {
                        if (str.equals("PasswordSetup")) {
                            if (this.A0G == null) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye6 = this.A0A;
                                c1ye6.A02("messaging.passwordsetup.passwordsetupitem.passwordsetupsetting.PasswordSetupSettingImplementation");
                                try {
                                    try {
                                        C4H2 c4h2 = this.A04;
                                        if (c4h2 == null || (boolBZU5 = c4h2.BZU("com.facebook.messaging.passwordsetup.plugins.passwordsetupitem.PasswordsetupPasswordsetupitemKillSwitch")) == null) {
                                            int i2 = C1Y5.A00;
                                            ?? r5 = AbstractC32612FRk.A00;
                                            if (r5 != i2 || (bool5 = AbstractC32612FRk.A01) == null) {
                                                if (AbstractC32612FRk.A01 == null || r5 != i2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye6.A03("messaging.passwordsetup.passwordsetupitem.PasswordsetupPasswordsetupitemKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC32612FRk.A01 = true;
                                                            AbstractC32612FRk.A00 = i2;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                    }
                                                }
                                                zBooleanValue5 = AbstractC32612FRk.A01.booleanValue();
                                                c1ye7 = r5;
                                            } else {
                                                zBooleanValue5 = bool5.booleanValue();
                                                c1ye7 = r5;
                                            }
                                        } else {
                                            zBooleanValue5 = boolBZU5.booleanValue();
                                            c1ye7 = "com.facebook.messaging.passwordsetup.plugins.passwordsetupitem.PasswordsetupPasswordsetupitemKillSwitch";
                                        }
                                        if (zBooleanValue5 && C18P.A1P(66275)) {
                                            FbUserSession fbUserSession = this.A03;
                                            C24750yX.A0G(fbUserSession, 1);
                                            PasswordSetupSettingImplementation passwordSetupSettingImplementation = new PasswordSetupSettingImplementation();
                                            passwordSetupSettingImplementation.A00 = fbUserSession;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A09 = passwordSetupSettingImplementation;
                                            obj4 = C1Y5.A02;
                                        } else {
                                            obj4 = C1Y5.A03;
                                        }
                                        this.A0G = obj4;
                                        C18P.A17(c1ye6);
                                    } catch (Exception e2) {
                                        this.A0G = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye6.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            if (this.A0G != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye8.A04("messaging.passwordsetup.passwordsetupitem.passwordsetupsetting.PasswordSetupSettingImplementation", strA1F);
                                Context context = this.A00;
                                C24750yX.A0G(context, 0);
                                GRY gryA00 = GRY.A00();
                                GRY.A01(context, gryA00, 2132030087);
                                gryA00.A00 = EnumC34131dQ.A4Z;
                                glaA0S = Gv5.A02(gryA00, context, 79);
                                j2 = c1ye8.A00;
                                if (Systrace.A0F(j2)) {
                                }
                            }
                        } else {
                            C1YE c1ye9 = c1ye6;
                            C1YE c1ye10 = c1ye7;
                            if (str.equals("AccountSettings")) {
                                C1YE c1ye11 = c1ye6;
                                C1YE c1ye12 = c1ye7;
                                if (this.A0D == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye13 = this.A0A;
                                    c1ye13.A02("messaging.accountsettings.settings.mesetting.AccountSettingsSetting");
                                    try {
                                        try {
                                            C4H2 c4h22 = this.A04;
                                            if (c4h22 == null || (boolBZU4 = c4h22.BZU("com.facebook.messaging.accountsettings.plugins.settings.AccountsettingsSettingsKillSwitch")) == null) {
                                                ?? r3 = C1Y5.A00;
                                                int i3 = AbstractC32596FQu.A00;
                                                if (i3 != r3 || (bool4 = AbstractC32596FQu.A01) == null) {
                                                    if (AbstractC32596FQu.A01 == null || i3 != r3) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye13.A03("messaging.accountsettings.settings.AccountsettingsSettingsKillSwitch");
                                                        try {
                                                            try {
                                                                AbstractC32596FQu.A01 = true;
                                                                AbstractC32596FQu.A00 = r3;
                                                            } finally {
                                                            }
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    }
                                                    zBooleanValue4 = AbstractC32596FQu.A01.booleanValue();
                                                    c1ye4 = r3;
                                                } else {
                                                    zBooleanValue4 = bool4.booleanValue();
                                                    c1ye4 = r3;
                                                }
                                            } else {
                                                zBooleanValue4 = boolBZU4.booleanValue();
                                                c1ye4 = c1ye6;
                                            }
                                            if (zBooleanValue4) {
                                                FbUserSession fbUserSession2 = this.A03;
                                                if (ECJ.A0F(fbUserSession2).A03(fbUserSession2, 19) && ECG.A1a(C1CO.A08(), 36317049454276611L)) {
                                                    ?? r32 = this.A00;
                                                    C24750yX.A0G(r32, 1);
                                                    AccountSettingsSetting accountSettingsSetting = new AccountSettingsSetting();
                                                    accountSettingsSetting.A00 = r32;
                                                    accountSettingsSetting.A01 = fbUserSession2;
                                                    accountSettingsSetting.A03 = C273318u.A00(101309);
                                                    accountSettingsSetting.A02 = C273318u.A00(132401);
                                                    accountSettingsSetting.A04 = C273318u.A01(r32, 82453);
                                                    accountSettingsSetting.A05 = AbstractC165607oQ.A0O();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    this.A07 = accountSettingsSetting;
                                                    obj3 = C1Y5.A02;
                                                    c1ye5 = r32;
                                                } else {
                                                    obj3 = C1Y5.A03;
                                                    c1ye5 = c1ye4;
                                                }
                                                this.A0D = obj3;
                                                C18P.A17(c1ye13);
                                                c1ye11 = c1ye5;
                                                c1ye12 = c1ye13;
                                            }
                                        } catch (Exception e4) {
                                            this.A0D = C1Y5.A03;
                                            throw e4;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye13.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                c1ye9 = c1ye11;
                                c1ye10 = c1ye12;
                                if (this.A0D != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye8.A04("messaging.accountsettings.settings.mesetting.AccountSettingsSetting", strA1F);
                                    AccountSettingsSetting accountSettingsSetting2 = this.A07;
                                    Context context2 = this.A00;
                                    C24750yX.A0G(context2, 0);
                                    GRY gryA002 = GRY.A00();
                                    GRY.A01(context2, gryA002, 2132017856);
                                    gryA002.A00 = EnumC34131dQ.A6h;
                                    glaA0S = GLA.A00(gryA002, new Gv2(context2, accountSettingsSetting2, 1));
                                    j2 = c1ye8.A00;
                                    if (Systrace.A0F(j2)) {
                                    }
                                } else {
                                    C1YE c1ye14 = c1ye9;
                                    C1YE c1ye15 = c1ye10;
                                    if (str.equals("HelpSetting")) {
                                        C1YE c1ye16 = c1ye9;
                                        C1YE c1ye17 = c1ye10;
                                        if (this.A0F == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye18 = this.A0A;
                                            c1ye18.A02("messaging.help.helpcenter.mesetting.HelpSetting");
                                            try {
                                                try {
                                                    C4H2 c4h23 = this.A04;
                                                    if (c4h23 == null || (boolBZU3 = c4h23.BZU("com.facebook.messaging.help.plugins.helpcenter.HelpHelpcenterKillSwitch")) == null) {
                                                        ?? r33 = C1Y5.A00;
                                                        int i4 = FRO.A00;
                                                        if (i4 != r33 || (bool3 = FRO.A01) == null) {
                                                            if (FRO.A01 == null || i4 != r33) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye18.A03("messaging.help.helpcenter.HelpHelpcenterKillSwitch");
                                                                try {
                                                                    try {
                                                                        FRO.A01 = true;
                                                                        FRO.A00 = r33;
                                                                    } catch (Exception e5) {
                                                                        throw e5;
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                            zBooleanValue3 = FRO.A01.booleanValue();
                                                            c1ye2 = r33;
                                                        } else {
                                                            zBooleanValue3 = bool3.booleanValue();
                                                            c1ye2 = r33;
                                                        }
                                                    } else {
                                                        zBooleanValue3 = boolBZU3.booleanValue();
                                                        c1ye2 = c1ye9;
                                                    }
                                                    if (zBooleanValue3) {
                                                        ?? r34 = this.A00;
                                                        FbUserSession fbUserSession3 = this.A03;
                                                        C24750yX.A0H(r34, 1, fbUserSession3);
                                                        HelpSetting helpSetting = new HelpSetting();
                                                        helpSetting.A00 = r34;
                                                        helpSetting.A01 = fbUserSession3;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        this.A08 = helpSetting;
                                                        obj2 = C1Y5.A02;
                                                        c1ye3 = r34;
                                                    } else {
                                                        obj2 = C1Y5.A03;
                                                        c1ye3 = c1ye2;
                                                    }
                                                    this.A0F = obj2;
                                                    C18P.A17(c1ye18);
                                                    c1ye16 = c1ye3;
                                                    c1ye17 = c1ye18;
                                                } catch (Exception e6) {
                                                    this.A0F = C1Y5.A03;
                                                    throw e6;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = c1ye18.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        c1ye14 = c1ye16;
                                        c1ye15 = c1ye17;
                                        if (this.A0F != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye8.A04("messaging.help.helpcenter.mesetting.HelpSetting", strA1F);
                                            HelpSetting helpSetting2 = this.A08;
                                            C273418w c273418wA00 = C273518x.A00(16618);
                                            C273418w c273418wA002 = C273518x.A00(16658);
                                            C273418w c273418wA003 = C273518x.A00(100050);
                                            C273418w c273418wA0Q = AbstractC165607oQ.A0Q();
                                            C273418w c273418wA004 = C273518x.A00(16469);
                                            GRY gryA003 = GRY.A00();
                                            GRY.A01(helpSetting2.A00, gryA003, 2132023469);
                                            gryA003.A00 = EnumC34131dQ.A66;
                                            glaA0S = GLA.A00(gryA003, new DRM(0, c273418wA003, c273418wA002, c273418wA00, c273418wA0Q, c273418wA004, helpSetting2));
                                            j2 = c1ye8.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        } else {
                                            C1YE c1ye19 = c1ye15;
                                            if (str.equals("BugReporterSetting")) {
                                                C1YE c1ye20 = c1ye15;
                                                if (this.A0E == null) {
                                                    try {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye14 = this.A0A;
                                                        c1ye14.A02("messaging.bugreporter.settings.mesettings.BugReporterSetting");
                                                        try {
                                                            C4H2 c4h24 = this.A04;
                                                            if (c4h24 == null || (boolBZU2 = c4h24.BZU("com.facebook.messaging.bugreporter.plugins.settings.BugreporterSettingsKillSwitch")) == null) {
                                                                ?? r52 = C1Y5.A00;
                                                                int i5 = FR2.A00;
                                                                if (i5 != r52 || (bool2 = FR2.A01) == null) {
                                                                    if (FR2.A01 == null || i5 != r52) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye14.A03("messaging.bugreporter.settings.BugreporterSettingsKillSwitch");
                                                                        try {
                                                                            try {
                                                                                FR2.A01 = true;
                                                                                FR2.A00 = r52;
                                                                            } finally {
                                                                            }
                                                                        } catch (Exception e7) {
                                                                            throw e7;
                                                                        }
                                                                    }
                                                                    zBooleanValue2 = FR2.A01.booleanValue();
                                                                    c1ye = r52;
                                                                } else {
                                                                    zBooleanValue2 = bool2.booleanValue();
                                                                    c1ye = r52;
                                                                }
                                                            } else {
                                                                zBooleanValue2 = boolBZU2.booleanValue();
                                                                c1ye = c1ye15;
                                                            }
                                                            this.A0E = zBooleanValue2 ? C1Y5.A02 : C1Y5.A03;
                                                            C18P.A17(c1ye14);
                                                            c1ye20 = c1ye;
                                                        } catch (Exception e8) {
                                                            this.A0E = C1Y5.A03;
                                                            throw e8;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        j = c1ye14.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                c1ye19 = c1ye20;
                                                if (this.A0E == C1Y5.A03) {
                                                    if (str.equals("AboutMeSetting")) {
                                                        if (this.A0C == null) {
                                                            try {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye19 = this.A0A;
                                                                c1ye19.A02("messaging.about.settings.mesetting.AboutMeSetting");
                                                                try {
                                                                    C4H2 c4h25 = this.A04;
                                                                    if (c4h25 == null || (boolBZU = c4h25.BZU("com.facebook.messaging.about.plugins.settings.AboutSettingsKillSwitch")) == null) {
                                                                        int i6 = C1Y5.A00;
                                                                        int i7 = AbstractC32594FQs.A00;
                                                                        if (i7 != i6 || (bool = AbstractC32594FQs.A01) == null) {
                                                                            if (AbstractC32594FQs.A01 == null || i7 != i6) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye19.A03("messaging.about.settings.AboutSettingsKillSwitch");
                                                                                try {
                                                                                    try {
                                                                                        AbstractC32594FQs.A01 = true;
                                                                                        AbstractC32594FQs.A00 = i6;
                                                                                    } finally {
                                                                                    }
                                                                                } catch (Exception e9) {
                                                                                    throw e9;
                                                                                }
                                                                            }
                                                                            zBooleanValue = AbstractC32594FQs.A01.booleanValue();
                                                                        } else {
                                                                            zBooleanValue = bool.booleanValue();
                                                                        }
                                                                    } else {
                                                                        zBooleanValue = boolBZU.booleanValue();
                                                                    }
                                                                    if (zBooleanValue) {
                                                                        FbUserSession fbUserSession4 = this.A03;
                                                                        if (ECJ.A0F(fbUserSession4).A03(fbUserSession4, 83)) {
                                                                            AboutMeSetting aboutMeSetting = new AboutMeSetting();
                                                                            aboutMeSetting.A00 = fbUserSession4;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            this.A06 = aboutMeSetting;
                                                                            obj = C1Y5.A02;
                                                                        } else {
                                                                            obj = C1Y5.A03;
                                                                        }
                                                                        this.A0C = obj;
                                                                        C18P.A17(c1ye19);
                                                                    }
                                                                } catch (Exception e10) {
                                                                    this.A0C = C1Y5.A03;
                                                                    throw e10;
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
                                                        if (this.A0C != C1Y5.A03) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye8.A04("messaging.about.settings.mesetting.AboutMeSetting", strA1F);
                                                            Context context3 = this.A00;
                                                            C24750yX.A0G(context3, 0);
                                                            AbstractC272018e.A05(99786);
                                                            glaA0S = ECH.A0S(context3, EnumC34131dQ.A2k, C18N.A0t(context3, 2132030725), NeueAboutPreferenceActivity.class);
                                                            j2 = c1ye8.A00;
                                                            if (Systrace.A0F(j2)) {
                                                            }
                                                        }
                                                    }
                                                    return null;
                                                }
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye8.A04("messaging.bugreporter.settings.mesettings.BugReporterSetting", strA1F);
                                                Context context4 = this.A00;
                                                C24750yX.A0G(context4, 0);
                                                GRY gryA004 = GRY.A00();
                                                GRY.A01(context4, gryA004, 2132030737);
                                                gryA004.A00 = EnumC34131dQ.A1h;
                                                glaA0S = Gv5.A02(gryA004, context4, 9);
                                                j2 = c1ye8.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return glaA0S;
                    } finally {
                        th = th;
                        if (!zA0F2) {
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                } catch (Exception e11) {
                    throw e11;
                }
            }
            atomicIntegerA15.getAndIncrement();
            c1ye8.A04("messaging.accountswitch.settings.mesetting.uprankdisabled.UprankDisabledAccountSwitchSetting", strA1F);
            try {
                try {
                    UprankDisabledAccountSwitchSetting uprankDisabledAccountSwitchSetting = this.A0H;
                    Context context5 = this.A00;
                    C24750yX.A0I(migColorScheme, context5);
                    glaA0S = uprankDisabledAccountSwitchSetting.A01.A00(context5, uprankDisabledAccountSwitchSetting.A00, migColorScheme);
                    j2 = c1ye8.A00;
                } catch (Exception e12) {
                    throw e12;
                }
            } catch (Throwable th5) {
                th = th5;
                j = c1ye8.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = 820237276;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j2, 820237276);
            return glaA0S;
        } finally {
            c1ye8.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A0A);
    }

    @Override // p000X.HQR
    public void dispose() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.accountswitch.settings.mesetting.uprankdisabled.UprankDisabledAccountSwitchSetting", "dispose");
                try {
                    try {
                        GKJ gkj = this.A0H.A01;
                        ((C32149Ezp) C273418w.A0D(gkj.A01)).A03(gkj.A00, gkj.A04);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public void init() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0A;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "init");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.accountswitch.settings.mesetting.uprankdisabled.UprankDisabledAccountSwitchSetting", "init");
                try {
                    try {
                        GKJ gkj = this.A0H.A01;
                        ((C32149Ezp) C273418w.A0D(gkj.A01)).A04(gkj.A00, gkj.A04);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
