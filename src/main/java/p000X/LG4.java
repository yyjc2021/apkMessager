package p000X;

import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LG4 implements InterfaceC50500OVr {
    public static final MJA A0Y;
    public static final LEA A0Z;
    public static final MJ6 A0a;
    public static final LFq A0b;
    public static final EnumC44982LFw A0c;
    public static final String A0d;
    public EnumC36980HgU A00;
    public EnumC36980HgU A01;
    public LFq A02;
    public CdsOpenScreenDismissCallback A03;
    public Function1 A04;
    public boolean A05;
    public final int A06;
    public final ColorData A07;
    public final ColorData A08;
    public final ColorData A09;
    public final CdsBottomSheetDimmingBehaviour A0A;
    public final CdsBottomSheetTopSpan A0B;
    public final MJA A0C;
    public final CdsOpenScreenConfig$BottomSheetMargins A0D;
    public final LEA A0E;
    public final MJ6 A0F;
    public final EnumC44982LFw A0G;
    public final EnumC39955Ixc A0H;
    public final Float A0I;
    public final Integer A0J;
    public final Integer A0K;
    public final String A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;

    static {
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(LG4.class);
        AbstractC44810L6p.A1J(strA01);
        A0d = strA01;
        A0b = LFq.A03;
        A0c = EnumC44982LFw.A08;
        A0Y = MJA.A07;
        A0Z = LEA.A03;
        A0a = MJ6.A03;
    }

    public LG4(EnumC36980HgU enumC36980HgU, EnumC36980HgU enumC36980HgU2, ColorData colorData, ColorData colorData2, ColorData colorData3, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, MJA mja, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, LEA lea, MJ6 mj6, LFq lFq, EnumC44982LFw enumC44982LFw, CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback, EnumC39955Ixc enumC39955Ixc, Float f, Integer num, Integer num2, String str, Function1 function1, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.A06 = i;
        this.A0H = enumC39955Ixc;
        this.A02 = lFq;
        this.A0G = enumC44982LFw;
        this.A0C = mja;
        this.A0F = mj6;
        this.A0K = num;
        this.A00 = enumC36980HgU;
        this.A01 = enumC36980HgU2;
        this.A0S = z;
        this.A0P = z2;
        this.A08 = colorData;
        this.A07 = colorData2;
        this.A0D = cdsOpenScreenConfig$BottomSheetMargins;
        this.A0E = lea;
        this.A0I = f;
        this.A03 = cdsOpenScreenDismissCallback;
        this.A0R = z3;
        this.A0Q = z4;
        this.A0L = str;
        this.A0B = cdsBottomSheetTopSpan;
        this.A0T = z5;
        this.A0V = z6;
        this.A0N = z7;
        this.A0U = z8;
        this.A0A = cdsBottomSheetDimmingBehaviour;
        this.A0J = num2;
        this.A09 = colorData3;
        this.A0W = z9;
        this.A0M = z10;
        this.A0O = z11;
        this.A0X = z12;
        this.A05 = z13;
        this.A04 = function1;
    }

    public final NH1 A00() {
        MI1 mi1;
        OYW oywA00 = AbstractC47446MiG.A00(this.A0G, this.A0X);
        if (this.A0M) {
            mi1 = MI1.A04;
        } else {
            boolean z = this.A0V;
            C24750yX.A0G(oywA00, 0);
            mi1 = oywA00.Aq3() ? MI1.A05 : !z ? MI1.A02 : MI1.A03;
        }
        Integer numA00 = this.A0J;
        if (numA00 == null) {
            Integer num = this.A0K;
            numA00 = AbstractC47455MiP.A00(num != null ? num.intValue() : 32);
        }
        EnumC39955Ixc enumC39955Ixc = this.A0H;
        LFq lFq = this.A02;
        MJA mja = this.A0C;
        MJ6 mj6 = this.A0F;
        EnumC36980HgU enumC36980HgU = this.A00;
        EnumC36980HgU enumC36980HgU2 = this.A01;
        boolean z2 = this.A0S;
        boolean z3 = this.A0P;
        ColorData colorData = this.A08;
        ColorData colorData2 = this.A07;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = this.A0D;
        LEA lea = this.A0E;
        Float f = this.A0I;
        CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = this.A03;
        boolean z4 = this.A0R;
        boolean z5 = this.A0Q;
        String str = this.A0L;
        return new NH1(enumC36980HgU, enumC36980HgU2, colorData, colorData2, this.A09, null, mi1, this.A0A, this.A0B, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, cdsOpenScreenDismissCallback, oywA00, enumC39955Ixc, f, null, numA00, str, this.A04, z2, z3, z4, z5, this.A0T, this.A0V, this.A0N, this.A0U, this.A0O, false);
    }

    @Override // p000X.InterfaceC50500OVr
    public Integer B6n() {
        return Integer.valueOf(this.A06);
    }

    @Override // p000X.InterfaceC50500OVr
    public int BC9() {
        return this.A06;
    }
}
