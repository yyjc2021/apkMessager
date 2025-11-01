package p000X;

import android.net.Uri;

/* renamed from: X.8dK */
/* loaded from: classes5.dex */
public final class C180058dK {
    public final Uri A00;
    public final EnumC34131dQ A01;
    public final U9Q A02;
    public final C180188dd A03;
    public final C180198de A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C180058dK(Uri uri, EnumC34131dQ enumC34131dQ, U9Q u9q, C180188dd c180188dd, C180198de c180198de, String str, String str2, boolean z, boolean z2, boolean z3) {
        this.A01 = enumC34131dQ;
        this.A03 = c180188dd;
        this.A02 = u9q;
        this.A05 = str;
        this.A06 = str2;
        this.A07 = z;
        this.A08 = z2;
        this.A09 = z3;
        this.A04 = c180198de;
        this.A00 = uri;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C180058dK) {
                C180058dK c180058dK = (C180058dK) obj;
                if (this.A01 != c180058dK.A01 || !C24750yX.areEqual(this.A03, c180058dK.A03) || !C24750yX.areEqual(this.A02, c180058dK.A02) || !C24750yX.areEqual(this.A05, c180058dK.A05) || !C24750yX.areEqual(this.A06, c180058dK.A06) || this.A07 != c180058dK.A07 || this.A08 != c180058dK.A08 || this.A09 != c180058dK.A09 || !C24750yX.areEqual(this.A04, c180058dK.A04) || !C24750yX.areEqual(this.A00, c180058dK.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A03, AbstractC165647oU.A08(this.A01) + 31)) * 31)), this.A07), this.A08), this.A09)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerButton{icon=");
        sbA0k.append(this.A01);
        sbA0k.append(", longClickListener=");
        sbA0k.append(this.A03);
        sbA0k.append(", moreDrawerIconBackgroundColorMapping=");
        sbA0k.append(this.A02);
        sbA0k.append(", moreDrawerPriority=");
        sbA0k.append(0);
        sbA0k.append(AbstractC93724aA.A00(105));
        sbA0k.append(this.A05);
        sbA0k.append(", shortcutId=");
        sbA0k.append(this.A06);
        sbA0k.append(", shouldAnimateStickerHint=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldRenderCircleBackground=");
        sbA0k.append(this.A08);
        sbA0k.append(", shouldRenderStickerHint=");
        sbA0k.append(this.A09);
        sbA0k.append(", touchListener=");
        sbA0k.append(this.A04);
        sbA0k.append(", uri=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
