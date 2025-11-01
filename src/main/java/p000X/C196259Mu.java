package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.powerupsavatar.plugins.common.preview.AvatarPowerUpPreview;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196259Mu extends C1H4 {
    public FbUserSession A00;
    public C36550HYd A01;
    public Function1 A02;

    public static C26T A05(C1GB c1gb, C41681s6 c41681s6, C39274Il3 c39274Il3) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2U();
        c26uA012.A2S(EnumC49622Gn.FLEX_END);
        c26uA012.A2P(AvatarPowerUpPreview.A00(c39274Il3.A05, c41681s6));
        c26uA01.A2P(c26uA012.A00);
        c26uA01.A2P(c1gb);
        return c26uA01.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0373, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) == false) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0479, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) == false) goto L216;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ee A[Catch: all -> 0x050f, TRY_LEAVE, TryCatch #5 {all -> 0x050f, blocks: (B:3:0x00cc, B:5:0x00d2, B:14:0x012c, B:16:0x0134, B:53:0x01f4, B:55:0x01fa, B:57:0x020b, B:66:0x0242, B:68:0x0248, B:69:0x0255, B:71:0x025b, B:166:0x0461, B:168:0x0469, B:172:0x0473, B:175:0x047e, B:176:0x0481, B:73:0x0288, B:75:0x028c, B:101:0x02e5, B:98:0x02db, B:102:0x02e8, B:104:0x02ee, B:106:0x0313, B:109:0x031d, B:111:0x0321, B:137:0x037a, B:134:0x036d, B:138:0x037d, B:140:0x0381, B:142:0x03d4, B:145:0x03de, B:147:0x03e4, B:163:0x0458, B:61:0x0212, B:62:0x0215, B:20:0x013f, B:7:0x010c, B:9:0x0112, B:11:0x0123, B:23:0x0149, B:25:0x014f, B:40:0x01ad, B:45:0x01b7, B:112:0x032d, B:114:0x0331, B:116:0x0337, B:126:0x0356, B:128:0x0363, B:129:0x0365, B:117:0x033c, B:119:0x0342, B:121:0x0346, B:122:0x034b, B:131:0x0369, B:132:0x036b, B:56:0x0202, B:59:0x0210, B:72:0x0263, B:170:0x0471, B:105:0x02f6, B:141:0x0389, B:148:0x03ec, B:151:0x03fb, B:159:0x0413, B:162:0x043e, B:161:0x043a, B:26:0x0157, B:35:0x0182, B:38:0x01a2, B:39:0x01ab, B:36:0x018c, B:37:0x0196, B:43:0x01b5, B:76:0x0298, B:78:0x029c, B:80:0x02a2, B:90:0x02c2, B:92:0x02cf, B:93:0x02d1, B:89:0x02bf, B:81:0x02a7, B:83:0x02ad, B:85:0x02b1, B:86:0x02b6, B:95:0x02d5, B:96:0x02d9, B:6:0x00da, B:18:0x013d, B:10:0x011a), top: B:214:0x00cc, inners: #3, #6, #7, #9, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031d A[Catch: all -> 0x050f, TryCatch #5 {all -> 0x050f, blocks: (B:3:0x00cc, B:5:0x00d2, B:14:0x012c, B:16:0x0134, B:53:0x01f4, B:55:0x01fa, B:57:0x020b, B:66:0x0242, B:68:0x0248, B:69:0x0255, B:71:0x025b, B:166:0x0461, B:168:0x0469, B:172:0x0473, B:175:0x047e, B:176:0x0481, B:73:0x0288, B:75:0x028c, B:101:0x02e5, B:98:0x02db, B:102:0x02e8, B:104:0x02ee, B:106:0x0313, B:109:0x031d, B:111:0x0321, B:137:0x037a, B:134:0x036d, B:138:0x037d, B:140:0x0381, B:142:0x03d4, B:145:0x03de, B:147:0x03e4, B:163:0x0458, B:61:0x0212, B:62:0x0215, B:20:0x013f, B:7:0x010c, B:9:0x0112, B:11:0x0123, B:23:0x0149, B:25:0x014f, B:40:0x01ad, B:45:0x01b7, B:112:0x032d, B:114:0x0331, B:116:0x0337, B:126:0x0356, B:128:0x0363, B:129:0x0365, B:117:0x033c, B:119:0x0342, B:121:0x0346, B:122:0x034b, B:131:0x0369, B:132:0x036b, B:56:0x0202, B:59:0x0210, B:72:0x0263, B:170:0x0471, B:105:0x02f6, B:141:0x0389, B:148:0x03ec, B:151:0x03fb, B:159:0x0413, B:162:0x043e, B:161:0x043a, B:26:0x0157, B:35:0x0182, B:38:0x01a2, B:39:0x01ab, B:36:0x018c, B:37:0x0196, B:43:0x01b5, B:76:0x0298, B:78:0x029c, B:80:0x02a2, B:90:0x02c2, B:92:0x02cf, B:93:0x02d1, B:89:0x02bf, B:81:0x02a7, B:83:0x02ad, B:85:0x02b1, B:86:0x02b6, B:95:0x02d5, B:96:0x02d9, B:6:0x00da, B:18:0x013d, B:10:0x011a), top: B:214:0x00cc, inners: #3, #6, #7, #9, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fa A[Catch: all -> 0x050f, TRY_LEAVE, TryCatch #5 {all -> 0x050f, blocks: (B:3:0x00cc, B:5:0x00d2, B:14:0x012c, B:16:0x0134, B:53:0x01f4, B:55:0x01fa, B:57:0x020b, B:66:0x0242, B:68:0x0248, B:69:0x0255, B:71:0x025b, B:166:0x0461, B:168:0x0469, B:172:0x0473, B:175:0x047e, B:176:0x0481, B:73:0x0288, B:75:0x028c, B:101:0x02e5, B:98:0x02db, B:102:0x02e8, B:104:0x02ee, B:106:0x0313, B:109:0x031d, B:111:0x0321, B:137:0x037a, B:134:0x036d, B:138:0x037d, B:140:0x0381, B:142:0x03d4, B:145:0x03de, B:147:0x03e4, B:163:0x0458, B:61:0x0212, B:62:0x0215, B:20:0x013f, B:7:0x010c, B:9:0x0112, B:11:0x0123, B:23:0x0149, B:25:0x014f, B:40:0x01ad, B:45:0x01b7, B:112:0x032d, B:114:0x0331, B:116:0x0337, B:126:0x0356, B:128:0x0363, B:129:0x0365, B:117:0x033c, B:119:0x0342, B:121:0x0346, B:122:0x034b, B:131:0x0369, B:132:0x036b, B:56:0x0202, B:59:0x0210, B:72:0x0263, B:170:0x0471, B:105:0x02f6, B:141:0x0389, B:148:0x03ec, B:151:0x03fb, B:159:0x0413, B:162:0x043e, B:161:0x043a, B:26:0x0157, B:35:0x0182, B:38:0x01a2, B:39:0x01ab, B:36:0x018c, B:37:0x0196, B:43:0x01b5, B:76:0x0298, B:78:0x029c, B:80:0x02a2, B:90:0x02c2, B:92:0x02cf, B:93:0x02d1, B:89:0x02bf, B:81:0x02a7, B:83:0x02ad, B:85:0x02b1, B:86:0x02b6, B:95:0x02d5, B:96:0x02d9, B:6:0x00da, B:18:0x013d, B:10:0x011a), top: B:214:0x00cc, inners: #3, #6, #7, #9, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0248 A[Catch: all -> 0x050f, TryCatch #5 {all -> 0x050f, blocks: (B:3:0x00cc, B:5:0x00d2, B:14:0x012c, B:16:0x0134, B:53:0x01f4, B:55:0x01fa, B:57:0x020b, B:66:0x0242, B:68:0x0248, B:69:0x0255, B:71:0x025b, B:166:0x0461, B:168:0x0469, B:172:0x0473, B:175:0x047e, B:176:0x0481, B:73:0x0288, B:75:0x028c, B:101:0x02e5, B:98:0x02db, B:102:0x02e8, B:104:0x02ee, B:106:0x0313, B:109:0x031d, B:111:0x0321, B:137:0x037a, B:134:0x036d, B:138:0x037d, B:140:0x0381, B:142:0x03d4, B:145:0x03de, B:147:0x03e4, B:163:0x0458, B:61:0x0212, B:62:0x0215, B:20:0x013f, B:7:0x010c, B:9:0x0112, B:11:0x0123, B:23:0x0149, B:25:0x014f, B:40:0x01ad, B:45:0x01b7, B:112:0x032d, B:114:0x0331, B:116:0x0337, B:126:0x0356, B:128:0x0363, B:129:0x0365, B:117:0x033c, B:119:0x0342, B:121:0x0346, B:122:0x034b, B:131:0x0369, B:132:0x036b, B:56:0x0202, B:59:0x0210, B:72:0x0263, B:170:0x0471, B:105:0x02f6, B:141:0x0389, B:148:0x03ec, B:151:0x03fb, B:159:0x0413, B:162:0x043e, B:161:0x043a, B:26:0x0157, B:35:0x0182, B:38:0x01a2, B:39:0x01ab, B:36:0x018c, B:37:0x0196, B:43:0x01b5, B:76:0x0298, B:78:0x029c, B:80:0x02a2, B:90:0x02c2, B:92:0x02cf, B:93:0x02d1, B:89:0x02bf, B:81:0x02a7, B:83:0x02ad, B:85:0x02b1, B:86:0x02b6, B:95:0x02d5, B:96:0x02d9, B:6:0x00da, B:18:0x013d, B:10:0x011a), top: B:214:0x00cc, inners: #3, #6, #7, #9, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0255 A[Catch: all -> 0x050f, TryCatch #5 {all -> 0x050f, blocks: (B:3:0x00cc, B:5:0x00d2, B:14:0x012c, B:16:0x0134, B:53:0x01f4, B:55:0x01fa, B:57:0x020b, B:66:0x0242, B:68:0x0248, B:69:0x0255, B:71:0x025b, B:166:0x0461, B:168:0x0469, B:172:0x0473, B:175:0x047e, B:176:0x0481, B:73:0x0288, B:75:0x028c, B:101:0x02e5, B:98:0x02db, B:102:0x02e8, B:104:0x02ee, B:106:0x0313, B:109:0x031d, B:111:0x0321, B:137:0x037a, B:134:0x036d, B:138:0x037d, B:140:0x0381, B:142:0x03d4, B:145:0x03de, B:147:0x03e4, B:163:0x0458, B:61:0x0212, B:62:0x0215, B:20:0x013f, B:7:0x010c, B:9:0x0112, B:11:0x0123, B:23:0x0149, B:25:0x014f, B:40:0x01ad, B:45:0x01b7, B:112:0x032d, B:114:0x0331, B:116:0x0337, B:126:0x0356, B:128:0x0363, B:129:0x0365, B:117:0x033c, B:119:0x0342, B:121:0x0346, B:122:0x034b, B:131:0x0369, B:132:0x036b, B:56:0x0202, B:59:0x0210, B:72:0x0263, B:170:0x0471, B:105:0x02f6, B:141:0x0389, B:148:0x03ec, B:151:0x03fb, B:159:0x0413, B:162:0x043e, B:161:0x043a, B:26:0x0157, B:35:0x0182, B:38:0x01a2, B:39:0x01ab, B:36:0x018c, B:37:0x0196, B:43:0x01b5, B:76:0x0298, B:78:0x029c, B:80:0x02a2, B:90:0x02c2, B:92:0x02cf, B:93:0x02d1, B:89:0x02bf, B:81:0x02a7, B:83:0x02ad, B:85:0x02b1, B:86:0x02b6, B:95:0x02d5, B:96:0x02d9, B:6:0x00da, B:18:0x013d, B:10:0x011a), top: B:214:0x00cc, inners: #3, #6, #7, #9, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02bf A[Catch: Exception -> 0x02d4, all -> 0x02da, TryCatch #4 {Exception -> 0x02d4, blocks: (B:76:0x0298, B:78:0x029c, B:80:0x02a2, B:90:0x02c2, B:92:0x02cf, B:93:0x02d1, B:89:0x02bf, B:81:0x02a7, B:83:0x02ad, B:85:0x02b1, B:86:0x02b6), top: B:212:0x0298, outer: #11 }] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        long j;
        int i;
        C9KN c9kn;
        C9KN c9kn2;
        long j2;
        int iBOd;
        Object obj;
        Object obj2;
        C26T c26tA05;
        C1GB c1gbA0X;
        long j3;
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        boolean zA0F;
        boolean zA002;
        Boolean bool2;
        Boolean boolBZU2;
        EnumC113145Sj enumC113145SjA00;
        int i2;
        String strA08;
        C39274Il3 c39274Il3;
        C1GB c1gb;
        C1GB c1gb2;
        C1GB c1gb3;
        C24750yX.A0G(c479229a, 0);
        C36550HYd c36550HYd = this.A01;
        C200949g7 c200949g7 = (C200949g7) c36550HYd.A00;
        String str = c36550HYd.A02;
        InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c36550HYd.A01;
        C179488c8 c179488c8 = (C179488c8) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 68316);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        int iA00 = ((C178808ar) AbstractC272018e.A05(69216)).A00(AbstractC480329m.A00(c479229a), true);
        Integer num = C0RG.A00;
        C178458aD c178458aD = new C178458aD(interfaceC187048r6.BIw(), num, 0, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        FbUserSession fbUserSession = this.A00;
        C205249oY c205249oY = (C205249oY) C1Y5.A00("com_facebook_messaging_powerups_plugins_interfaces_previewwrapper_PowerupPreviewWrapperInterfaceSpec", "All", new Object[]{fbUserSession, c200949g7});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        int dimensionPixelSize = C18N.A0F(context).getDimensionPixelSize(C01882._name_removed__res_0x7f190117);
        EnumC179518cB enumC179518cB = EnumC179518cB.A04;
        EnumC179498c9 enumC179498c9 = EnumC179498c9.A03;
        C1290065y c1290065yA01 = c179488c8.A01(enumC179518cB, enumC179498c9, true);
        int iAcU = interfaceC187048r6.AcU(EnumC84603wV.A02, num);
        C178478aF c178478aFA05 = C178468aE.A05(c41681s6);
        c178478aFA05.A2P(fbUserSession);
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A01.A00 = iAcU;
        A4W a4w = c205249oY.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = a4w.A02;
        c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "getExtraBubbleLayer");
        try {
            try {
                try {
                    if (!A4W.A00(a4w)) {
                        if (A4W.A01(a4w)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.powerups.fire.previewwrapper.FirePowerupPreviewWrapper", "getExtraBubbleLayer");
                            C195369Jj c195369Jj = new C195369Jj();
                            c195369Jj.A00 = c1290065yA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            j2 = c1ye.A00;
                            c1gb2 = c195369Jj;
                            if (Systrace.A0F(j2)) {
                                c1gb3 = c195369Jj;
                                C0CT.A00(j2, 820237276);
                                c1gb2 = c1gb3;
                            }
                            c1ye.A00();
                            c1gb = c1gb2;
                            if (c1gb != null) {
                            }
                            C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
                            c178438aBA05.A2P(fbUserSession);
                            c178438aBA05.A2R(c178458aD);
                            c178438aBA05.A2S(interfaceC77103i2A0x.BjF(dimensionPixelSize, str));
                            ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r6.Af5();
                            atomicIntegerA15.getAndIncrement();
                            c1ye = a4w.A02;
                            c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "getTextColorOverride");
                            if (A4W.A02(a4w)) {
                            }
                            c178438aBA05.A01.A01 = iBOd;
                            c178438aBA05.A2Q(interfaceC187048r6);
                            c178478aFA05.A2Q(c178438aBA05.A2N());
                            c178478aFA05.A2R(interfaceC187048r6);
                            c178478aFA05.A1D(iA00);
                            C178468aE c178468aEA2N = c178478aFA05.A2N();
                            atomicIntegerA15.getAndIncrement();
                            c1ye = a4w.A02;
                            c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "wrapComponent");
                            if (A4W.A00(a4w)) {
                            }
                            c1ye.A00();
                            c1gbA0X = null;
                            C2GO c2goA00 = C2GL.A00(c41681s6);
                            if (c1gbA0X == null) {
                            }
                            c2goA00.A2P(c1gbA0X);
                            c2goA00.A2F(false);
                            C24895BnA c24895BnA = new C24895BnA(c2goA00.A2N());
                            C29Y c29y = C29X.A02;
                            C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A1G, new C22404Al4(this, 4), 2), C0RG.A0C, 2, false);
                            if (c200949g7 instanceof C39274Il3) {
                            }
                            C29X c29xA0U = AbstractC165637oT.A0U(c29xA0R, strA08, 0);
                            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                            c2h4A0V.A00(c24895BnA);
                            return C2H5.A0C(c41681s6, c2h4A0V, c29xA0U);
                        }
                        if (!A4W.A02(a4w)) {
                            c1ye.A00();
                            C178438aB c178438aBA052 = C178428aA.A05(c41681s6);
                            c178438aBA052.A2P(fbUserSession);
                            c178438aBA052.A2R(c178458aD);
                            c178438aBA052.A2S(interfaceC77103i2A0x.BjF(dimensionPixelSize, str));
                            ThreadViewColorScheme threadViewColorSchemeAf52 = interfaceC187048r6.Af5();
                            atomicIntegerA15.getAndIncrement();
                            c1ye = a4w.A02;
                            c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "getTextColorOverride");
                            if (A4W.A02(a4w)) {
                            }
                            c178438aBA052.A01.A01 = iBOd;
                            c178438aBA052.A2Q(interfaceC187048r6);
                            c178478aFA05.A2Q(c178438aBA052.A2N());
                            c178478aFA05.A2R(interfaceC187048r6);
                            c178478aFA05.A1D(iA00);
                            C178468aE c178468aEA2N2 = c178478aFA05.A2N();
                            atomicIntegerA15.getAndIncrement();
                            c1ye = a4w.A02;
                            c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "wrapComponent");
                            if (A4W.A00(a4w)) {
                            }
                            c1ye.A00();
                            c1gbA0X = null;
                            C2GO c2goA002 = C2GL.A00(c41681s6);
                            if (c1gbA0X == null) {
                            }
                            c2goA002.A2P(c1gbA0X);
                            c2goA002.A2F(false);
                            C24895BnA c24895BnA2 = new C24895BnA(c2goA002.A2N());
                            C29Y c29y2 = C29X.A02;
                            C29X c29xA0R2 = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A1G, new C22404Al4(this, 4), 2), C0RG.A0C, 2, false);
                            if (c200949g7 instanceof C39274Il3) {
                            }
                            C29X c29xA0U2 = AbstractC165637oT.A0U(c29xA0R2, strA08, 0);
                            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                            c2h4A0V2.A00(c24895BnA2);
                            return C2H5.A0C(c41681s6, c2h4A0V2, c29xA0U2);
                        }
                        try {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.powerupsavatar.common.preview.AvatarPowerUpPreview", "getExtraBubbleLayer");
                            try {
                                FbUserSession fbUserSession2 = a4w.A00;
                                C200949g7 c200949g72 = a4w.A03;
                                C24750yX.A0G(fbUserSession2, 0);
                                C24750yX.A0G(c200949g72, 3);
                                EnumC113145Sj enumC113145SjA002 = c200949g72.A00();
                                AbstractC57567Sr1 abstractC57567Sr1 = AbstractC57567Sr1.$redex_init_class;
                                int iOrdinal = enumC113145SjA002.ordinal();
                                if (iOrdinal == 10) {
                                    C9KN c9kn3 = new C9KN();
                                    c9kn3.A00 = fbUserSession2;
                                    c9kn3.A01 = c1290065yA01;
                                    c9kn3.A02 = null;
                                    c9kn = c9kn3;
                                } else if (iOrdinal == 12) {
                                    C195499Jw c195499Jw = new C195499Jw();
                                    c195499Jw.A00 = fbUserSession2;
                                    c195499Jw.A01 = c1290065yA01;
                                    c9kn = c195499Jw;
                                } else {
                                    if (iOrdinal != 11) {
                                        if (iOrdinal != 9) {
                                            c9kn2 = null;
                                        } else {
                                            C195379Jk c195379Jk = new C195379Jk();
                                            c195379Jk.A00 = c1290065yA01;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c9kn2 = c195379Jk;
                                        }
                                        C18P.A18(c1ye);
                                        c1ye.A00();
                                        c1gb = c9kn2;
                                        if (c1gb != null) {
                                        }
                                        C178438aB c178438aBA0522 = C178428aA.A05(c41681s6);
                                        c178438aBA0522.A2P(fbUserSession);
                                        c178438aBA0522.A2R(c178458aD);
                                        c178438aBA0522.A2S(interfaceC77103i2A0x.BjF(dimensionPixelSize, str));
                                        ThreadViewColorScheme threadViewColorSchemeAf522 = interfaceC187048r6.Af5();
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye = a4w.A02;
                                        c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "getTextColorOverride");
                                        if (A4W.A02(a4w)) {
                                        }
                                        c178438aBA0522.A01.A01 = iBOd;
                                        c178438aBA0522.A2Q(interfaceC187048r6);
                                        c178478aFA05.A2Q(c178438aBA0522.A2N());
                                        c178478aFA05.A2R(interfaceC187048r6);
                                        c178478aFA05.A1D(iA00);
                                        C178468aE c178468aEA2N22 = c178478aFA05.A2N();
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye = a4w.A02;
                                        c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "wrapComponent");
                                        if (A4W.A00(a4w)) {
                                        }
                                        c1ye.A00();
                                        c1gbA0X = null;
                                        C2GO c2goA0022 = C2GL.A00(c41681s6);
                                        if (c1gbA0X == null) {
                                        }
                                        c2goA0022.A2P(c1gbA0X);
                                        c2goA0022.A2F(false);
                                        C24895BnA c24895BnA22 = new C24895BnA(c2goA0022.A2N());
                                        C29Y c29y22 = C29X.A02;
                                        C29X c29xA0R22 = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A1G, new C22404Al4(this, 4), 2), C0RG.A0C, 2, false);
                                        if (c200949g7 instanceof C39274Il3) {
                                        }
                                        C29X c29xA0U22 = AbstractC165637oT.A0U(c29xA0R22, strA08, 0);
                                        C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s6);
                                        c2h4A0V22.A00(c24895BnA22);
                                        return C2H5.A0C(c41681s6, c2h4A0V22, c29xA0U22);
                                    }
                                    C195509Jx c195509Jx = new C195509Jx();
                                    c195509Jx.A00 = fbUserSession2;
                                    c195509Jx.A01 = c1290065yA01;
                                    c9kn = c195509Jx;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c9kn2 = c9kn;
                                C18P.A18(c1ye);
                                c1ye.A00();
                                c1gb = c9kn2;
                                if (c1gb != null) {
                                }
                                C178438aB c178438aBA05222 = C178428aA.A05(c41681s6);
                                c178438aBA05222.A2P(fbUserSession);
                                c178438aBA05222.A2R(c178458aD);
                                c178438aBA05222.A2S(interfaceC77103i2A0x.BjF(dimensionPixelSize, str));
                                ThreadViewColorScheme threadViewColorSchemeAf5222 = interfaceC187048r6.Af5();
                                atomicIntegerA15.getAndIncrement();
                                c1ye = a4w.A02;
                                c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "getTextColorOverride");
                                if (A4W.A02(a4w)) {
                                }
                                c178438aBA05222.A01.A01 = iBOd;
                                c178438aBA05222.A2Q(interfaceC187048r6);
                                c178478aFA05.A2Q(c178438aBA05222.A2N());
                                c178478aFA05.A2R(interfaceC187048r6);
                                c178478aFA05.A1D(iA00);
                                C178468aE c178468aEA2N222 = c178478aFA05.A2N();
                                atomicIntegerA15.getAndIncrement();
                                c1ye = a4w.A02;
                                c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "wrapComponent");
                                if (A4W.A00(a4w)) {
                                }
                                c1ye.A00();
                                c1gbA0X = null;
                                C2GO c2goA00222 = C2GL.A00(c41681s6);
                                if (c1gbA0X == null) {
                                }
                                c2goA00222.A2P(c1gbA0X);
                                c2goA00222.A2F(false);
                                C24895BnA c24895BnA222 = new C24895BnA(c2goA00222.A2N());
                                C29Y c29y222 = C29X.A02;
                                C29X c29xA0R222 = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A1G, new C22404Al4(this, 4), 2), C0RG.A0C, 2, false);
                                if (c200949g7 instanceof C39274Il3) {
                                }
                                C29X c29xA0U222 = AbstractC165637oT.A0U(c29xA0R222, strA08, 0);
                                C2H4 c2h4A0V222 = AbstractC165627oS.A0V(c41681s6);
                                c2h4A0V222.A00(c24895BnA222);
                                return C2H5.A0C(c41681s6, c2h4A0V222, c29xA0U222);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                            C0CT.A00(j, i);
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.powerups.celebration.previewwrapper.CelebrationPowerupPreviewWrapper", "getExtraBubbleLayer");
                    int iMax = Math.max(Math.max(c1290065yA01.A02, c1290065yA01.A03), Math.max(c1290065yA01.A00, c1290065yA01.A01));
                    C186948qs c186948qsA05 = C196959Po.A05(c41681s6);
                    C196959Po c196959Po = c186948qsA05.A01;
                    c196959Po.A02 = "preview";
                    BitSet bitSet = c186948qsA05.A02;
                    bitSet.set(2);
                    c196959Po.A00 = iMax;
                    bitSet.set(1);
                    c196959Po.A01 = AL3.A00;
                    C186948qs.A06(c186948qsA05, bitSet, 0);
                    C196959Po c196959Po2 = c186948qsA05.A01;
                    j2 = c1ye.A00;
                    c1gb3 = c196959Po2;
                    c1gb2 = c196959Po2;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                        c1gb2 = c1gb3;
                    }
                    c1ye.A00();
                    c1gb = c1gb2;
                    if (c1gb != null) {
                        c178478aFA05.A2Q(c1gb);
                    }
                    C178438aB c178438aBA052222 = C178428aA.A05(c41681s6);
                    c178438aBA052222.A2P(fbUserSession);
                    c178438aBA052222.A2R(c178458aD);
                    c178438aBA052222.A2S(interfaceC77103i2A0x.BjF(dimensionPixelSize, str));
                    ThreadViewColorScheme threadViewColorSchemeAf52222 = interfaceC187048r6.Af5();
                    atomicIntegerA15.getAndIncrement();
                    c1ye = a4w.A02;
                    c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "getTextColorOverride");
                    if (A4W.A02(a4w)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.powerupsavatar.common.preview.AvatarPowerUpPreview", "getTextColorOverride");
                        try {
                            try {
                                C24750yX.A0G(threadViewColorSchemeAf52222, 0);
                                iBOd = threadViewColorSchemeAf52222.A0E.BOd();
                                C18P.A18(c1ye);
                                c1ye.A00();
                            } catch (Throwable th2) {
                                C18P.A18(c1ye);
                                throw th2;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } else {
                        c1ye.A00();
                        iBOd = 0;
                    }
                    c178438aBA052222.A01.A01 = iBOd;
                    c178438aBA052222.A2Q(interfaceC187048r6);
                    c178478aFA05.A2Q(c178438aBA052222.A2N());
                    c178478aFA05.A2R(interfaceC187048r6);
                    c178478aFA05.A1D(iA00);
                    C178468aE c178468aEA2N2222 = c178478aFA05.A2N();
                    atomicIntegerA15.getAndIncrement();
                    c1ye = a4w.A02;
                    c1ye.A05("messaging.powerups.previewwrapper.PowerupPreviewWrapperInterfaceSpec", "wrapComponent");
                    if (A4W.A00(a4w)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.powerups.celebration.previewwrapper.CelebrationPowerupPreviewWrapper", "wrapComponent");
                        C18P.A18(c1ye);
                    } else {
                        try {
                            try {
                                if (A4W.A01(a4w)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.powerups.fire.previewwrapper.FirePowerupPreviewWrapper", "wrapComponent");
                                    c1gbA0X = new C38540IPh(c178468aEA2N2222, C29X.A02, AL4.A00, "Fire", ((C179488c8) C28231Dh.A01(context, 68316)).A01(enumC179518cB, enumC179498c9, true).A02, 0);
                                    j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, 820237276);
                                    }
                                } else if (a4w.A05 == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye2 = a4w.A02;
                                    c1ye2.A02("messaging.powerups.hearts.previewwrapper.HeartsPowerupPreviewWrapper");
                                    try {
                                        try {
                                            C4H2 c4h2 = a4w.A01;
                                            if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.powerups.plugins.hearts.HeartsPowerupKillSwitch")) == null) {
                                                int i3 = C1Y5.A00;
                                                zA002 = (AbstractC136266a8.A00 != i3 || (bool2 = AbstractC136266a8.A01) == null) ? AbstractC136266a8.A00(c1ye2, atomicIntegerA15, i3) : bool2.booleanValue();
                                            } else {
                                                zA002 = boolBZU2.booleanValue();
                                            }
                                            if (zA002) {
                                                C200949g7 c200949g73 = a4w.A03;
                                                C24750yX.A0G(c200949g73, 0);
                                                Object obj3 = c200949g73.A00() == EnumC113145Sj.A0F ? C1Y5.A02 : C1Y5.A03;
                                                a4w.A05 = obj3;
                                                C18P.A17(c1ye2);
                                                obj = a4w.A05;
                                                obj2 = C1Y5.A03;
                                                if (obj == obj2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.powerups.hearts.previewwrapper.HeartsPowerupPreviewWrapper", "wrapComponent");
                                                    C200949g7 c200949g74 = a4w.A03;
                                                    C24750yX.A0G(c200949g74, 2);
                                                    c1gbA0X = new Ls0(c178468aEA2N2222, (AL6) AbstractC272018e.A05(67285), c200949g74.A00().toString(), C17700kr.A00);
                                                    if (zA0F) {
                                                        C0CT.A00(j3, 820237276);
                                                    }
                                                } else {
                                                    if (a4w.A04 == null) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        C1YE c1ye3 = a4w.A02;
                                                        c1ye3.A02("messaging.powerups.giftbox.previewwrapper.GiftBoxPowerupPreviewWrapper");
                                                        try {
                                                            try {
                                                                C4H2 c4h22 = a4w.A01;
                                                                if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.powerups.plugins.giftbox.PowerupsGiftboxKillSwitch")) == null) {
                                                                    int i4 = C1Y5.A00;
                                                                    zA00 = (AbstractC136236a5.A00 != i4 || (bool = AbstractC136236a5.A01) == null) ? AbstractC136236a5.A00(c1ye3, atomicIntegerA15, i4) : bool.booleanValue();
                                                                } else {
                                                                    zA00 = boolBZU.booleanValue();
                                                                }
                                                                if (zA00) {
                                                                    C200949g7 c200949g75 = a4w.A03;
                                                                    C24750yX.A0G(c200949g75, 0);
                                                                    Object obj4 = c200949g75.A00() == EnumC113145Sj.A0D ? C1Y5.A02 : obj2;
                                                                    a4w.A04 = obj4;
                                                                    C18P.A17(c1ye3);
                                                                }
                                                            } catch (Exception e3) {
                                                                a4w.A04 = obj2;
                                                                throw e3;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            j = c1ye3.A00;
                                                        }
                                                    }
                                                    if (a4w.A04 != obj2) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.powerups.giftbox.previewwrapper.GiftBoxPowerupPreviewWrapper", "wrapComponent");
                                                        C200949g7 c200949g76 = a4w.A03;
                                                        C24750yX.A0G(c200949g76, 2);
                                                        AL5 al5 = (AL5) AbstractC272018e.A05(67615);
                                                        C1290065y c1290065yA012 = ((C179488c8) C28231Dh.A01(context, 68316)).A01(enumC179518cB, enumC179498c9, true);
                                                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                                                        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                                                        c26uA01.A1t(anonymousClass277, 1.0f);
                                                        c26uA01.A2P(c178468aEA2N2222);
                                                        C46131Lrl c46131LrlA05 = C46154LsP.A05(c41681s6);
                                                        AbstractC165647oU.A1D(al5, c46131LrlA05, c200949g76.A00().toString(), true);
                                                        c46131LrlA05.A1v(anonymousClass277, 1.0f);
                                                        c46131LrlA05.A2O(c1290065yA012.A02);
                                                        c26uA01.A2O(c46131LrlA05);
                                                        c1gbA0X = c26uA01.A00;
                                                        j3 = c1ye.A00;
                                                        if (Systrace.A0F(j3)) {
                                                            C0CT.A00(j3, 820237276);
                                                        }
                                                    } else if (A4W.A02(a4w)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.powerupsavatar.common.preview.AvatarPowerUpPreview", "wrapComponent");
                                                        C200949g7 c200949g77 = a4w.A03;
                                                        C24750yX.A0G(c200949g77, 2);
                                                        if (c200949g77 instanceof C39274Il3) {
                                                            C39274Il3 c39274Il32 = (C39274Il3) c200949g77;
                                                            EnumC113145Sj enumC113145Sj = c39274Il32.A08;
                                                            AbstractC57567Sr1 abstractC57567Sr12 = AbstractC57567Sr1.$redex_init_class;
                                                            int iOrdinal2 = enumC113145Sj.ordinal();
                                                            if (iOrdinal2 == 10 || iOrdinal2 == 12 || iOrdinal2 == 11) {
                                                                c26tA05 = A05(c178468aEA2N2222, c41681s6, c39274Il32);
                                                            } else if (iOrdinal2 != 9) {
                                                                c1gbA0X = null;
                                                            } else {
                                                                AL6 al6 = (AL6) AbstractC272018e.A05(67285);
                                                                C26T c26tA052 = A05(c178468aEA2N2222, c41681s6, c39274Il32);
                                                                C17700kr c17700kr = C17700kr.A00;
                                                                C24750yX.A0G(c26tA052, 1);
                                                                C18O.A1L("COMPOSER_HEART_INSTANCE_ID", 2, al6);
                                                                C9L5 c9l5 = new C9L5();
                                                                c9l5.A00 = c26tA052;
                                                                c9l5.A02 = "COMPOSER_HEART_INSTANCE_ID";
                                                                c9l5.A01 = al6;
                                                                c9l5.A03 = c17700kr;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c26tA05 = c9l5;
                                                            }
                                                            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                                                            c26uA012.A0y(117.0f);
                                                            C2GO c2goA0e = AbstractC165607oQ.A0e(c26tA05, c41681s6);
                                                            c2goA0e.A0h(96.0f);
                                                            c1gbA0X = AbstractC165607oQ.A0X(c26uA012, c2goA0e.A2N());
                                                        } else {
                                                            c1gbA0X = c178468aEA2N2222;
                                                        }
                                                        j3 = c1ye.A00;
                                                        if (Systrace.A0F(j3)) {
                                                            C0CT.A00(j3, 820237276);
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            j = c1ye2.A00;
                                            if (Systrace.A0F(j)) {
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e4) {
                                        a4w.A05 = C1Y5.A03;
                                        throw e4;
                                    }
                                } else {
                                    obj = a4w.A05;
                                    obj2 = C1Y5.A03;
                                    if (obj == obj2) {
                                    }
                                }
                                C2GO c2goA002222 = C2GL.A00(c41681s6);
                                if (c1gbA0X == null) {
                                    c1gbA0X = c178468aEA2N2222;
                                }
                                c2goA002222.A2P(c1gbA0X);
                                c2goA002222.A2F(false);
                                C24895BnA c24895BnA2222 = new C24895BnA(c2goA002222.A2N());
                                C29Y c29y2222 = C29X.A02;
                                C29X c29xA0R2222 = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A1G, new C22404Al4(this, 4), 2), C0RG.A0C, 2, false);
                                if ((c200949g7 instanceof C39274Il3) || (c39274Il3 = (C39274Il3) c200949g7) == null || (strA08 = c39274Il3.A0B) == null || AbstractC18130li.A0Q(strA08)) {
                                    enumC113145SjA00 = c200949g7.A00();
                                    AbstractC57566Sr0 abstractC57566Sr0 = AbstractC57566Sr0.$redex_init_class;
                                    switch (enumC113145SjA00.ordinal()) {
                                        case 1:
                                            i2 = 2132030642;
                                            break;
                                        case 2:
                                            i2 = 2132030641;
                                            break;
                                        case 3:
                                            i2 = 2132030639;
                                            break;
                                        case 4:
                                            i2 = 2132030640;
                                            break;
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        default:
                                            i2 = 2132032874;
                                            break;
                                        case 9:
                                            i2 = 2132018992;
                                            break;
                                        case 10:
                                            i2 = 2132018989;
                                            break;
                                        case 11:
                                            i2 = 2132018991;
                                            break;
                                        case 12:
                                            i2 = 2132018990;
                                            break;
                                    }
                                    strA08 = AbstractC480029j.A08(c479229a, i2);
                                }
                                C29X c29xA0U2222 = AbstractC165637oT.A0U(c29xA0R2222, strA08, 0);
                                C2H4 c2h4A0V2222 = AbstractC165627oS.A0V(c41681s6);
                                c2h4A0V2222.A00(c24895BnA2222);
                                return C2H5.A0C(c41681s6, c2h4A0V2222, c29xA0U2222);
                            } finally {
                                th = th;
                                j = c1ye.A00;
                            }
                        } catch (Exception e5) {
                            throw e5;
                        }
                    }
                    c1ye.A00();
                    c1gbA0X = null;
                    C2GO c2goA0022222 = C2GL.A00(c41681s6);
                    if (c1gbA0X == null) {
                    }
                    c2goA0022222.A2P(c1gbA0X);
                    c2goA0022222.A2F(false);
                    C24895BnA c24895BnA22222 = new C24895BnA(c2goA0022222.A2N());
                    C29Y c29y22222 = C29X.A02;
                    C29X c29xA0R22222 = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A1G, new C22404Al4(this, 4), 2), C0RG.A0C, 2, false);
                    if (c200949g7 instanceof C39274Il3) {
                        enumC113145SjA00 = c200949g7.A00();
                        AbstractC57566Sr0 abstractC57566Sr02 = AbstractC57566Sr0.$redex_init_class;
                        switch (enumC113145SjA00.ordinal()) {
                        }
                        strA08 = AbstractC480029j.A08(c479229a, i2);
                    }
                    C29X c29xA0U22222 = AbstractC165637oT.A0U(c29xA0R22222, strA08, 0);
                    C2H4 c2h4A0V22222 = AbstractC165627oS.A0V(c41681s6);
                    c2h4A0V22222.A00(c24895BnA22222);
                    return C2H5.A0C(c41681s6, c2h4A0V22222, c29xA0U22222);
                } catch (Throwable th5) {
                    th = th5;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
                C0CT.A00(j, i);
            } catch (Exception e6) {
                throw e6;
            }
        } finally {
            c1ye.A00();
        }
    }
}
