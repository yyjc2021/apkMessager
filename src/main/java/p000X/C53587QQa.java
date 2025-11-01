package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QQa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53587QQa {
    public boolean A01 = false;
    public int A00 = 0;

    public C53587QQa() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53587QQa) {
                C53587QQa c53587QQa = (C53587QQa) obj;
                if (this.A01 != c53587QQa.A01 || this.A00 != c53587QQa.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC56782gY.A02(this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PlatformParagraphStyle(includeFontPadding=");
        sbA0k.append(this.A01);
        sbA0k.append(", emojiSupportMatch=");
        int i = this.A00;
        return AnonymousClass001.A0a(i == 0 ? "EmojiSupportMatch.Default" : i == 1 ? "EmojiSupportMatch.None" : i == 2 ? "EmojiSupportMatch.All" : AbstractC10760Rg.A0R("Invalid(value=", ')', i), sbA0k);
    }
}
