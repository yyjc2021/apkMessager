package p000X;

/* renamed from: X.78h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1517778h {
    public static final void A00(C127105yr c127105yr, C127095yq c127095yq, C140626hx c140626hx, EnumC1517478e enumC1517478e, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        String str;
        if (z4 && num == null) {
            str = "RichTextFeature: You must provide primaryTextColor if you wish to apply list formatters!";
        } else if (z3 && (num2 == null || num3 == null || num5 == null || num6 == null)) {
            str = "RichTextFeature: You must provide: secondaryTextColor, tertiaryTextColor, outgoingBlockQuoteStyle, incomingBlockQuoteStyle if you wish to apply block formatters!";
        } else {
            if (!z2 || num4 != null) {
                c140626hx.A09.add(new C165657oV(c127105yr, c127095yq, c140626hx, enumC1517478e, num, num2, num3, num4, num5, num6, z2, z3, z4, z, z5));
                return;
            }
            str = "RichTextFeature: You must provide inlineCodeTextSizePx if you wish to apply code formatters!";
        }
        C18960nH.A0F("RICH_TEXT_TAG", str);
    }
}
