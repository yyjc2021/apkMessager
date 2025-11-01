package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JAY {
    public JA6 A00;
    public J9A A01;
    public C40312J9h A02;
    public Long A03;
    public List A04;
    public C03R A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAY) {
                JAY jay = (JAY) obj;
                if (!C24750yX.areEqual(this.A00, jay.A00) || !C24750yX.areEqual(this.A02, jay.A02) || !C24750yX.areEqual(this.A04, jay.A04) || !C24750yX.areEqual(this.A05, jay.A05) || !C24750yX.areEqual(this.A01, jay.A01) || !C24750yX.areEqual(this.A03, jay.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, (C18N.A06(this.A00) + AnonymousClass001.A00(this.A02)) * 31))) + AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksComponentQueryNetworkResponse(metadata=");
        sbA0k.append(this.A00);
        sbA0k.append(", parsedInitialResponse=");
        sbA0k.append(this.A02);
        sbA0k.append(", parsedExtensions=");
        sbA0k.append(this.A04);
        sbA0k.append(", rawInitialResponseAndExtensions=");
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC76793hO.A00(106));
        sbA0k.append(this.A01);
        sbA0k.append(", responseCreatedTimestampMs=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
