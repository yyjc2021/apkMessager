package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* renamed from: X.62g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1282862g extends C0JW {
    public final Drawable A00;
    public final Uri A01;
    public final EnumC34131dQ A02;
    public final C2CD A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final Integer A06;
    public final boolean A07;

    public C1282862g(Drawable drawable, Uri uri, EnumC34131dQ enumC34131dQ, C2CD c2cd, CharSequence charSequence, CharSequence charSequence2, Integer num, boolean z) {
        this.A00 = drawable;
        this.A01 = uri;
        this.A03 = c2cd;
        this.A06 = num;
        this.A05 = charSequence;
        this.A04 = charSequence2;
        this.A02 = enumC34131dQ;
        this.A07 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1282862g) {
                C1282862g c1282862g = (C1282862g) obj;
                if (!C24750yX.areEqual(this.A00, c1282862g.A00) || !C24750yX.areEqual(this.A01, c1282862g.A01) || !C24750yX.areEqual(this.A03, c1282862g.A03) || !C24750yX.areEqual(this.A06, c1282862g.A06) || !C24750yX.areEqual(this.A05, c1282862g.A05) || !C24750yX.areEqual(this.A04, c1282862g.A04) || this.A02 != c1282862g.A02 || this.A07 != c1282862g.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((((((((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A02)) * 31, this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OverlayParams(overlayDrawable=");
        sbA0k.append(this.A00);
        sbA0k.append(", overlayUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", lowResImageRequest=");
        sbA0k.append(this.A03);
        sbA0k.append(", resourceIdForStaticPlaceholder=");
        sbA0k.append(this.A06);
        sbA0k.append(", titleText=");
        sbA0k.append((Object) this.A05);
        sbA0k.append(", ctaText=");
        sbA0k.append((Object) this.A04);
        sbA0k.append(AbstractC22351AkC.A00(19));
        sbA0k.append(this.A02);
        sbA0k.append(", shouldShowProgressIndicator=");
        sbA0k.append(this.A07);
        return C18P.A0o(sbA0k);
    }
}
