package p000X;

import android.content.res.Resources;
import androidx.media3.common.util.Util;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ReverseNaturalOrdering;

/* renamed from: X.6Ox */
/* loaded from: classes4.dex */
public final class C133466Ox extends C7B0 implements Comparable {
    public final int A00;
    public final C6LA A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final String A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: Removed duplicated region for block: B:116:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C133466Ox(C6M3 c6m3, C6LA c6la, Predicate predicate, int i, int i2, int i3, boolean z) {
        int i4;
        int iA00;
        boolean z2;
        boolean z3;
        int length;
        int iA002;
        boolean z4;
        super(c6m3, i, i2);
        this.A01 = c6la;
        C132756Mc c132756Mc = super.A02;
        this.A0E = C6LD.A01(c132756Mc.A0a);
        int i5 = i3 & 7;
        this.A0H = i5 == 4;
        int i6 = 0;
        while (true) {
            ImmutableList immutableList = c6la.A0H;
            i4 = Integer.MAX_VALUE;
            if (i6 >= immutableList.size()) {
                i6 = Integer.MAX_VALUE;
                iA00 = 0;
                break;
            } else {
                iA00 = C6LD.A00(c132756Mc, C18N.A0w(immutableList, i6), false);
                if (iA00 > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.A09 = i6;
        this.A0A = iA00;
        int i7 = c132756Mc.A0J;
        int i8 = ((S0Q) c6la).A0B;
        this.A0C = (i7 == 0 || i7 != i8) ? Integer.bitCount(i8 & i7) : Integer.MAX_VALUE;
        if (i7 != 0) {
            z2 = (i7 & 1) != 0;
        }
        this.A0F = z2;
        this.A0G = (c132756Mc.A0M & 1) != 0;
        int i9 = c132756Mc.A06;
        this.A06 = i9;
        this.A0D = c132756Mc.A0L;
        int i10 = c132756Mc.A05;
        this.A05 = i10;
        if ((i10 == -1 || i10 <= ((S0Q) c6la).A01) && (i9 == -1 || i9 <= ((S0Q) c6la).A02)) {
            z3 = predicate.apply(c132756Mc);
        }
        this.A02 = z3;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
        int i11 = 0;
        while (true) {
            length = strArrSplit.length;
            if (i11 >= length) {
                break;
            }
            strArrSplit[i11] = Util.A0K(strArrSplit[i11]);
            i11++;
        }
        int i12 = 0;
        while (true) {
            if (i12 < length) {
                iA002 = C6LD.A00(c132756Mc, strArrSplit[i12], false);
                if (iA002 > 0) {
                    break;
                } else {
                    i12++;
                }
            } else {
                i12 = Integer.MAX_VALUE;
                iA002 = 0;
                break;
            }
        }
        this.A07 = i12;
        this.A08 = iA002;
        int i13 = 0;
        while (true) {
            ImmutableList immutableList2 = c6la.A0I;
            if (i13 < immutableList2.size()) {
                String str = c132756Mc.A0b;
                if (str != null && str.equals(immutableList2.get(i13))) {
                    i4 = i13;
                    break;
                }
                i13++;
            } else {
                break;
            }
        }
        this.A0B = i4;
        this.A04 = (i3 & 384) == 128;
        this.A03 = (i3 & 64) == 64;
        C6LA c6la2 = this.A01;
        int i14 = 0;
        if ((i5 == 4 || (c6la2.A0D && i5 == 3)) && ((z4 = this.A02) || c6la2.A0B)) {
            i14 = (i5 != 4 || !z4 || i10 == -1 || c6la2.A0O || c6la2.A0P || (!c6la2.A06 && z)) ? 1 : 2;
        }
        this.A00 = i14;
    }

    public static int A00(C133466Ox c133466Ox, C133466Ox c133466Ox2) {
        AbstractC40221pF abstractC40221pF;
        AbstractC40221pF abstractC40221pFA03;
        boolean z = c133466Ox.A02;
        if (z && c133466Ox.A0H) {
            abstractC40221pF = C6LD.A07;
            abstractC40221pFA03 = abstractC40221pF;
        } else {
            abstractC40221pF = C6LD.A07;
            abstractC40221pFA03 = abstractC40221pF.A03();
        }
        AbstractC119365jy abstractC119365jyA04 = AbstractC119365jy.A00.A04(c133466Ox.A0H, c133466Ox2.A0H);
        Integer numValueOf = Integer.valueOf(c133466Ox.A09);
        Integer numValueOf2 = Integer.valueOf(c133466Ox2.A09);
        ReverseNaturalOrdering reverseNaturalOrdering = ReverseNaturalOrdering.A00;
        AbstractC119365jy abstractC119365jyA03 = abstractC119365jyA04.A03(numValueOf, numValueOf2, reverseNaturalOrdering).A01(c133466Ox.A0A, c133466Ox2.A0A).A01(c133466Ox.A0C, c133466Ox2.A0C).A04(c133466Ox.A0G, c133466Ox2.A0G).A04(c133466Ox.A0F, c133466Ox2.A0F).A03(Integer.valueOf(c133466Ox.A07), Integer.valueOf(c133466Ox2.A07), reverseNaturalOrdering).A01(c133466Ox.A08, c133466Ox2.A08).A04(z, c133466Ox2.A02).A03(Integer.valueOf(c133466Ox.A0B), Integer.valueOf(c133466Ox2.A0B), reverseNaturalOrdering);
        Integer numValueOf3 = Integer.valueOf(c133466Ox.A05);
        Integer numValueOf4 = Integer.valueOf(c133466Ox2.A05);
        AbstractC119365jy abstractC119365jyA032 = abstractC119365jyA03.A03(numValueOf3, numValueOf4, c133466Ox.A01.A0P ? abstractC40221pF.A03() : C6LD.A08).A04(c133466Ox.A04, c133466Ox2.A04).A04(c133466Ox.A03, c133466Ox2.A03).A03(Integer.valueOf(c133466Ox.A06), Integer.valueOf(c133466Ox2.A06), abstractC40221pFA03).A03(Integer.valueOf(c133466Ox.A0D), Integer.valueOf(c133466Ox2.A0D), abstractC40221pFA03);
        if (!AbstractC57752iI.A00(c133466Ox.A0E, c133466Ox2.A0E)) {
            abstractC40221pFA03 = C6LD.A08;
        }
        return abstractC119365jyA032.A03(numValueOf3, numValueOf4, abstractC40221pFA03).A00();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return A00(this, (C133466Ox) obj);
    }
}
