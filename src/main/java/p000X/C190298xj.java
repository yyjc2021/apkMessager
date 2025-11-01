package p000X;

import java.util.Arrays;

/* renamed from: X.8xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190298xj implements InterfaceC21880Abz {
    public final int A00;
    public final C53062Yh A01;
    public final InterfaceC78183kB A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final int[] A0C;

    public C190298xj(C53062Yh c53062Yh, InterfaceC78183kB interfaceC78183kB, String str, String str2, int[] iArr, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A05 = z;
        this.A03 = str;
        this.A04 = str2;
        this.A0C = iArr;
        this.A06 = z2;
        this.A01 = c53062Yh;
        this.A07 = z3;
        this.A08 = z4;
        this.A09 = z5;
        this.A0A = z6;
        this.A0B = z7;
        this.A00 = i;
        this.A02 = interfaceC78183kB;
        if (str != null && c53062Yh != null) {
            throw AnonymousClass001.A0P("customLabel and nameViewData cannot both be set if call status is not used");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C190298xj) {
                C190298xj c190298xj = (C190298xj) obj;
                if (this.A05 != c190298xj.A05 || !C24750yX.areEqual(this.A03, c190298xj.A03) || !C24750yX.areEqual(this.A04, c190298xj.A04) || !C24750yX.areEqual(this.A0C, c190298xj.A0C) || this.A06 != c190298xj.A06 || !C24750yX.areEqual(this.A01, c190298xj.A01) || this.A07 != c190298xj.A07 || this.A08 != c190298xj.A08 || this.A09 != c190298xj.A09 || this.A0A != c190298xj.A0A || this.A0B != c190298xj.A0B || this.A00 != c190298xj.A00 || !C24750yX.areEqual(this.A02, c190298xj.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A02(C2N6.A04(this.A0C, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A05(this.A05)))), this.A06)), this.A07), this.A08), this.A09), this.A0A) * 31) + 1237, this.A0B) * 31) + this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioParticipantViewState{backgroundTintEnabled=");
        sbA0k.append(this.A05);
        sbA0k.append(", customLabel=");
        sbA0k.append(this.A03);
        sbA0k.append(", customLabelContentDescription=");
        sbA0k.append(this.A04);
        sbA0k.append(", gradientColorArray=");
        sbA0k.append(Arrays.toString(this.A0C));
        sbA0k.append(", isSmallWidth=");
        sbA0k.append(this.A06);
        sbA0k.append(", nameViewData=");
        sbA0k.append(this.A01);
        sbA0k.append(", shouldShow2pAVMixedCallGridUI=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldShowCustomLabel=");
        sbA0k.append(this.A08);
        sbA0k.append(", shouldShowGradientAsBackground=");
        sbA0k.append(this.A09);
        sbA0k.append(", shouldShowTileAsBackground=");
        sbA0k.append(this.A0A);
        AbstractC165647oU.A1K(sbA0k, ", shouldUseCallStatus=");
        sbA0k.append(", showProfileOverlay=");
        sbA0k.append(this.A0B);
        sbA0k.append(", tileSizePx=");
        sbA0k.append(this.A00);
        sbA0k.append(", tileViewData=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }
}
