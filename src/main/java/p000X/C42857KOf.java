package p000X;

/* renamed from: X.KOf */
/* loaded from: classes8.dex */
public final class C42857KOf implements InterfaceC44494Kxb {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "post";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42857KOf) {
                C42857KOf c42857KOf = (C42857KOf) obj;
                if (!C24750yX.areEqual(this.A01, c42857KOf.A01) || !C24750yX.areEqual(this.A03, c42857KOf.A03) || !C24750yX.areEqual(this.A02, c42857KOf.A02) || !C24750yX.areEqual(this.A04, c42857KOf.A04) || !C24750yX.areEqual(this.A00, c42857KOf.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A01)))) + C18P.A05(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PostSectionContent(postUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", thumbnailUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(ECE.A00(21));
        sbA0k.append(this.A04);
        sbA0k.append(", postCaption=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
