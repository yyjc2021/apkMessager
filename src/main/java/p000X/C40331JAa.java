package p000X;

import java.util.List;

/* renamed from: X.JAa */
/* loaded from: classes8.dex */
public final class C40331JAa {
    public int A00;
    public EnumC39748IuH A01;
    public EnumC39904Iwn A02;
    public String A03;
    public String A04;
    public List A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40331JAa) {
                C40331JAa c40331JAa = (C40331JAa) obj;
                if (this.A02 != c40331JAa.A02 || !C24750yX.areEqual(this.A04, c40331JAa.A04) || this.A00 != c40331JAa.A00 || this.A01 != c40331JAa.A01 || !C24750yX.areEqual(this.A05, c40331JAa.A05) || !C24750yX.areEqual(this.A03, c40331JAa.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AnonymousClass002.A03(this.A05, (((AnonymousClass001.A04(this.A04, C18N.A06(this.A02)) + this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineEditCanvasPill(type=");
        sbA0k.append(this.A02);
        sbA0k.append(", name=");
        sbA0k.append(this.A04);
        sbA0k.append(", maxSelections=");
        sbA0k.append(this.A00);
        sbA0k.append(", layout=");
        sbA0k.append(this.A01);
        sbA0k.append(", suggestionItems=");
        sbA0k.append(this.A05);
        sbA0k.append(", id=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
