package p000X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.List;

/* renamed from: X.Ja0 */
/* loaded from: classes8.dex */
public final class C40971Ja0 {
    public final int A00;
    public final MetaAILoggingParams A01;
    public final C40946JZb A02;
    public final C209539xm A03;
    public final C41751Jmw A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;

    public C40971Ja0(MetaAILoggingParams metaAILoggingParams, C40946JZb c40946JZb, C209539xm c209539xm, C41751Jmw c41751Jmw, Integer num, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        AbstractC93744aC.A1L(str, 1, str4);
        this.A0A = str;
        this.A06 = str2;
        this.A00 = i;
        this.A05 = num;
        this.A0B = str3;
        this.A02 = c40946JZb;
        this.A0J = z;
        this.A04 = c41751Jmw;
        this.A0H = z2;
        this.A07 = str4;
        this.A01 = metaAILoggingParams;
        this.A0D = z3;
        this.A0E = z4;
        this.A0G = z5;
        this.A0F = z6;
        this.A0L = z7;
        this.A03 = c209539xm;
        this.A0C = list;
        this.A08 = str5;
        this.A0I = z8;
        this.A0K = z9;
        this.A09 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40971Ja0) {
                C40971Ja0 c40971Ja0 = (C40971Ja0) obj;
                if (!C24750yX.areEqual(this.A0A, c40971Ja0.A0A) || !C24750yX.areEqual(this.A06, c40971Ja0.A06) || this.A00 != c40971Ja0.A00 || this.A05 != c40971Ja0.A05 || !C24750yX.areEqual(this.A0B, c40971Ja0.A0B) || !C24750yX.areEqual(this.A02, c40971Ja0.A02) || this.A0J != c40971Ja0.A0J || !C24750yX.areEqual(this.A04, c40971Ja0.A04) || this.A0H != c40971Ja0.A0H || !C24750yX.areEqual(this.A07, c40971Ja0.A07) || !C24750yX.areEqual(this.A01, c40971Ja0.A01) || this.A0D != c40971Ja0.A0D || this.A0E != c40971Ja0.A0E || this.A0G != c40971Ja0.A0G || this.A0F != c40971Ja0.A0F || this.A0L != c40971Ja0.A0L || !C24750yX.areEqual(this.A03, c40971Ja0.A03) || !C24750yX.areEqual(this.A0C, c40971Ja0.A0C) || !C24750yX.areEqual(this.A08, c40971Ja0.A08) || this.A0I != c40971Ja0.A0I || this.A0K != c40971Ja0.A0K || !C24750yX.areEqual(this.A09, c40971Ja0.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((AbstractC93734aB.A03(this.A0A) + C18P.A05(this.A06)) * 31) + this.A00) * 31;
        Integer num = this.A05;
        return AbstractC56782gY.A01(AbstractC56782gY.A01(((AnonymousClass002.A03(this.A0C, AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A07, AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, (AbstractC36440HSv.A0A(num, AbstractC41152Jd1.A01(num), iA03) + C18P.A05(this.A0B)) * 31), this.A0J)), this.A0H))), this.A0D), this.A0E), this.A0G), this.A0F), this.A0L))) * 31) + C18P.A05(this.A08)) * 31, this.A0I), this.A0K) + AbstractC93734aB.A04(this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAIParams(surfaceSessionId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", appSessionId=");
        sbA0k.append(this.A06);
        sbA0k.append(", numberOfOutputs=");
        sbA0k.append(this.A00);
        sbA0k.append(", surface=");
        sbA0k.append(AbstractC41152Jd1.A01(this.A05));
        sbA0k.append(", surfaceStringOverride=");
        sbA0k.append(this.A0B);
        sbA0k.append(", writeWithAIContext=");
        sbA0k.append(this.A02);
        sbA0k.append(", streamingEnabled=");
        sbA0k.append(this.A0J);
        sbA0k.append(", uiConfig=");
        sbA0k.append(this.A04);
        sbA0k.append(", plaintextResultEnabled=");
        sbA0k.append(this.A0H);
        sbA0k.append(", bottomSheetSessionId=");
        sbA0k.append(this.A07);
        sbA0k.append(", loggingParams=");
        sbA0k.append(this.A01);
        sbA0k.append(", initialContentEditingEnabled=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isAutoFocusTextInputEnabled=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isUsingMMLLM=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isE2EENux=");
        sbA0k.append(this.A0F);
        sbA0k.append(", useDeidentifiedStreaming=");
        sbA0k.append(this.A0L);
        sbA0k.append(", preqParams=");
        sbA0k.append(this.A03);
        sbA0k.append(", prefetchedTonePills=");
        sbA0k.append(this.A0C);
        AbstractC36440HSv.A1R(sbA0k, ", prefetchedSuggestion=");
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A08);
        sbA0k.append(", shouldUseOverrideRequestURL=");
        sbA0k.append(this.A0I);
        sbA0k.append(", successfulVideoUpload=");
        sbA0k.append(this.A0K);
        sbA0k.append(", mediaId=");
        return AbstractC22360AkL.A0t(this.A09, sbA0k);
    }
}
