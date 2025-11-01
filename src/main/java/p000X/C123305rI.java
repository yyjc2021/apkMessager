package p000X;

/* renamed from: X.5rI */
/* loaded from: classes4.dex */
public final class C123305rI implements InterfaceC75743dY {
    public final C41681s6 A00;
    public final EnumC51922Rv A01;
    public final String A02;

    public C123305rI(C41681s6 c41681s6, EnumC51922Rv enumC51922Rv, String str) {
        C24750yX.A0G(c41681s6, 1);
        this.A00 = c41681s6;
        this.A02 = str;
        this.A01 = enumC51922Rv;
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        C24750yX.A0G(anonymousClass205, 1);
        String str = this.A02;
        String strA0O = this.A00.A0O();
        C2G8 c2g8A01 = AnonymousClass205.A01(anonymousClass205);
        c2g8A01.A04 |= 512;
        c2g8A01.A0H = str;
        c2g8A01.A0I = strA0O;
        EnumC51922Rv enumC51922Rv = this.A01;
        C2G8 c2g8A012 = AnonymousClass205.A01(anonymousClass205);
        c2g8A012.A04 |= 131072;
        c2g8A012.A0G = enumC51922Rv;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C123305rI) {
                C123305rI c123305rI = (C123305rI) obj;
                if (!C24750yX.areEqual(this.A00, c123305rI.A00) || !C24750yX.areEqual(this.A02, c123305rI.A02) || this.A01 != c123305rI.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, (C18N.A06(this.A00) + C18P.A05(this.A02)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TransitionKeyStyleItem(context=");
        sbA0k.append(this.A00);
        sbA0k.append(", transitionKey=");
        sbA0k.append(this.A02);
        sbA0k.append(", transitionKeyType=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
