package p000X;

import android.net.Uri;

/* renamed from: X.KOn */
/* loaded from: classes8.dex */
public final class C42865KOn implements InterfaceC44494Kxb {
    public final Uri A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    public C42865KOn(Uri uri, String str, String str2, String str3) {
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A00 = uri;
        this.A04 = AnonymousClass001.A1S(uri);
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "compact_entity";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42865KOn) {
                C42865KOn c42865KOn = (C42865KOn) obj;
                if (!C24750yX.areEqual(this.A03, c42865KOn.A03) || !C24750yX.areEqual(this.A01, c42865KOn.A01) || !C24750yX.areEqual(this.A02, c42865KOn.A02) || !C24750yX.areEqual(this.A00, c42865KOn.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A03(this.A03) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CompactEntitySectionContent(title=");
        sbA0k.append(this.A03);
        sbA0k.append(", secondaryText=");
        sbA0k.append(this.A01);
        sbA0k.append(", ternaryText=");
        sbA0k.append(this.A02);
        sbA0k.append(", image=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
