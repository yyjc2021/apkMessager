package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.KXh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43085KXh implements Runnable {
    public static final String __redex_internal_original_name = "FDSText$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ FDSText A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43085KXh(C41797Jnk c41797Jnk, FDSText fDSText, C479229a c479229a, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = fDSText;
        this.A02 = c479229a;
    }

    /* JADX WARN: Failed to calculate best type for var: r40v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 40, insn: 0x0440: MOVE (r0 I:??[OBJECT, ARRAY]) = (r40 I:??[OBJECT, ARRAY]), block:B:175:0x0440 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a0 A[Catch: all -> 0x043f, PHI: r12
      0x02a0: PHI (r12v9 X.29W) = (r12v3 X.29W), (r12v10 X.29W) binds: [B:105:0x029e, B:103:0x029a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x043f, blocks: (B:2:0x0000, B:4:0x0038, B:6:0x004d, B:8:0x0051, B:9:0x005a, B:11:0x0074, B:13:0x0078, B:33:0x00ac, B:34:0x00ae, B:42:0x0114, B:43:0x0116, B:49:0x0146, B:51:0x014e, B:53:0x0164, B:54:0x0172, B:57:0x017a, B:60:0x017f, B:62:0x01ce, B:63:0x0203, B:65:0x020b, B:66:0x020f, B:68:0x0217, B:70:0x021d, B:72:0x0221, B:73:0x0227, B:75:0x0232, B:99:0x028d, B:102:0x0298, B:106:0x02a0, B:108:0x02a4, B:109:0x02a8, B:115:0x02b4, B:117:0x02b8, B:125:0x02dc, B:127:0x02e2, B:131:0x02f7, B:133:0x0300, B:135:0x033b, B:136:0x0343, B:138:0x0379, B:139:0x037c, B:141:0x0383, B:142:0x038b, B:132:0x02fc, B:120:0x02c4, B:104:0x029c, B:100:0x0292, B:76:0x023d, B:78:0x0244, B:80:0x0248, B:82:0x024c, B:85:0x0252, B:87:0x0258, B:93:0x026e, B:94:0x0270, B:95:0x0277, B:40:0x00e1, B:41:0x0108, B:39:0x00b9, B:15:0x007e, B:18:0x008b, B:20:0x008f, B:22:0x0093, B:24:0x0097, B:26:0x009b, B:28:0x009f, B:30:0x00a3, B:32:0x00a9, B:16:0x0081, B:143:0x0398, B:145:0x03ad, B:146:0x03af, B:147:0x03b9, B:148:0x03bc, B:149:0x03c0, B:150:0x03c1, B:156:0x03d2, B:158:0x03e9, B:159:0x03eb, B:161:0x03f0, B:163:0x03f6, B:164:0x03fa, B:166:0x0400, B:167:0x041a, B:169:0x041e, B:171:0x0422, B:172:0x042d, B:151:0x03c4, B:152:0x03c7, B:153:0x03ca, B:154:0x03cd, B:155:0x03d0), top: B:177:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b1 A[PHI: r12
      0x02b1: PHI (r12v4 X.29W) = (r12v3 X.29W), (r12v9 X.29W) binds: [B:105:0x029e, B:107:0x02a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b8 A[Catch: all -> 0x043f, PHI: r11 r12
      0x02b8: PHI (r11v5 int) = (r11v2 int), (r11v6 int) binds: [B:114:0x02b2, B:116:0x02b6] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r12v7 X.29W) = (r12v4 X.29W), (r12v8 X.29W) binds: [B:114:0x02b2, B:116:0x02b6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x043f, blocks: (B:2:0x0000, B:4:0x0038, B:6:0x004d, B:8:0x0051, B:9:0x005a, B:11:0x0074, B:13:0x0078, B:33:0x00ac, B:34:0x00ae, B:42:0x0114, B:43:0x0116, B:49:0x0146, B:51:0x014e, B:53:0x0164, B:54:0x0172, B:57:0x017a, B:60:0x017f, B:62:0x01ce, B:63:0x0203, B:65:0x020b, B:66:0x020f, B:68:0x0217, B:70:0x021d, B:72:0x0221, B:73:0x0227, B:75:0x0232, B:99:0x028d, B:102:0x0298, B:106:0x02a0, B:108:0x02a4, B:109:0x02a8, B:115:0x02b4, B:117:0x02b8, B:125:0x02dc, B:127:0x02e2, B:131:0x02f7, B:133:0x0300, B:135:0x033b, B:136:0x0343, B:138:0x0379, B:139:0x037c, B:141:0x0383, B:142:0x038b, B:132:0x02fc, B:120:0x02c4, B:104:0x029c, B:100:0x0292, B:76:0x023d, B:78:0x0244, B:80:0x0248, B:82:0x024c, B:85:0x0252, B:87:0x0258, B:93:0x026e, B:94:0x0270, B:95:0x0277, B:40:0x00e1, B:41:0x0108, B:39:0x00b9, B:15:0x007e, B:18:0x008b, B:20:0x008f, B:22:0x0093, B:24:0x0097, B:26:0x009b, B:28:0x009f, B:30:0x00a3, B:32:0x00a9, B:16:0x0081, B:143:0x0398, B:145:0x03ad, B:146:0x03af, B:147:0x03b9, B:148:0x03bc, B:149:0x03c0, B:150:0x03c1, B:156:0x03d2, B:158:0x03e9, B:159:0x03eb, B:161:0x03f0, B:163:0x03f6, B:164:0x03fa, B:166:0x0400, B:167:0x041a, B:169:0x041e, B:171:0x0422, B:172:0x042d, B:151:0x03c4, B:152:0x03c7, B:153:0x03ca, B:154:0x03cd, B:155:0x03d0), top: B:177:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c4 A[Catch: all -> 0x043f, PHI: r10 r11 r12
      0x02c4: PHI (r10v6 X.2Gy) = (r10v8 X.2Gy), (r10v9 X.2Gy) binds: [B:118:0x02ba, B:116:0x02b6] A[DONT_GENERATE, DONT_INLINE]
      0x02c4: PHI (r11v3 int) = (r11v5 int), (r11v6 int) binds: [B:118:0x02ba, B:116:0x02b6] A[DONT_GENERATE, DONT_INLINE]
      0x02c4: PHI (r12v5 X.29W) = (r12v7 X.29W), (r12v8 X.29W) binds: [B:118:0x02ba, B:116:0x02b6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x043f, blocks: (B:2:0x0000, B:4:0x0038, B:6:0x004d, B:8:0x0051, B:9:0x005a, B:11:0x0074, B:13:0x0078, B:33:0x00ac, B:34:0x00ae, B:42:0x0114, B:43:0x0116, B:49:0x0146, B:51:0x014e, B:53:0x0164, B:54:0x0172, B:57:0x017a, B:60:0x017f, B:62:0x01ce, B:63:0x0203, B:65:0x020b, B:66:0x020f, B:68:0x0217, B:70:0x021d, B:72:0x0221, B:73:0x0227, B:75:0x0232, B:99:0x028d, B:102:0x0298, B:106:0x02a0, B:108:0x02a4, B:109:0x02a8, B:115:0x02b4, B:117:0x02b8, B:125:0x02dc, B:127:0x02e2, B:131:0x02f7, B:133:0x0300, B:135:0x033b, B:136:0x0343, B:138:0x0379, B:139:0x037c, B:141:0x0383, B:142:0x038b, B:132:0x02fc, B:120:0x02c4, B:104:0x029c, B:100:0x0292, B:76:0x023d, B:78:0x0244, B:80:0x0248, B:82:0x024c, B:85:0x0252, B:87:0x0258, B:93:0x026e, B:94:0x0270, B:95:0x0277, B:40:0x00e1, B:41:0x0108, B:39:0x00b9, B:15:0x007e, B:18:0x008b, B:20:0x008f, B:22:0x0093, B:24:0x0097, B:26:0x009b, B:28:0x009f, B:30:0x00a3, B:32:0x00a9, B:16:0x0081, B:143:0x0398, B:145:0x03ad, B:146:0x03af, B:147:0x03b9, B:148:0x03bc, B:149:0x03c0, B:150:0x03c1, B:156:0x03d2, B:158:0x03e9, B:159:0x03eb, B:161:0x03f0, B:163:0x03f6, B:164:0x03fa, B:166:0x0400, B:167:0x041a, B:169:0x041e, B:171:0x0422, B:172:0x042d, B:151:0x03c4, B:152:0x03c7, B:153:0x03ca, B:154:0x03cd, B:155:0x03d0), top: B:177:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017a A[Catch: all -> 0x043f, TryCatch #0 {all -> 0x043f, blocks: (B:2:0x0000, B:4:0x0038, B:6:0x004d, B:8:0x0051, B:9:0x005a, B:11:0x0074, B:13:0x0078, B:33:0x00ac, B:34:0x00ae, B:42:0x0114, B:43:0x0116, B:49:0x0146, B:51:0x014e, B:53:0x0164, B:54:0x0172, B:57:0x017a, B:60:0x017f, B:62:0x01ce, B:63:0x0203, B:65:0x020b, B:66:0x020f, B:68:0x0217, B:70:0x021d, B:72:0x0221, B:73:0x0227, B:75:0x0232, B:99:0x028d, B:102:0x0298, B:106:0x02a0, B:108:0x02a4, B:109:0x02a8, B:115:0x02b4, B:117:0x02b8, B:125:0x02dc, B:127:0x02e2, B:131:0x02f7, B:133:0x0300, B:135:0x033b, B:136:0x0343, B:138:0x0379, B:139:0x037c, B:141:0x0383, B:142:0x038b, B:132:0x02fc, B:120:0x02c4, B:104:0x029c, B:100:0x0292, B:76:0x023d, B:78:0x0244, B:80:0x0248, B:82:0x024c, B:85:0x0252, B:87:0x0258, B:93:0x026e, B:94:0x0270, B:95:0x0277, B:40:0x00e1, B:41:0x0108, B:39:0x00b9, B:15:0x007e, B:18:0x008b, B:20:0x008f, B:22:0x0093, B:24:0x0097, B:26:0x009b, B:28:0x009f, B:30:0x00a3, B:32:0x00a9, B:16:0x0081, B:143:0x0398, B:145:0x03ad, B:146:0x03af, B:147:0x03b9, B:148:0x03bc, B:149:0x03c0, B:150:0x03c1, B:156:0x03d2, B:158:0x03e9, B:159:0x03eb, B:161:0x03f0, B:163:0x03f6, B:164:0x03fa, B:166:0x0400, B:167:0x041a, B:169:0x041e, B:171:0x0422, B:172:0x042d, B:151:0x03c4, B:152:0x03c7, B:153:0x03ca, B:154:0x03cd, B:155:0x03d0), top: B:177:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0267  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        RunnableC43085KXh runnableC43085KXh;
        EnumC39830Ivb enumC39830Ivb;
        Boolean bool;
        Map map;
        EnumC41571rt enumC41571rt;
        C4A5 c4a5A01;
        float fA06;
        float fA062;
        float fA063;
        long j;
        IF9 if9;
        CharSequence charSequence;
        long j2;
        Integer numValueOf;
        boolean z;
        FFu[] fFuArr;
        boolean z2;
        int iA00;
        int i;
        EnumC49722Gy enumC49722Gy;
        TextUtils.TruncateAt truncateAt;
        int i2;
        int i3;
        boolean z3;
        Boolean bool2;
        K6A k6a;
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i4 = c41797Jnk.A00;
            c41797Jnk.A03(i4);
            c41797Jnk.A05("component", "FDSTextKComponent");
            c41797Jnk.A00();
            C03G c03g = this.A03;
            FDSText fDSText = this.A01;
            C479229a c479229a = this.A02;
            if (C18N.A1X(C41868Jqo.A01(), 72342273060446756L)) {
                C271818c c271818cA00 = C271818c.A00(66287);
                C41966Jsb c41966Jsb = C41922Jrn.A05;
                C41681s6 c41681s6 = c479229a.A06;
                C41922Jrn c41922JrnA03 = c41966Jsb.A03(c41681s6);
                IF1 if1 = fDSText.A05;
                C41673JlX c41673JlX = (if1 == null || (k6a = if1.A05) == null) ? new C41673JlX(fDSText.A00) : new C41673JlX(k6a.A01, k6a.A00);
                EnumC39850Ivv enumC39850Ivv = fDSText.A02;
                C24750yX.A0G(enumC39850Ivv, 0);
                EnumC40022Iym enumC40022IymA03 = AbstractC41982JtD.A03(enumC39850Ivv);
                Context contextA00 = C41681s6.A00(c41681s6);
                Typeface typefaceA01 = AbstractC41982JtD.A01(contextA00, c41922JrnA03, enumC40022IymA03);
                C40608JKz c40608JKz = fDSText.A03;
                int iOrdinal = (((c40608JKz == null || (bool2 = c40608JKz.A00) == null || bool2.booleanValue()) && (enumC41571rt = c41673JlX.A02) != null && (enumC41571rt == EnumC41571rt.A0q || enumC41571rt == EnumC41571rt.A1E || enumC41571rt == EnumC41571rt.A1Z || enumC41571rt == EnumC41571rt.A22 || enumC41571rt == EnumC41571rt.A1W || enumC41571rt == EnumC41571rt.A1s) && fDSText.A04 == EnumC39824IvV.A07) ? EnumC39824IvV.A03 : fDSText.A04).ordinal();
                if (iOrdinal == 2) {
                    c4a5A01 = C41868Jqo.A01();
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A01;
                    fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092684400L);
                    fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089538665L);
                    fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092618863L);
                    j = 73184224089735275L;
                } else if (iOrdinal != 5) {
                    if9 = IF9.A04;
                    boolean zA0Q = C24750yX.A0Q(0, c41922JrnA03, enumC40022IymA03);
                    float fA03 = c41922JrnA03.A03(AbstractC41982JtD.A02(enumC40022IymA03));
                    contextA00.getResources().getConfiguration();
                    int iA02 = c41681s6.A0E.A02(fA03);
                    charSequence = fDSText.A06;
                    CharSequence charSequenceBjF = charSequence;
                    if ((charSequence instanceof Spanned) || if1 == null || Boolean.valueOf(if1.A0C) == null) {
                        j2 = 9221401712017801216L;
                        numValueOf = null;
                        z = false;
                    } else {
                        j2 = if1.A02;
                        numValueOf = Integer.valueOf(JCW.A00(EnumC41571rt.A11, c41681s6));
                        Spanned spanned = (Spanned) charSequenceBjF;
                        if (spanned != null) {
                            z = true;
                            fFuArr = (FFu[]) spanned.getSpans(0, charSequenceBjF.length(), FFu.class);
                            C29Y c29y = C29X.A02;
                            if (fFuArr != null) {
                                boolean z4 = fFuArr.length == 0;
                                C29X c29xA00 = null;
                                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0u, Boolean.valueOf(!z4), 2));
                                AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                                long jA05 = FDSText.A05(fDSText, anonymousClass277);
                                AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
                                long jA052 = FDSText.A05(fDSText, anonymousClass2772);
                                long jA053 = FDSText.A05(fDSText, AnonymousClass277.START);
                                long jA054 = FDSText.A05(fDSText, AnonymousClass277.END);
                                C29X c29xA002 = C61682qx.A00(c29xA0d, C0RG.A09, 0, jA053);
                                Integer num = C0RG.A0A;
                                C29X c29xA0M = AbstractC165637oT.A0M(c29xA002, AbstractC165607oQ.A0s(num, 0, jA05), 0, jA054);
                                Integer num2 = C0RG.A0D;
                                C29X c29xA003 = C61682qx.A00(c29xA0M, num2, 0, jA052);
                                if (typefaceA01 != null) {
                                    int iA022 = AbstractC165617oR.A02(c479229a, FDSText.A05(fDSText, anonymousClass277));
                                    int iA023 = AbstractC165617oR.A02(c479229a, FDSText.A05(fDSText, anonymousClass2772));
                                    int[] iArrA01 = AbstractC41836JqG.A01(typefaceA01, new C41797Jnk(), iA02);
                                    c29xA00 = C61682qx.A00(C61682qx.A00(null, num, 0, (iA022 - iArrA01[zA0Q ? 1 : 0]) | 9221401712017801216L), num2, 0, 9221401712017801216L | (iA023 - iArrA01[2]));
                                }
                                C29X c29xA004 = c29xA003.A00(c29xA00);
                                HTO hto = fDSText.A01;
                                C29X c29xA005 = c29xA004.A00(hto != null ? hto.A01 : null);
                                if (if1 == null || if1.A0D != zA0Q) {
                                    charSequenceBjF = ((InterfaceC77103i2) c271818cA00.get()).BjF(iA02, charSequenceBjF);
                                }
                                EnumC41571rt enumC41571rt2 = c41673JlX.A02;
                                if (enumC41571rt2 == null) {
                                    iA00 = c41673JlX.A00(contextA00);
                                } else {
                                    if (enumC39850Ivv == EnumC39850Ivv.A0M || enumC39850Ivv == EnumC39850Ivv.A0N || enumC39850Ivv == EnumC39850Ivv.A0O) {
                                        z2 = true;
                                        boolean zA1W = C18O.A1W(enumC41571rt2, EnumC41571rt.A20);
                                        boolean z5 = C18N.A08(C41868Jqo.A01(), 72622429482255392L) > 0;
                                        if (z2 && zA1W && z5) {
                                            enumC41571rt2 = EnumC41571rt.A0w;
                                        }
                                        iA00 = JCW.A00(enumC41571rt2, c41681s6);
                                    } else {
                                        z2 = false;
                                        if (enumC39850Ivv == EnumC39850Ivv.A0Q) {
                                        }
                                        boolean zA1W2 = C18O.A1W(enumC41571rt2, EnumC41571rt.A20);
                                        if (C18N.A08(C41868Jqo.A01(), 72622429482255392L) > 0) {
                                        }
                                        if (z2) {
                                            enumC41571rt2 = EnumC41571rt.A0w;
                                        }
                                        iA00 = JCW.A00(enumC41571rt2, c41681s6);
                                    }
                                }
                                long jA0A = AbstractC165637oT.A0A(fA03);
                                float f = if9.A03;
                                int iArgb = f > 0.0f ? Color.argb((int) (if9.A02 * 255.0f), 0, 0, 0) : -7829368;
                                long jA04 = f > 0.0f ? AbstractC22352AkD.A04(f) : AbstractC165617oR.A04();
                                if (if1 == null || (c29w = if1.A06) == null) {
                                    C29W c29w = C29W.A04;
                                    if (if1 != null) {
                                        Integer num3 = if1.A08;
                                        if (num3 != null) {
                                            switch (num3.intValue()) {
                                                case 1:
                                                    i = 1;
                                                    break;
                                                case 2:
                                                    i = 2;
                                                    break;
                                                default:
                                                    i = 0;
                                                    break;
                                            }
                                        } else {
                                            i = 0;
                                            if (if1 == null) {
                                                enumC49722Gy = EnumC49722Gy.A04;
                                                if (if1 == null) {
                                                    truncateAt = null;
                                                    i2 = Integer.MIN_VALUE;
                                                    i3 = Integer.MAX_VALUE;
                                                    z3 = false;
                                                } else {
                                                    truncateAt = if1.A04;
                                                    i2 = if1.A01;
                                                    i3 = if1.A00;
                                                    if (if1.A0E == zA0Q) {
                                                        z3 = true;
                                                        if (f > 1.0f) {
                                                            z3 = false;
                                                        }
                                                    }
                                                }
                                                float f2 = if9.A01;
                                                Integer numValueOf2 = f2 > 0.0f ? Integer.valueOf(Color.argb((int) (if9.A00 * 255.0f), 0, 0, 0)) : null;
                                                long jA042 = f2 > 0.0f ? AbstractC22352AkD.A04(f2) : AbstractC165617oR.A04();
                                                long jA043 = AbstractC165617oR.A04();
                                                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6, charSequenceBjF, 0, iA00);
                                                AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, jA0A);
                                                c2imA0Y.A2v(typefaceA01);
                                                c2imA0Y.A2n(iArgb);
                                                c2imA0Y.A2g(AbstractC22358AkJ.A01(c479229a, jA04));
                                                c2imA0Y.A2c(AbstractC22358AkJ.A01(c479229a, jA043));
                                                c2imA0Y.A2e(AbstractC22358AkJ.A01(c479229a, jA043));
                                                c2imA0Y.A2b(AbstractC22358AkJ.A01(c479229a, jA042));
                                                if (numValueOf2 != null) {
                                                    c2imA0Y.A01.A0N = numValueOf2.intValue();
                                                }
                                                c2imA0Y.A30(c29w);
                                                c2imA0Y.A2k(i);
                                                c2imA0Y.A31(enumC49722Gy);
                                                c2imA0Y.A2V();
                                                c2imA0Y.A37(false);
                                                c2imA0Y.A2m(i2);
                                                c2imA0Y.A2l(i3);
                                                c2imA0Y.A33(null);
                                                AbstractC22361AkM.A1M(c479229a, c2imA0Y, j2);
                                                c2imA0Y.A2Z(0.0f);
                                                c2imA0Y.A39(false);
                                                c2imA0Y.A35(z);
                                                c2imA0Y.A38(false);
                                                c2imA0Y.A36(z3);
                                                if (truncateAt != null) {
                                                    c2imA0Y.A2x(truncateAt);
                                                }
                                                c2imA0Y.A1m(null);
                                                if (numValueOf != null) {
                                                    c2imA0Y.A01.A0A = numValueOf.intValue();
                                                }
                                                c2imA0Y.A2y(null);
                                                AbstractC49322Fi.A00(c2imA0Y, c29xA005);
                                                c2imA0Y.A2N();
                                            }
                                        }
                                        enumC49722Gy = if1.A07;
                                        if (enumC49722Gy == null) {
                                        }
                                    }
                                }
                            }
                        } else {
                            z = true;
                        }
                    }
                    fFuArr = null;
                    C29Y c29y2 = C29X.A02;
                    if (fFuArr != null) {
                    }
                } else {
                    c4a5A01 = C41868Jqo.A01();
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A01;
                    fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224092422252L);
                    fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224092487789L);
                    fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224092749937L);
                    j = 73184224092553326L;
                }
                if9 = new IF9(fA06, fA062, fA063, AbstractC36435HSq.A06((MobileConfigUnsafeContext) c4a5A01, j));
                boolean zA0Q2 = C24750yX.A0Q(0, c41922JrnA03, enumC40022IymA03);
                float fA032 = c41922JrnA03.A03(AbstractC41982JtD.A02(enumC40022IymA03));
                contextA00.getResources().getConfiguration();
                int iA024 = c41681s6.A0E.A02(fA032);
                charSequence = fDSText.A06;
                CharSequence charSequenceBjF2 = charSequence;
                if (charSequence instanceof Spanned) {
                    j2 = 9221401712017801216L;
                    numValueOf = null;
                    z = false;
                    fFuArr = null;
                    C29Y c29y22 = C29X.A02;
                    if (fFuArr != null) {
                    }
                }
            }
            EnumC39850Ivv enumC39850Ivv2 = fDSText.A02;
            C24750yX.A0G(enumC39850Ivv2, 0);
            EnumC40022Iym enumC40022IymA032 = AbstractC41982JtD.A03(enumC39850Ivv2);
            C41681s6 c41681s62 = c479229a.A06;
            I14 i14A08 = AbstractC42040JuP.A08(c41681s62, 0);
            CharSequence charSequence2 = fDSText.A06;
            if (charSequence2 == null) {
                ((AbstractC42040JuP) i14A08).A00 = true;
            }
            i14A08.A06 = charSequence2;
            i14A08.A04 = enumC40022IymA032;
            switch (fDSText.A04.ordinal()) {
                case 0:
                    enumC39830Ivb = EnumC39830Ivb.A07;
                    break;
                case 1:
                    enumC39830Ivb = EnumC39830Ivb.A02;
                    break;
                case 2:
                    enumC39830Ivb = EnumC39830Ivb.A03;
                    break;
                case 3:
                    enumC39830Ivb = EnumC39830Ivb.A04;
                    break;
                case 4:
                    enumC39830Ivb = EnumC39830Ivb.A06;
                    break;
                case 5:
                    enumC39830Ivb = EnumC39830Ivb.A05;
                    break;
                default:
                    throw C18N.A16();
            }
            i14A08.A03 = enumC39830Ivb;
            C41731sB c41731sB = c41681s62.A0E;
            C24750yX.A0C(c41731sB);
            AbstractC42040JuP.A0O(i14A08, AbstractC40397JCo.A00(fDSText.A00, fDSText.A05, c41731sB));
            HTO hto2 = fDSText.A01;
            i14A08.A0c(hto2 != null ? hto2.A01 : null);
            if (hto2 != null && (map = hto2.A00.A04) != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    i14A08.A0h((AnonymousClass277) entryA13.getKey(), AbstractC165617oR.A02(c479229a, ((C2H6) entryA13.getValue()).A00));
                }
            }
            C40608JKz c40608JKz2 = fDSText.A03;
            if (c40608JKz2 != null && (bool = c40608JKz2.A00) != null) {
                i14A08.A08 = bool.booleanValue();
                i14A08.A0T(CallerContext.A08);
            }
            c03g.element = i14A08.A0T(CallerContext.A08);
            c41797Jnk.A02(i4);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(runnableC43085KXh.A00);
            throw th;
        }
    }
}
