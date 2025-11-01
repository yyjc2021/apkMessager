package p000X;

import android.content.Context;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.5d4 */
/* loaded from: classes4.dex */
public final class C116065d4 {
    public C6P2 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final InterfaceC56114RwE A05;
    public final C116015cw A06;
    public final C116095d7 A07;
    public final C116085d6 A08;
    public final C115995cu A09;
    public final C116125dA A0A;
    public final C116115d9 A0B;
    public final C116135dB A0C;
    public final C116135dB A0D;
    public final C116105d8 A0E;
    public final AbrContextAwareConfiguration A0F;
    public final InterfaceC1518278m A0G;
    public final C115825ca A0H;
    public final InterfaceC56114RwE A0I;
    public final C116065d4 A0J;
    public volatile C132756Mc A0K;
    public volatile C132756Mc A0L;
    public volatile String A0M;
    public volatile String A0N;
    public volatile C132756Mc[] A0O;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0022  */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.5d9] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.5dA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C116065d4(Context context, InterfaceC56114RwE interfaceC56114RwE, InterfaceC56114RwE interfaceC56114RwE2, C116015cw c116015cw, C115995cu c115995cu, C116065d4 c116065d4, final AbrContextAwareConfiguration abrContextAwareConfiguration, InterfaceC1518278m interfaceC1518278m, C115825ca c115825ca, boolean z) {
        boolean z2;
        final InterfaceC1518278m c116075d5 = interfaceC1518278m;
        if (interfaceC56114RwE == null) {
            AbstractC116205dI.A01(interfaceC56114RwE);
            throw C0RU.createAndThrow();
        }
        this.A05 = interfaceC56114RwE;
        this.A06 = c116015cw;
        this.A0H = c115825ca;
        c116075d5 = interfaceC1518278m == null ? new C116075d5() : c116075d5;
        this.A0G = c116075d5;
        this.A09 = c115995cu;
        if (c115825ca != null) {
            z2 = c115825ca.A02;
        }
        this.A02 = z2;
        this.A0J = c116065d4;
        this.A04 = z;
        this.A0I = interfaceC56114RwE2;
        C116085d6 c116085d6 = new C116085d6(context, c116015cw, abrContextAwareConfiguration, c115825ca);
        this.A08 = c116085d6;
        this.A07 = new C116095d7(c116085d6);
        this.A0F = abrContextAwareConfiguration;
        this.A0E = new C116105d8(interfaceC56114RwE, interfaceC56114RwE2, abrContextAwareConfiguration, c116075d5, c116015cw.A04);
        this.A0B = new InterfaceC164177li(abrContextAwareConfiguration, c116075d5) { // from class: X.5d9
            public final AbrContextAwareConfiguration A00;
            public final InterfaceC1518278m A01;

            {
                this.A01 = c116075d5;
                this.A00 = abrContextAwareConfiguration;
            }

            @Override // p000X.InterfaceC164177li
            public C7Pm ASE(C132756Mc c132756Mc, C157217Yx c157217Yx, C57219Sj4 c57219Sj4, C132756Mc[] c132756McArr, int i, int i2) {
                if (c132756Mc != null && !this.A00.isThumbnail) {
                    this.A01.A5E(EnumC52239Phj.A0C);
                    C7Pm c7Pm = new C7Pm();
                    c7Pm.A01 = c132756Mc;
                    return c7Pm;
                }
                this.A01.A5E(EnumC52239Phj.A0B);
                C132756Mc c132756Mc2 = c132756McArr[c132756McArr.length - 1];
                C7Pm c7Pm2 = new C7Pm();
                c7Pm2.A01 = c132756Mc2;
                return c7Pm2;
            }

            @Override // p000X.InterfaceC164177li
            public boolean BYB() {
                return false;
            }

            @Override // p000X.InterfaceC164177li
            public boolean D8r() {
                return false;
            }
        };
        this.A0A = new InterfaceC164177li(abrContextAwareConfiguration, c116075d5) { // from class: X.5dA
            public final AbrContextAwareConfiguration A00;
            public final InterfaceC1518278m A01;

            {
                this.A01 = c116075d5;
                this.A00 = abrContextAwareConfiguration;
            }

            @Override // p000X.InterfaceC164177li
            public C7Pm ASE(C132756Mc c132756Mc, C157217Yx c157217Yx, C57219Sj4 c57219Sj4, C132756Mc[] c132756McArr, int i, int i2) {
                this.A01.A5E(EnumC52239Phj.A0D);
                C132756Mc c132756Mc2 = c132756McArr[c132756McArr.length - 1];
                C7Pm c7Pm = new C7Pm();
                c7Pm.A01 = c132756Mc2;
                return c7Pm;
            }

            @Override // p000X.InterfaceC164177li
            public boolean BYB() {
                return false;
            }

            @Override // p000X.InterfaceC164177li
            public boolean D8r() {
                return false;
            }
        };
        this.A0C = new C116135dB(interfaceC56114RwE, abrContextAwareConfiguration, c116075d5);
        this.A0D = new C116135dB(interfaceC56114RwE, abrContextAwareConfiguration, new C116075d5());
        String str = c116015cw.A08;
        if (str != null) {
            this.A0N = str;
        }
    }

    public static int A00(C116065d4 c116065d4, boolean z) {
        if (z) {
            C116065d4 c116065d42 = c116065d4.A0J;
            C132756Mc c132756Mc = c116065d42 != null ? c116065d42.A0L : c116065d4.A0L;
            if (c132756Mc != null) {
                return c132756Mc.A05;
            }
            AbstractC103564sq.A02("StitchAbrEvaluator", "Didn't find a video bitrate for this audio selection", c116065d4.A06.A03);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C116065d4 c116065d4, C132756Mc[] c132756McArr, boolean z) {
        long aocDefaultLimitUnintentionalKbps;
        long aocDefaultLimitIntentionalKbps;
        boolean zBooleanValue;
        int i;
        int i2;
        boolean zBooleanValue2;
        AbrContextAwareConfiguration abrContextAwareConfiguration = c116065d4.A0F;
        if (abrContextAwareConfiguration.updateFormatsWithIntentionChange()) {
            C116015cw c116015cw = c116065d4.A06;
            Boolean bool = c116015cw.A01;
            if (bool != null) {
                zBooleanValue2 = bool.booleanValue();
            } else {
                String str = c116015cw.A07;
                if (str != null) {
                    zBooleanValue2 = true;
                    if ("inline".equals(str)) {
                        zBooleanValue2 = false;
                    }
                }
            }
            boolean zA03 = C6PJ.A03(c116015cw.A03, abrContextAwareConfiguration.getAbrDurationForIntentional(), zBooleanValue2);
            c116065d4.A01 = AbstractC93754aD.A1U(c116065d4.A03 ? 1 : 0, zA03 ? 1 : 0);
            c116065d4.A03 = zA03;
        }
        if (c116065d4.A0O == null || ((c116065d4.A0O.length != c132756McArr.length && c116065d4.A04) || c116065d4.A02 != z || c116065d4.A01)) {
            c116065d4.A02 = z;
            c116065d4.A0O = c132756McArr;
            C116085d6 c116085d6 = c116065d4.A08;
            int length = c132756McArr.length;
            boolean z2 = true;
            int i3 = length - 1;
            while (true) {
                if (i3 < 0) {
                    z2 = false;
                    break;
                }
                C132756Mc c132756Mc = c132756McArr[i3];
                if ("video/mp4".equals(c132756Mc.A0X) && (i = c132756Mc.A0Q) > 0 && (i2 = c132756Mc.A0D) > 0 && i / i2 < 1.0f) {
                    break;
                } else {
                    i3--;
                }
            }
            c116085d6.A0M = z2;
            AbrContextAwareConfiguration abrContextAwareConfiguration2 = c116085d6.A07;
            if (abrContextAwareConfiguration2 != null) {
                aocDefaultLimitIntentionalKbps = abrContextAwareConfiguration2.getAocDefaultLimitIntentionalKbps();
                aocDefaultLimitUnintentionalKbps = abrContextAwareConfiguration2.getAocDefaultLimitUnintentionalKbps();
            } else {
                aocDefaultLimitUnintentionalKbps = 0;
                aocDefaultLimitIntentionalKbps = 0;
            }
            if (c116085d6.A0F) {
                C116015cw c116015cw2 = c116085d6.A06;
                c116085d6.A0J = C6PJ.A00(c116015cw2.A01, c116015cw2.A07, c116015cw2.A03, c132756McArr, aocDefaultLimitUnintentionalKbps, aocDefaultLimitIntentionalKbps, abrContextAwareConfiguration2.getAbrDurationForIntentional(), z, abrContextAwareConfiguration2.useMaxBitrateForAOCIfLower());
                C132756Mc c132756McA02 = C116085d6.A02(c132756McArr, c116085d6.A0J);
                if (c132756McA02 != null) {
                    c116085d6.A0L = c132756McA02.A0Y;
                }
            }
            if (c116085d6.A0E) {
                int iMax = 0;
                for (int i4 = length - 1; i4 >= 0; i4--) {
                    if (!C6PB.A00(c132756McArr[i4]).A0B) {
                        iMax = Math.max(iMax, c132756McArr[i4].A05);
                    }
                }
                c116085d6.A0I = iMax;
                C132756Mc c132756McA022 = C116085d6.A02(c132756McArr, c116085d6.A0I);
                if (c132756McA022 != null) {
                    c116085d6.A0K = c132756McA022.A0Y;
                }
            }
            C116015cw c116015cw3 = c116085d6.A06;
            Boolean bool2 = c116015cw3.A01;
            C115825ca c115825ca = c116085d6.A08;
            if (c115825ca != null) {
                c115825ca.A02();
            }
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                String str2 = c116015cw3.A07;
                if (str2 != null) {
                    zBooleanValue = true;
                    if ("inline".equals(str2)) {
                        zBooleanValue = false;
                    }
                }
            }
            C6PJ.A03(c116015cw3.A03, abrContextAwareConfiguration2.getAbrDurationForIntentional(), zBooleanValue);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0075, code lost:
    
        if (com.facebook.video.heroplayer.common.MosScoreCalculation.A00(r29, r15, r28.A0F.abrSetting.usePlaybackCsvqm) > r0.minWatchableMos) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QKT A02(C132756Mc c132756Mc, C57219Sj4 c57219Sj4, String str, String str2, ArrayList arrayList, C132756Mc[] c132756McArr) {
        boolean z = false;
        boolean zA02 = C6PJ.A02(c132756McArr[0]);
        C116085d6 c116085d6 = this.A08;
        int iA05 = c116085d6.A05(str, str2, arrayList, c132756McArr, this.A0H.A02);
        C116015cw c116015cw = this.A06;
        if (c116015cw.A0E) {
            C116075d5 c116075d5 = new C116075d5();
            Arrays.sort(c132756McArr, new C160017em());
            EnumC52239Phj enumC52239Phj = EnumC52239Phj.A0B;
            c116075d5.A5E(enumC52239Phj);
            C132756Mc c132756Mc2 = c132756McArr[c132756McArr.length - 1];
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(enumC52239Phj);
            return new QKT(c132756Mc2, arrayListA0t, 50, 0L, 0L);
        }
        Arrays.sort(c132756McArr, new C160017em());
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int iA06 = c116085d6.A06(c132756McArr);
        if (c132756Mc != null) {
            if (!zA02) {
            }
            arrayListA0t2.add(EnumC52239Phj.A0U);
            if (zA02) {
                this.A0K = c132756Mc;
            } else {
                this.A0L = c132756Mc;
            }
            return new QKT(c132756Mc, arrayListA0t2, 0, 0L, 0L);
        }
        z = true;
        C116075d5 c116075d52 = new C116075d5();
        AbrContextAwareConfiguration abrContextAwareConfiguration = this.A0F;
        InterfaceC164177li c116105d8 = abrContextAwareConfiguration.enableQoERationalGamblerAbr(zA02) ? this.A0D : new C116105d8(this.A05, null, abrContextAwareConfiguration, c116075d52, c116015cw.A04);
        EnumC115515by enumC115515by = EnumC115515by.A06;
        int iA00 = A00(this, zA02);
        C157217Yx c157217Yx = new C157217Yx();
        c157217Yx.A01 = 0L;
        c157217Yx.A02 = 0L;
        c157217Yx.A03 = 0L;
        c157217Yx.A04 = enumC115515by;
        c157217Yx.A00 = iA00;
        C7Pm c7PmASE = c116105d8.ASE(null, c157217Yx, c57219Sj4, c132756McArr, iA05, iA06);
        if (c132756Mc == null || !z) {
            C132756Mc c132756Mc3 = c7PmASE.A01;
            if (zA02) {
                this.A0K = c132756Mc3;
            } else {
                this.A0L = c132756Mc3;
            }
        } else if (zA02) {
            this.A0K = c132756Mc;
        } else {
            this.A0L = c132756Mc;
        }
        if (abrContextAwareConfiguration.enableQoERationalGamblerAbr(zA02)) {
            InterfaceC1518278m interfaceC1518278m = this.A0D.A0A;
            if (interfaceC1518278m instanceof C116075d5) {
                c116075d52 = (C116075d5) interfaceC1518278m;
            }
        }
        C132756Mc c132756Mc4 = zA02 ? this.A0K : this.A0L;
        long j = c7PmASE.A00;
        List list = c116075d52.A01;
        List list2 = c116075d52.A00;
        AbstractC93754aD.A1M(list, list2);
        QKT qkt = new QKT(c132756Mc4, list, 50, j, j);
        qkt.A05 = list2;
        return qkt;
    }

    public ArrayList A03() {
        if (this.A0O == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C132756Mc c132756Mc : this.A0O) {
            if (C6PB.A00(c132756Mc).A07 != null) {
                arrayListA0t.add(C6PB.A00(c132756Mc).A07);
            }
        }
        arrayListA0t.size();
        return arrayListA0t;
    }

    public void A04(String str) {
        String str2 = null;
        if (str != null) {
            if (this.A0O == null) {
                return;
            }
            C132756Mc[] c132756McArr = this.A0O;
            int length = c132756McArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                C132756Mc c132756Mc = c132756McArr[i];
                if (str.equals(C6PB.A00(c132756Mc).A07)) {
                    str2 = c132756Mc.A0Y;
                    break;
                }
                i++;
            }
        }
        this.A0M = str2;
    }
}
