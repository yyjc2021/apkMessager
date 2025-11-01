package p000X;

/* loaded from: classes8.dex */
public final class KPB implements InterfaceC44497Kxe {
    public int A00;
    public EnumC40033Iyx A01;
    public EnumC40033Iyx A02;
    public String A03;

    @Override // p000X.InterfaceC44497Kxe
    public int As9() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44497Kxe
    public IR4 DF2() {
        String str = this.A03;
        C1GB c1gb = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1G;
        EnumC40033Iyx enumC40033Iyx2 = this.A01;
        if (enumC40033Iyx2 == null) {
            enumC40033Iyx2 = EnumC40033Iyx.A0H;
        }
        EnumC40033Iyx enumC40033Iyx3 = this.A02;
        if (enumC40033Iyx3 == null) {
            enumC40033Iyx3 = EnumC40033Iyx.A0B;
        }
        return new IR4(c1gb, b3 == true ? 1 : 0, enumC40033Iyx, enumC40033Iyx2, enumC40033Iyx3, str, b2 == true ? 1 : 0, b == true ? 1 : 0, 6032);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KPB) {
                KPB kpb = (KPB) obj;
                if (this.A00 != kpb.A00 || !C24750yX.areEqual(this.A03, kpb.A03) || this.A01 != kpb.A01 || this.A02 != kpb.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A03, this.A00 * 31) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Disabled(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", text=");
        sbA0k.append(this.A03);
        AbstractC36440HSv.A1R(sbA0k, ", onVisible=");
        sbA0k.append(", backgroundColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", borderColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", leftAddOnComponent=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
