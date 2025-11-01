package p000X;

import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JnR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41781JnR {
    public EnumC36980HgU A00;
    public final int A01;
    public final EnumC36980HgU A02;
    public final ColorData A03;
    public final ColorData A04;
    public final CdsBottomSheetDimmingBehaviour A05;
    public final OYW A06;
    public final EnumC39955Ixc A07;
    public final Integer A08;
    public final Function0 A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C41781JnR(EnumC36980HgU enumC36980HgU, EnumC36980HgU enumC36980HgU2, ColorData colorData, ColorData colorData2, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, OYW oyw, EnumC39955Ixc enumC39955Ixc, Integer num, Function0 function0, int i, boolean z, boolean z2, boolean z3) {
        C18O.A1M(enumC39955Ixc, 2, num);
        this.A06 = oyw;
        this.A07 = enumC39955Ixc;
        this.A01 = i;
        this.A08 = num;
        this.A05 = cdsBottomSheetDimmingBehaviour;
        this.A09 = function0;
        this.A00 = enumC36980HgU;
        this.A0A = z;
        this.A0C = z2;
        this.A04 = colorData;
        this.A03 = colorData2;
        this.A0B = z3;
        this.A02 = enumC36980HgU2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41781JnR) {
                C41781JnR c41781JnR = (C41781JnR) obj;
                if (!C24750yX.areEqual(this.A06, c41781JnR.A06) || this.A07 != c41781JnR.A07 || this.A01 != c41781JnR.A01 || this.A08 != c41781JnR.A08 || !C24750yX.areEqual(this.A05, c41781JnR.A05) || !C24750yX.areEqual(this.A09, c41781JnR.A09) || this.A00 != c41781JnR.A00 || this.A0A != c41781JnR.A0A || this.A0C != c41781JnR.A0C || !C24750yX.areEqual(this.A04, c41781JnR.A04) || !C24750yX.areEqual(this.A03, c41781JnR.A03) || this.A0B != c41781JnR.A0B || this.A02 != c41781JnR.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A07, C18N.A06(this.A06)) + this.A01) * 31;
        Integer num = this.A08;
        int iA01 = AbstractC56782gY.A01((((AnonymousClass002.A03(this.A05, AbstractC36440HSv.A0A(num, AbstractC48468N6i.A01(num), iA03)) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A00)) * 31, this.A0A);
        int iA00 = AbstractC56782gY.A00();
        return (((AbstractC56782gY.A01((((((AbstractC56782gY.A01((iA01 + iA00) * 31, this.A0C) + iA00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A0B) + AnonymousClass001.A00(this.A02)) * 31) + 1231) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BottomSheetContainerParams(layoutConfig=");
        sbA0k.append(this.A06);
        sbA0k.append(", darkModeConfig=");
        sbA0k.append(this.A07);
        sbA0k.append(", keyboardSoftInputMode=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC44809L6o.A00(174));
        sbA0k.append(AbstractC48468N6i.A01(this.A08));
        sbA0k.append(", dimmingBehaviour=");
        sbA0k.append(this.A05);
        sbA0k.append(", backButtonOverride=");
        sbA0k.append(this.A09);
        sbA0k.append(", animationType=");
        sbA0k.append(this.A00);
        sbA0k.append(", addToBackStack=");
        sbA0k.append(this.A0A);
        AbstractC165647oU.A1K(sbA0k, ", disableDragToDismiss=");
        sbA0k.append(", removeGradientBackground=");
        sbA0k.append(this.A0C);
        AbstractC165647oU.A1K(sbA0k, ", skipExitAnimation=");
        sbA0k.append(AbstractC44809L6o.A00(177));
        sbA0k.append(this.A04);
        sbA0k.append(", dragHandleColor=");
        sbA0k.append(this.A03);
        sbA0k.append(", enableEdgeToEdge=");
        sbA0k.append(this.A0B);
        sbA0k.append(", dismissAnimationType=");
        sbA0k.append(this.A02);
        AbstractC36437HSs.A1Y(sbA0k, ", setBottomSheetActive=");
        sbA0k.append(", expandedAutoSheetModeInitialHeightPct=");
        return AnonymousClass001.A0a(null, sbA0k);
    }

    public C41781JnR() {
        this(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new LES(null, false, false), EnumC39955Ixc.A02, C0RG.A0N, null, 48, true, false, false);
    }
}
