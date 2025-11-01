package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import java.util.List;

/* renamed from: X.Ju0 */
/* loaded from: classes8.dex */
public final class C42023Ju0 {
    public final long A00;
    public final Drawable A01;
    public final C1H4 A02;
    public final C29X A03;
    public final EnumC39955Ixc A04;
    public final C41778JnO A05;
    public final J1C A06;
    public final EnumC40033Iyx A07;
    public final EnumC40029Iyt A08;
    public final EnumC40028Iys A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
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
    public final boolean A0M;
    public final Float A0N;

    public C42023Ju0(Drawable drawable, C1H4 c1h4, C29X c29x, EnumC39955Ixc enumC39955Ixc, C41778JnO c41778JnO, J1C j1c, EnumC40033Iyx enumC40033Iyx, EnumC40029Iyt enumC40029Iyt, EnumC40028Iys enumC40028Iys, CharSequence charSequence, CharSequence charSequence2, Float f, List list, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        C18P.A1I(charSequence, enumC40028Iys);
        AbstractC22357AkI.A1Q(list, 8, enumC39955Ixc);
        C24750yX.A0G(j1c, 18);
        this.A0B = charSequence;
        this.A09 = enumC40028Iys;
        this.A00 = j;
        this.A0K = z;
        this.A0G = z2;
        this.A0H = z3;
        this.A05 = c41778JnO;
        this.A0C = list;
        this.A0E = z4;
        this.A03 = c29x;
        this.A07 = enumC40033Iyx;
        this.A01 = drawable;
        this.A04 = enumC39955Ixc;
        this.A0A = charSequence2;
        this.A0F = z5;
        this.A0J = z6;
        this.A02 = c1h4;
        this.A06 = j1c;
        this.A0M = z7;
        this.A0D = z8;
        this.A0I = z9;
        this.A0N = f;
        this.A0L = z10;
        this.A08 = enumC40029Iyt;
    }

    public static /* synthetic */ C42023Ju0 A00(C29X c29x, EnumC39955Ixc enumC39955Ixc, C42023Ju0 c42023Ju0, C41778JnO c41778JnO, EnumC40033Iyx enumC40033Iyx, CharSequence charSequence, List list, int i, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        EnumC40033Iyx enumC40033Iyx2 = enumC40033Iyx;
        boolean z5 = z4;
        C29X c29x2 = c29x;
        EnumC39955Ixc enumC39955Ixc2 = enumC39955Ixc;
        boolean z6 = z3;
        List list2 = list;
        C41778JnO c41778JnO2 = c41778JnO;
        boolean z7 = z2;
        boolean z8 = z;
        long j2 = j;
        CharSequence charSequence2 = charSequence;
        if ((i & 1) != 0) {
            charSequence2 = c42023Ju0.A0B;
        }
        EnumC40028Iys enumC40028Iys = c42023Ju0.A09;
        if ((i & 4) != 0) {
            j2 = c42023Ju0.A00;
        }
        if ((i & 8) != 0) {
            z8 = c42023Ju0.A0K;
        }
        if ((i & 16) != 0) {
            z7 = c42023Ju0.A0G;
        }
        boolean z9 = c42023Ju0.A0H;
        if ((i & 64) != 0) {
            c41778JnO2 = c42023Ju0.A05;
        }
        if ((i & 128) != 0) {
            list2 = c42023Ju0.A0C;
        }
        if ((i & 256) != 0) {
            z6 = c42023Ju0.A0E;
        }
        if ((i & 512) != 0) {
            c29x2 = c42023Ju0.A03;
        }
        if ((i & 1024) != 0) {
            enumC40033Iyx2 = c42023Ju0.A07;
        }
        Drawable drawable = c42023Ju0.A01;
        if ((i & 4096) != 0) {
            enumC39955Ixc2 = c42023Ju0.A04;
        }
        CharSequence charSequence3 = c42023Ju0.A0A;
        boolean z10 = c42023Ju0.A0F;
        boolean z11 = c42023Ju0.A0J;
        C1H4 c1h4 = (i & 65536) != 0 ? c42023Ju0.A02 : null;
        J1C j1c = c42023Ju0.A06;
        boolean z12 = c42023Ju0.A0M;
        if ((i & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            z5 = c42023Ju0.A0D;
        }
        boolean z13 = c42023Ju0.A0I;
        Float f = c42023Ju0.A0N;
        boolean z14 = c42023Ju0.A0L;
        EnumC40029Iyt enumC40029Iyt = c42023Ju0.A08;
        C18O.A1P(charSequence2, 0, list2);
        C24750yX.A0G(enumC39955Ixc2, 12);
        return new C42023Ju0(drawable, c1h4, c29x2, enumC39955Ixc2, c41778JnO2, j1c, enumC40033Iyx2, enumC40029Iyt, enumC40028Iys, charSequence2, charSequence3, f, list2, j2, z8, z7, z9, z6, z10, z11, z12, z5, z13, z14);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42023Ju0) {
                C42023Ju0 c42023Ju0 = (C42023Ju0) obj;
                if (!C24750yX.areEqual(this.A0B, c42023Ju0.A0B) || this.A09 != c42023Ju0.A09 || this.A00 != c42023Ju0.A00 || this.A0K != c42023Ju0.A0K || this.A0G != c42023Ju0.A0G || this.A0H != c42023Ju0.A0H || !C24750yX.areEqual(this.A05, c42023Ju0.A05) || !C24750yX.areEqual(this.A0C, c42023Ju0.A0C) || this.A0E != c42023Ju0.A0E || !C24750yX.areEqual(this.A03, c42023Ju0.A03) || this.A07 != c42023Ju0.A07 || !C24750yX.areEqual(this.A01, c42023Ju0.A01) || this.A04 != c42023Ju0.A04 || !C24750yX.areEqual(this.A0A, c42023Ju0.A0A) || this.A0F != c42023Ju0.A0F || this.A0J != c42023Ju0.A0J || !C24750yX.areEqual(this.A02, c42023Ju0.A02) || !C24750yX.areEqual(this.A06, c42023Ju0.A06) || this.A0M != c42023Ju0.A0M || this.A0D != c42023Ju0.A0D || this.A0I != c42023Ju0.A0I || !C24750yX.areEqual(this.A0N, c42023Ju0.A0N) || this.A0L != c42023Ju0.A0L || this.A08 != c42023Ju0.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A06, (AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A04, (((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A0C, (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC22364AkP.A00(this.A00, AnonymousClass002.A03(this.A09, C18N.A06(this.A0B))), this.A0K), this.A0G), this.A0H) + AnonymousClass001.A00(this.A05)) * 31), this.A0E) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A0A)) * 31, this.A0F), this.A0J) + AnonymousClass001.A00(this.A02)) * 31), this.A0M), this.A0D), this.A0I) + AnonymousClass001.A00(this.A0N)) * 31, this.A0L) + AbstractC93734aB.A02(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiBottomSheetConfig(titleString=");
        sbA0k.append((Object) this.A0B);
        sbA0k.append(", titleTextType=");
        sbA0k.append(this.A09);
        sbA0k.append(", titleCapSize=");
        AbstractC36439HSu.A0t(this.A00, sbA0k);
        sbA0k.append(", useBoundingBoxMeasurementMode=");
        sbA0k.append(this.A0K);
        sbA0k.append(", shouldShowMetaAiDonut=");
        sbA0k.append(this.A0G);
        sbA0k.append(", shouldShowMetaAiDonutAboveSubtitle=");
        sbA0k.append(this.A0H);
        sbA0k.append(", navigationButtonConfig=");
        sbA0k.append(this.A05);
        sbA0k.append(", actionButtonConfigs=");
        sbA0k.append(this.A0C);
        sbA0k.append(", overrideDefaultNavigation=");
        sbA0k.append(this.A0E);
        sbA0k.append(", headerStyle=");
        sbA0k.append(this.A03);
        sbA0k.append(", customBackgroundColor=");
        sbA0k.append(this.A07);
        sbA0k.append(", customBackgroundDrawable=");
        sbA0k.append(this.A01);
        sbA0k.append(", darkModeConfig=");
        sbA0k.append(this.A04);
        sbA0k.append(", subTitleString=");
        sbA0k.append((Object) this.A0A);
        sbA0k.append(", shouldShowHeader=");
        sbA0k.append(this.A0F);
        sbA0k.append(", shouldShowVerifiedBadge=");
        sbA0k.append(this.A0J);
        sbA0k.append(", headerRightAddOnActionsComponent=");
        sbA0k.append(this.A02);
        sbA0k.append(", headerAlignment=");
        sbA0k.append(this.A06);
        sbA0k.append(", useRingBrandedIcon=");
        sbA0k.append(this.A0M);
        sbA0k.append(", applyTopMargin=");
        sbA0k.append(this.A0D);
        sbA0k.append(", shouldShowMetaAiHeaderText=");
        sbA0k.append(this.A0I);
        sbA0k.append(", expandedAutoSheetModeInitialHeightPct=");
        sbA0k.append(this.A0N);
        sbA0k.append(", useCustomHeaderHeight=");
        sbA0k.append(this.A0L);
        sbA0k.append(", headerHeight=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C42023Ju0(C1H4 c1h4, C29X c29x, EnumC39955Ixc enumC39955Ixc, C41778JnO c41778JnO, J1C j1c, EnumC40033Iyx enumC40033Iyx, EnumC40029Iyt enumC40029Iyt, EnumC40028Iys enumC40028Iys, CharSequence charSequence, CharSequence charSequence2, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        EnumC40029Iyt enumC40029Iyt2 = enumC40029Iyt;
        boolean z6 = z5;
        EnumC40033Iyx enumC40033Iyx2 = enumC40033Iyx;
        boolean z7 = z;
        C41778JnO c41778JnO2 = c41778JnO;
        boolean z8 = z2;
        C1H4 c1h42 = c1h4;
        List list2 = list;
        C29X c29x2 = c29x;
        boolean z9 = z3;
        EnumC39955Ixc enumC39955Ixc2 = enumC39955Ixc;
        CharSequence charSequence3 = charSequence2;
        boolean z10 = z4;
        J1C j1c2 = j1c;
        EnumC40028Iys enumC40028Iys2 = (i & 2) != 0 ? EnumC40028Iys.A0F : enumC40028Iys;
        long jA0H = AbstractC165627oS.A0H();
        z7 = (i & 16) != 0 ? true : z7;
        c41778JnO2 = (i & 64) != 0 ? new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375) : c41778JnO2;
        list2 = (i & 128) != 0 ? C17700kr.A00 : list2;
        z8 = (i & 256) != 0 ? false : z8;
        c29x2 = (i & 512) != 0 ? null : c29x2;
        enumC40033Iyx2 = (i & 1024) != 0 ? null : enumC40033Iyx2;
        enumC39955Ixc2 = (i & 4096) != 0 ? EnumC39955Ixc.A02 : enumC39955Ixc2;
        charSequence3 = (i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? null : charSequence3;
        z9 = (i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? true : z9;
        z10 = (32768 & i) != 0 ? false : z10;
        this(null, (65536 & i) != 0 ? null : c1h42, c29x2, enumC39955Ixc2, c41778JnO2, (131072 & i) != 0 ? C39672It0.A00 : j1c2, enumC40033Iyx2, (i & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0 ? null : enumC40029Iyt2, enumC40028Iys2, charSequence, charSequence3, null, list2, jA0H, false, z7, false, z8, z9, z10, false, false, (1048576 & i) != 0 ? true : z6, false);
    }
}
