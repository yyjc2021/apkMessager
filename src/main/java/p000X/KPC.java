package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KPC implements InterfaceC44497Kxe {
    public int A00;
    public C1GB A01;
    public EnumC40033Iyx A02;
    public EnumC40033Iyx A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;

    @Override // p000X.InterfaceC44497Kxe
    public int As9() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44497Kxe
    public IR4 DF2() {
        String str = this.A04;
        Function0 function0 = this.A06;
        Function0 function02 = this.A05;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40033Iyx enumC40033Iyx2 = this.A02;
        if (enumC40033Iyx2 == null) {
            enumC40033Iyx2 = EnumC40033Iyx.A0H;
        }
        EnumC40033Iyx enumC40033Iyx3 = this.A03;
        if (enumC40033Iyx3 == null) {
            enumC40033Iyx3 = EnumC40033Iyx.A0B;
        }
        return new IR4(this.A01, null, enumC40033Iyx, enumC40033Iyx2, enumC40033Iyx3, str, function0, function02, 6032);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KPC) {
                KPC kpc = (KPC) obj;
                if (this.A00 != kpc.A00 || !C24750yX.areEqual(this.A04, kpc.A04) || !C24750yX.areEqual(this.A06, kpc.A06) || !C24750yX.areEqual(this.A05, kpc.A05) || this.A02 != kpc.A02 || this.A03 != kpc.A03 || !C24750yX.areEqual(this.A01, kpc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AnonymousClass001.A04(this.A04, this.A00 * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Enabled(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", text=");
        sbA0k.append(this.A04);
        sbA0k.append(", onVisible=");
        sbA0k.append(this.A06);
        sbA0k.append(", onClick=");
        sbA0k.append(this.A05);
        sbA0k.append(", backgroundColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", borderColor=");
        sbA0k.append(this.A03);
        sbA0k.append(", leftAddOnComponent=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
