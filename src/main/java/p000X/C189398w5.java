package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189398w5 extends C0JW {
    public final int A00;
    public final int A01;
    public final InterfaceC22044Aeg A02;
    public final InterfaceC21904AcO A03;
    public final InterfaceC90084Ig A04;
    public final EnumC189228vn A05;
    public final InterfaceC22189AhI A06;
    public final Function1 A07;
    public final Function2 A08;
    public final C08Q A09;
    public final boolean A0A;

    @NeverInline
    public C189398w5(InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC21904AcO interfaceC21904AcO, InterfaceC90084Ig interfaceC90084Ig, EnumC189228vn enumC189228vn, InterfaceC22189AhI interfaceC22189AhI, Function1 function1, Function2 function2, C08Q c08q, int i, int i2, boolean z) {
        C18O.A1N(enumC189228vn, 1, function1);
        C18O.A1Q(interfaceC21904AcO, 7, interfaceC22044Aeg);
        this.A05 = enumC189228vn;
        this.A01 = i;
        this.A00 = i2;
        this.A0A = z;
        this.A07 = function1;
        this.A03 = interfaceC21904AcO;
        this.A04 = interfaceC90084Ig;
        this.A02 = interfaceC22044Aeg;
        this.A06 = interfaceC22189AhI;
        this.A08 = function2;
        this.A09 = c08q;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189398w5) {
                C189398w5 c189398w5 = (C189398w5) obj;
                if (this.A05 != c189398w5.A05 || this.A01 != c189398w5.A01 || this.A00 != c189398w5.A00 || this.A0A != c189398w5.A0A || !C24750yX.areEqual(this.A07, c189398w5.A07) || !C24750yX.areEqual(this.A03, c189398w5.A03) || !C24750yX.areEqual(this.A04, c189398w5.A04) || !C24750yX.areEqual(this.A02, c189398w5.A02) || !C24750yX.areEqual(this.A06, c189398w5.A06) || !C24750yX.areEqual(this.A08, c189398w5.A08) || !C24750yX.areEqual(this.A09, c189398w5.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A02, (AnonymousClass002.A03(this.A03, (AnonymousClass002.A03(this.A07, AbstractC56782gY.A01((((C18N.A06(this.A05) + this.A01) * 31) + this.A00) * 31, this.A0A)) + AbstractC56782gY.A00()) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AbstractC93734aB.A02(this.A09);
    }
}
