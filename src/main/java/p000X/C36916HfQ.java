package p000X;

/* renamed from: X.HfQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36916HfQ {
    public final HYD A00;
    public final InterfaceC44379Kvh A01;
    public final AbstractC36908HfI A02;

    public C36916HfQ(HYD hyd, InterfaceC44379Kvh interfaceC44379Kvh, AbstractC36908HfI abstractC36908HfI) {
        C18P.A1I(interfaceC44379Kvh, abstractC36908HfI);
        this.A01 = interfaceC44379Kvh;
        this.A02 = abstractC36908HfI;
        this.A00 = hyd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36916HfQ) {
                C36916HfQ c36916HfQ = (C36916HfQ) obj;
                if (!C24750yX.areEqual(this.A01, c36916HfQ.A01) || !C24750yX.areEqual(this.A02, c36916HfQ.A02) || !C24750yX.areEqual(this.A00, c36916HfQ.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, C18N.A06(this.A01)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksTreeManagerModification(target=");
        sbA0k.append(this.A01);
        sbA0k.append(", updateOperation=");
        sbA0k.append(this.A02);
        sbA0k.append(", parseResult=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
