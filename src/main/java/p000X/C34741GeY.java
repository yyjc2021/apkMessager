package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.plugins.setting.profile.AvatarTopProfileSectionSetting;
import com.facebook.messaging.dma.p041ui.MsplitContactExportWebviewLauncher;
import com.facebook.messaging.dma.plugins.contactsimportsettings.impl.MsplitContactsImportSettings;
import com.facebook.messaging.presence.plugins.core.activestatussettingsrow.ActiveStatusSettingsRow;
import com.facebook.messaging.qrcode.plugins.mesettings.QrCodeSetting;
import com.facebook.messaging.usernamesetting.plugins.mesetting.usernamesetting.UsernameSettingImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34741GeY implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public AvatarTopProfileSectionSetting A06;
    public MsplitContactsImportSettings A07;
    public C1YE A08;
    public ActiveStatusSettingsRow A09;
    public QrCodeSetting A0A;
    public InterfaceC36308HNj A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public UsernameSettingImplementation A0G;
    public Object A0H;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[Catch: Exception -> 0x008c, all -> 0x0092, TryCatch #1 {Exception -> 0x008c, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:23:0x0051, B:25:0x005f, B:27:0x007b, B:29:0x0082, B:28:0x0080, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030, B:21:0x0049, B:18:0x0036, B:20:0x0046, B:33:0x0088, B:34:0x008b), top: B:46:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.usernamesetting.mesetting.usernamesetting.UsernameSettingImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.usernamesetting.plugins.mesetting.UsernamesettingMesettingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FS0.A00;
                        if (i2 != i || (bool = FS0.A01) == null) {
                            if (FS0.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.usernamesetting.mesetting.UsernamesettingMesettingKillSwitch");
                                try {
                                    try {
                                        FS0.A01 = true;
                                        FS0.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FS0.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        if (ECJ.A0F(fbUserSession).A03(fbUserSession, 27)) {
                            UsernameSettingImplementation usernameSettingImplementation = new UsernameSettingImplementation();
                            usernameSettingImplementation.A00 = fbUserSession;
                            usernameSettingImplementation.A01 = C273318u.A00(100085);
                            usernameSettingImplementation.A02 = C273318u.A00(163910);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = usernameSettingImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a1 A[Catch: Exception -> 0x02b2, all -> 0x02b8, PHI: r8
      0x02a1: PHI (r8v5 ??) = (r8v14 ?? I:??[boolean, int, float, short, byte, char]), (r8v7 ??), (r8v7 ??) binds: [B:127:0x0268, B:129:0x027d, B:131:0x028c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #14 {all -> 0x02b8, blocks: (B:110:0x022b, B:112:0x022f, B:114:0x0235, B:128:0x026a, B:130:0x027f, B:132:0x028e, B:135:0x02a4, B:136:0x02a8, B:134:0x02a1, B:115:0x023a, B:117:0x0240, B:119:0x0244, B:120:0x0249, B:126:0x0262, B:123:0x024f, B:125:0x025f, B:140:0x02ae, B:141:0x02b1, B:143:0x02b3, B:144:0x02b7), top: B:244:0x021f, outer: #3, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0328 A[Catch: all -> 0x0425, PHI: r8
      0x0328: PHI (r8v1 X.1YE) = (r8v18 X.1YE), (r8v19 X.1YE) binds: [B:106:0x0218, B:151:0x02ca] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0425, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0018, B:32:0x0098, B:29:0x008e, B:217:0x041d, B:218:0x0420, B:33:0x009b, B:35:0x00a1, B:37:0x00b9, B:208:0x0405, B:214:0x0412, B:40:0x00c3, B:42:0x00cb, B:44:0x00cf, B:60:0x0123, B:71:0x0142, B:68:0x0138, B:72:0x0145, B:74:0x014b, B:206:0x03fd, B:76:0x0169, B:78:0x0171, B:80:0x0177, B:93:0x01f8, B:102:0x0208, B:105:0x0212, B:107:0x021a, B:109:0x021f, B:133:0x029d, B:149:0x02c3, B:146:0x02b9, B:150:0x02c6, B:152:0x02cc, B:154:0x031e, B:157:0x0328, B:159:0x0330, B:161:0x0335, B:198:0x03cb, B:195:0x03bf, B:199:0x03ce, B:201:0x03d4, B:203:0x03f4, B:81:0x017f, B:82:0x019b, B:87:0x01aa, B:88:0x01ab, B:92:0x01e8, B:91:0x01c6, B:98:0x0204, B:100:0x0206, B:8:0x0024, B:10:0x0028, B:12:0x002e, B:20:0x0048, B:22:0x005d, B:24:0x0084, B:23:0x0082, B:13:0x0033, B:15:0x0039, B:17:0x003d, B:18:0x0042, B:26:0x0088, B:27:0x008c, B:36:0x00a9, B:212:0x0410, B:75:0x0153, B:153:0x02d4, B:202:0x03dc, B:45:0x00df, B:47:0x00e3, B:49:0x00e9, B:57:0x0103, B:59:0x0113, B:62:0x012a, B:63:0x012e, B:61:0x0127, B:50:0x00ee, B:52:0x00f4, B:54:0x00f8, B:55:0x00fd, B:65:0x0132, B:66:0x0136, B:110:0x022b, B:112:0x022f, B:114:0x0235, B:128:0x026a, B:130:0x027f, B:132:0x028e, B:135:0x02a4, B:136:0x02a8, B:134:0x02a1, B:115:0x023a, B:117:0x0240, B:119:0x0244, B:120:0x0249, B:126:0x0262, B:123:0x024f, B:125:0x025f, B:140:0x02ae, B:141:0x02b1, B:143:0x02b3, B:144:0x02b7, B:162:0x0341, B:164:0x0345, B:166:0x034b, B:182:0x0384, B:184:0x0397, B:185:0x03ae, B:181:0x0381, B:167:0x0350, B:169:0x0356, B:171:0x035a, B:172:0x035f, B:178:0x0378, B:175:0x0365, B:177:0x0375, B:189:0x03b4, B:190:0x03b7, B:192:0x03b9, B:193:0x03bd), top: B:231:0x000b, inners: #4, #7, #11, #13, #14, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0381 A[Catch: Exception -> 0x03b8, all -> 0x03be, TryCatch #17 {all -> 0x03be, blocks: (B:162:0x0341, B:164:0x0345, B:166:0x034b, B:182:0x0384, B:184:0x0397, B:185:0x03ae, B:181:0x0381, B:167:0x0350, B:169:0x0356, B:171:0x035a, B:172:0x035f, B:178:0x0378, B:175:0x0365, B:177:0x0375, B:189:0x03b4, B:190:0x03b7, B:192:0x03b9, B:193:0x03bd), top: B:246:0x0335, outer: #3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082 A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #15 {Exception -> 0x0087, blocks: (B:8:0x0024, B:10:0x0028, B:12:0x002e, B:20:0x0048, B:22:0x005d, B:24:0x0084, B:23:0x0082, B:13:0x0033, B:15:0x0039, B:17:0x003d, B:18:0x0042), top: B:235:0x0024, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3 A[Catch: all -> 0x0425, TryCatch #3 {all -> 0x0425, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0018, B:32:0x0098, B:29:0x008e, B:217:0x041d, B:218:0x0420, B:33:0x009b, B:35:0x00a1, B:37:0x00b9, B:208:0x0405, B:214:0x0412, B:40:0x00c3, B:42:0x00cb, B:44:0x00cf, B:60:0x0123, B:71:0x0142, B:68:0x0138, B:72:0x0145, B:74:0x014b, B:206:0x03fd, B:76:0x0169, B:78:0x0171, B:80:0x0177, B:93:0x01f8, B:102:0x0208, B:105:0x0212, B:107:0x021a, B:109:0x021f, B:133:0x029d, B:149:0x02c3, B:146:0x02b9, B:150:0x02c6, B:152:0x02cc, B:154:0x031e, B:157:0x0328, B:159:0x0330, B:161:0x0335, B:198:0x03cb, B:195:0x03bf, B:199:0x03ce, B:201:0x03d4, B:203:0x03f4, B:81:0x017f, B:82:0x019b, B:87:0x01aa, B:88:0x01ab, B:92:0x01e8, B:91:0x01c6, B:98:0x0204, B:100:0x0206, B:8:0x0024, B:10:0x0028, B:12:0x002e, B:20:0x0048, B:22:0x005d, B:24:0x0084, B:23:0x0082, B:13:0x0033, B:15:0x0039, B:17:0x003d, B:18:0x0042, B:26:0x0088, B:27:0x008c, B:36:0x00a9, B:212:0x0410, B:75:0x0153, B:153:0x02d4, B:202:0x03dc, B:45:0x00df, B:47:0x00e3, B:49:0x00e9, B:57:0x0103, B:59:0x0113, B:62:0x012a, B:63:0x012e, B:61:0x0127, B:50:0x00ee, B:52:0x00f4, B:54:0x00f8, B:55:0x00fd, B:65:0x0132, B:66:0x0136, B:110:0x022b, B:112:0x022f, B:114:0x0235, B:128:0x026a, B:130:0x027f, B:132:0x028e, B:135:0x02a4, B:136:0x02a8, B:134:0x02a1, B:115:0x023a, B:117:0x0240, B:119:0x0244, B:120:0x0249, B:126:0x0262, B:123:0x024f, B:125:0x025f, B:140:0x02ae, B:141:0x02b1, B:143:0x02b3, B:144:0x02b7, B:162:0x0341, B:164:0x0345, B:166:0x034b, B:182:0x0384, B:184:0x0397, B:185:0x03ae, B:181:0x0381, B:167:0x0350, B:169:0x0356, B:171:0x035a, B:172:0x035f, B:178:0x0378, B:175:0x0365, B:177:0x0375, B:189:0x03b4, B:190:0x03b7, B:192:0x03b9, B:193:0x03bd), top: B:231:0x000b, inners: #4, #7, #11, #13, #14, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127 A[Catch: Exception -> 0x0131, all -> 0x0137, PHI: r7
      0x0127: PHI (r7v9 ??) = (r7v13 ??), (r7v11 ??) binds: [B:56:0x0101, B:58:0x0111] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #13 {all -> 0x0137, blocks: (B:45:0x00df, B:47:0x00e3, B:49:0x00e9, B:57:0x0103, B:59:0x0113, B:62:0x012a, B:63:0x012e, B:61:0x0127, B:50:0x00ee, B:52:0x00f4, B:54:0x00f8, B:55:0x00fd, B:65:0x0132, B:66:0x0136), top: B:239:0x00df, outer: #3, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169 A[Catch: all -> 0x0425, PHI: r7
      0x0169: PHI (r7v1 X.1YE) = (r7v18 X.1YE), (r7v19 X.1YE) binds: [B:41:0x00c9, B:73:0x0149] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #3 {all -> 0x0425, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0018, B:32:0x0098, B:29:0x008e, B:217:0x041d, B:218:0x0420, B:33:0x009b, B:35:0x00a1, B:37:0x00b9, B:208:0x0405, B:214:0x0412, B:40:0x00c3, B:42:0x00cb, B:44:0x00cf, B:60:0x0123, B:71:0x0142, B:68:0x0138, B:72:0x0145, B:74:0x014b, B:206:0x03fd, B:76:0x0169, B:78:0x0171, B:80:0x0177, B:93:0x01f8, B:102:0x0208, B:105:0x0212, B:107:0x021a, B:109:0x021f, B:133:0x029d, B:149:0x02c3, B:146:0x02b9, B:150:0x02c6, B:152:0x02cc, B:154:0x031e, B:157:0x0328, B:159:0x0330, B:161:0x0335, B:198:0x03cb, B:195:0x03bf, B:199:0x03ce, B:201:0x03d4, B:203:0x03f4, B:81:0x017f, B:82:0x019b, B:87:0x01aa, B:88:0x01ab, B:92:0x01e8, B:91:0x01c6, B:98:0x0204, B:100:0x0206, B:8:0x0024, B:10:0x0028, B:12:0x002e, B:20:0x0048, B:22:0x005d, B:24:0x0084, B:23:0x0082, B:13:0x0033, B:15:0x0039, B:17:0x003d, B:18:0x0042, B:26:0x0088, B:27:0x008c, B:36:0x00a9, B:212:0x0410, B:75:0x0153, B:153:0x02d4, B:202:0x03dc, B:45:0x00df, B:47:0x00e3, B:49:0x00e9, B:57:0x0103, B:59:0x0113, B:62:0x012a, B:63:0x012e, B:61:0x0127, B:50:0x00ee, B:52:0x00f4, B:54:0x00f8, B:55:0x00fd, B:65:0x0132, B:66:0x0136, B:110:0x022b, B:112:0x022f, B:114:0x0235, B:128:0x026a, B:130:0x027f, B:132:0x028e, B:135:0x02a4, B:136:0x02a8, B:134:0x02a1, B:115:0x023a, B:117:0x0240, B:119:0x0244, B:120:0x0249, B:126:0x0262, B:123:0x024f, B:125:0x025f, B:140:0x02ae, B:141:0x02b1, B:143:0x02b3, B:144:0x02b7, B:162:0x0341, B:164:0x0345, B:166:0x034b, B:182:0x0384, B:184:0x0397, B:185:0x03ae, B:181:0x0381, B:167:0x0350, B:169:0x0356, B:171:0x035a, B:172:0x035f, B:178:0x0378, B:175:0x0365, B:177:0x0375, B:189:0x03b4, B:190:0x03b7, B:192:0x03b9, B:193:0x03bd), top: B:231:0x000b, inners: #4, #7, #11, #13, #14, #17 }] */
    /* JADX WARN: Type inference failed for: r0v126, types: [X.1dm] */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v13, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // p000X.HQR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        boolean zA0F;
        int i;
        boolean zA0F2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        GLA glaA02;
        long j2;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        boolean z;
        Boolean boolBZU2;
        SpannableString spannableString;
        boolean zA00;
        Boolean bool3;
        ?? r7;
        Object obj3;
        C1YE c1ye;
        Boolean boolBZU3;
        boolean zA002;
        Boolean bool4;
        Object obj4;
        ?? r8;
        Boolean boolBZU4;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = this.A08;
        String strA1F = ECF.A1F(c1ye2);
        try {
            try {
                try {
                    if (str.equals("AvatarSettingProfile")) {
                        if (this.A0C == null) {
                            atomicIntegerA15.getAndIncrement();
                            r7 = this.A08;
                            r7.A02("messaging.avatar.setting.profile.AvatarTopProfileSectionSetting");
                            try {
                                try {
                                    C4H2 c4h2 = this.A04;
                                    if (c4h2 == null || (boolBZU4 = c4h2.BZU("com.facebook.messaging.avatar.plugins.setting.AvatarSettingKillSwitch")) == null) {
                                        int i2 = C1Y5.A00;
                                        zA002 = (AbstractC33566Frk.A00 != i2 || (bool4 = AbstractC33566Frk.A01) == null) ? AbstractC33566Frk.A00(r7, atomicIntegerA15, i2) : bool4.booleanValue();
                                    } else {
                                        zA002 = boolBZU4.booleanValue();
                                    }
                                    if (zA002) {
                                        Context context = this.A00;
                                        r8 = this.A03;
                                        C24750yX.A0G(r8, 1);
                                        AbstractC272018e.A05(98577);
                                        if (GES.A00() == C0RG.A01) {
                                            InterfaceC36308HNj interfaceC36308HNj = this.A0B;
                                            C18O.A1L(context, 1, interfaceC36308HNj);
                                            AvatarTopProfileSectionSetting avatarTopProfileSectionSetting = new AvatarTopProfileSectionSetting();
                                            avatarTopProfileSectionSetting.A00 = context;
                                            avatarTopProfileSectionSetting.A01 = r8;
                                            avatarTopProfileSectionSetting.A02 = interfaceC36308HNj;
                                            avatarTopProfileSectionSetting.A03 = AnonymousClass016.A01(new C22445All(avatarTopProfileSectionSetting, 17));
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A06 = avatarTopProfileSectionSetting;
                                            obj4 = C1Y5.A02;
                                        } else {
                                            obj4 = C1Y5.A03;
                                        }
                                        this.A0C = obj4;
                                        C18P.A17(r7);
                                    }
                                } catch (Exception e) {
                                    this.A0C = C1Y5.A03;
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = r7.A00;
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
                            c1ye2.A04("messaging.avatar.setting.profile.AvatarTopProfileSectionSetting", strA1F);
                            AvatarTopProfileSectionSetting avatarTopProfileSectionSetting2 = this.A06;
                            glaA02 = ((C27560CxZ) avatarTopProfileSectionSetting2.A03.getValue()).A01(avatarTopProfileSectionSetting2.A00);
                            j2 = c1ye2.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                    } else {
                        C1YE c1ye3 = r7;
                        if (str.equals("ActiveStatusSetting")) {
                            C1YE c1ye4 = r7;
                            if (this.A0E == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye5 = this.A08;
                                String strA00 = C18M.A00(80);
                                c1ye5.A02("messaging.presence.core.activestatussettingsrow.ActiveStatusSettingsRow");
                                try {
                                    try {
                                        C4H2 c4h22 = this.A04;
                                        if (c4h22 == null || (boolBZU3 = c4h22.BZU(strA00)) == null) {
                                            int i3 = C1Y5.A00;
                                            zA00 = (C2PP.A00 != i3 || (bool3 = C2PP.A01) == null) ? C2PP.A00(c1ye5, atomicIntegerA15, i3) : bool3.booleanValue();
                                        } else {
                                            zA00 = boolBZU3.booleanValue();
                                        }
                                        if (zA00) {
                                            r7 = this.A03;
                                            C24750yX.A0G(r7, 0);
                                            if (ECI.A0L().A03(r7, 0)) {
                                                ActiveStatusSettingsRow activeStatusSettingsRow = new ActiveStatusSettingsRow();
                                                activeStatusSettingsRow.A00 = r7;
                                                activeStatusSettingsRow.A01 = C273318u.A00(82870);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A09 = activeStatusSettingsRow;
                                                obj3 = C1Y5.A02;
                                                c1ye = r7;
                                            } else {
                                                obj3 = C1Y5.A03;
                                                c1ye = r7;
                                            }
                                            this.A0E = obj3;
                                            C18P.A17(c1ye5);
                                            c1ye4 = c1ye;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye5.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    this.A0E = C1Y5.A03;
                                    throw e2;
                                }
                            }
                            c1ye3 = c1ye4;
                            if (this.A0E != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("messaging.presence.core.activestatussettingsrow.ActiveStatusSettingsRow", strA1F);
                                ActiveStatusSettingsRow activeStatusSettingsRow2 = this.A09;
                                Context context2 = this.A00;
                                C24750yX.A0G(context2, 0);
                                glaA02 = ((C27835D8s) C273418w.A0D(activeStatusSettingsRow2.A01)).A02(context2);
                                j2 = c1ye2.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            } else {
                                if (str.equals("Username") && A00()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2.A04("messaging.usernamesetting.mesetting.usernamesetting.UsernameSettingImplementation", strA1F);
                                    try {
                                        try {
                                            UsernameSettingImplementation usernameSettingImplementation = this.A0G;
                                            Context context3 = this.A00;
                                            C0X0 c0x0 = this.A01;
                                            InterfaceC36308HNj interfaceC36308HNj2 = this.A0B;
                                            FbUserSession fbUserSession = this.A03;
                                            C24750yX.A0G(context3, 0);
                                            C18Q.A0W(c0x0, interfaceC36308HNj2, fbUserSession);
                                            C24750yX.A0G(migColorScheme, 4);
                                            UserKey userKey = (UserKey) ECF.A1B();
                                            synchronized (usernameSettingImplementation) {
                                                C34132G8j c34132G8j = usernameSettingImplementation.A04;
                                                if (c34132G8j == null) {
                                                    c34132G8j = new C34132G8j();
                                                }
                                                usernameSettingImplementation.A04 = c34132G8j;
                                                c34132G8j.A00(context3, interfaceC36308HNj2, userKey);
                                            }
                                            GRY gryA00 = GRY.A00();
                                            GRY.A01(context3, gryA00, 2132029833);
                                            C273418w.A0G(usernameSettingImplementation.A02);
                                            if (C27825D8f.A00().length() == 0) {
                                                spannableString = null;
                                            } else {
                                                C273418w.A0G(usernameSettingImplementation.A02);
                                                int iBCT = migColorScheme.BCT();
                                                spannableString = new SpannableString(AbstractC10760Rg.A0Z("m.me/", C27825D8f.A00()));
                                                spannableString.setSpan(new ForegroundColorSpan(iBCT), 0, 4, 18);
                                            }
                                            gryA00.A07 = spannableString;
                                            gryA00.A00 = EnumC34131dQ.A0n;
                                            glaA02 = GLA.A00(gryA00, new DRK(1, context3, c0x0, fbUserSession, usernameSettingImplementation, migColorScheme));
                                            j2 = c1ye2.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        } catch (Exception e3) {
                                            throw e3;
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
                                } else {
                                    C1YE c1ye6 = r8;
                                    if (str.equals("MsplitContactsImport")) {
                                        ?? r82 = 1;
                                        ?? r83 = 1;
                                        if (this.A0D == null) {
                                            try {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye3 = this.A08;
                                                c1ye3.A02("messaging.dma.contactsimportsettings.impl.MsplitContactsImportSettings");
                                                try {
                                                    C4H2 c4h23 = this.A04;
                                                    if (c4h23 == null || (boolBZU2 = c4h23.BZU("com.facebook.messaging.dma.plugins.contactsimportsettings.DmaContactsimportsettingsKillSwitch")) == null) {
                                                        int i4 = C1Y5.A00;
                                                        int i5 = FRK.A00;
                                                        if (i5 != i4 || (bool2 = FRK.A01) == null) {
                                                            if (FRK.A01 == null || i5 != i4) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye3.A03("messaging.dma.contactsimportsettings.DmaContactsimportsettingsKillSwitch");
                                                                try {
                                                                    try {
                                                                        FRK.A01 = true;
                                                                        FRK.A00 = i4;
                                                                    } finally {
                                                                    }
                                                                } catch (Exception e4) {
                                                                    throw e4;
                                                                }
                                                            }
                                                            zBooleanValue2 = FRK.A01.booleanValue();
                                                        } else {
                                                            zBooleanValue2 = bool2.booleanValue();
                                                        }
                                                    } else {
                                                        zBooleanValue2 = boolBZU2.booleanValue();
                                                    }
                                                    if (zBooleanValue2) {
                                                        r83 = this.A03;
                                                        C24750yX.A0G(r83, 0);
                                                        if (C37651ju.A00((C37651ju) C272118f.A01(68039)) && C18N.A1X(C1CO.A03(), 72339618771437842L)) {
                                                            Context context4 = this.A00;
                                                            C24750yX.A0G(context4, 2);
                                                            MsplitContactsImportSettings msplitContactsImportSettings = new MsplitContactsImportSettings();
                                                            msplitContactsImportSettings.A01 = r83;
                                                            msplitContactsImportSettings.A00 = context4;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            this.A07 = msplitContactsImportSettings;
                                                            obj2 = C1Y5.A02;
                                                            z = r83;
                                                        } else {
                                                            obj2 = C1Y5.A03;
                                                            z = r83;
                                                        }
                                                        this.A0D = obj2;
                                                        C18P.A17(c1ye3);
                                                        r82 = z;
                                                    }
                                                } catch (Exception e5) {
                                                    this.A0D = C1Y5.A03;
                                                    throw e5;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                j = c1ye3.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        c1ye6 = r82;
                                        if (this.A0D == C1Y5.A03) {
                                            if (str.equals("QrCodeSetting")) {
                                                if (this.A0F == null) {
                                                    try {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye6 = this.A08;
                                                        c1ye6.A02("messaging.qrcode.mesettings.QrCodeSetting");
                                                        try {
                                                            C4H2 c4h24 = this.A04;
                                                            if (c4h24 == null || (boolBZU = c4h24.BZU("com.facebook.messaging.qrcode.plugins.QrcodeKillSwitch")) == null) {
                                                                int i6 = C1Y5.A00;
                                                                int i7 = AbstractC32619FRr.A00;
                                                                if (i7 != i6 || (bool = AbstractC32619FRr.A01) == null) {
                                                                    if (AbstractC32619FRr.A01 == null || i7 != i6) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye6.A03("messaging.qrcode.QrcodeKillSwitch");
                                                                        try {
                                                                            try {
                                                                                AbstractC32619FRr.A01 = true;
                                                                                AbstractC32619FRr.A00 = i6;
                                                                            } finally {
                                                                            }
                                                                        } catch (Exception e6) {
                                                                            throw e6;
                                                                        }
                                                                    }
                                                                    zBooleanValue = AbstractC32619FRr.A01.booleanValue();
                                                                } else {
                                                                    zBooleanValue = bool.booleanValue();
                                                                }
                                                            } else {
                                                                zBooleanValue = boolBZU.booleanValue();
                                                            }
                                                            if (zBooleanValue) {
                                                                Context context5 = this.A00;
                                                                FbUserSession fbUserSession2 = this.A03;
                                                                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 1), 72339631655356692L)) {
                                                                    InterfaceC875145m interfaceC875145m = this.A05;
                                                                    C24750yX.A0J(context5, interfaceC875145m);
                                                                    QrCodeSetting qrCodeSetting = new QrCodeSetting();
                                                                    qrCodeSetting.A01 = fbUserSession2;
                                                                    qrCodeSetting.A00 = context5;
                                                                    qrCodeSetting.A02 = interfaceC875145m;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    this.A0A = qrCodeSetting;
                                                                    obj = C1Y5.A02;
                                                                } else {
                                                                    obj = C1Y5.A03;
                                                                }
                                                                this.A0F = obj;
                                                                C18P.A17(c1ye6);
                                                            }
                                                        } catch (Exception e7) {
                                                            this.A0F = C1Y5.A03;
                                                            throw e7;
                                                        }
                                                    } finally {
                                                        th = th;
                                                        if (!zA0F2) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (this.A0F != C1Y5.A03) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye2.A04("messaging.qrcode.mesettings.QrCodeSetting", strA1F);
                                                    QrCodeSetting qrCodeSetting2 = this.A0A;
                                                    GRY gryA002 = GRY.A00();
                                                    GRY.A01(qrCodeSetting2.A00, gryA002, 2132031264);
                                                    gryA002.A00 = EnumC34131dQ.A6X;
                                                    glaA02 = Gv5.A02(gryA002, qrCodeSetting2, 90);
                                                    j2 = c1ye2.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                            }
                                            return null;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A04("messaging.dma.contactsimportsettings.impl.MsplitContactsImportSettings", strA1F);
                                        MsplitContactsImportSettings msplitContactsImportSettings2 = this.A07;
                                        AbstractC272018e.A05(99786);
                                        Intent intentA03 = AbstractC76803hP.A03();
                                        intentA03.putExtra(AbstractC44809L6o.A00(55), AbstractC76793hO.A00(169));
                                        intentA03.putExtra(AbstractC44809L6o.A00(160), AbstractC76793hO.A00(517));
                                        intentA03.putExtra("entrypoint", "me_settings");
                                        Context context6 = msplitContactsImportSettings2.A00;
                                        intentA03.setClass(context6, MsplitContactExportWebviewLauncher.class);
                                        intentA03.setFlags(268435456);
                                        glaA02 = GPK.A00(intentA03, EnumC34131dQ.A2F, null, C18N.A0t(context6, 2132027641));
                                        j2 = c1ye2.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    }
                                }
                                C0CT.A00(j2, 820237276);
                            }
                        }
                    }
                    return glaA02;
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                    i = 820237276;
                    C0CT.A00(j, i);
                    throw th;
                }
            } catch (Exception e8) {
                throw e8;
            }
        } finally {
            c1ye2.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A08);
    }

    @Override // p000X.HQR
    public void dispose() {
        C4EB c4eb;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.usernamesetting.mesetting.usernamesetting.UsernameSettingImplementation", "dispose");
                try {
                    try {
                        C34132G8j c34132G8j = this.A0G.A04;
                        if (c34132G8j != null) {
                            synchronized (c34132G8j) {
                                c4eb = c34132G8j.A00;
                                c34132G8j.A00 = null;
                            }
                            if (c4eb != null) {
                                c4eb.DGl();
                            }
                        }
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
        C18N.A19();
        ECI.A1Q(this.A08);
    }
}
