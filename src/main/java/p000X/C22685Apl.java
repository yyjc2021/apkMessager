package p000X;

import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import java.util.List;

/* renamed from: X.Apl */
/* loaded from: classes6.dex */
public final class C22685Apl extends C0JW {

    /* renamed from: $t */
    public final int f998$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22685Apl(int i) {
        this(null, null, null);
        this.f998$t = i;
        this.f998$t = 1;
    }

    public static /* synthetic */ C22685Apl A00(C22685Apl c22685Apl, BTP btp, Integer num, Integer num2, int i) {
        Integer num3 = num2;
        Integer num4 = num;
        BTP btp2 = btp;
        if ((i & 1) != 0) {
            btp2 = (BTP) c22685Apl.A02;
        }
        List list = (List) c22685Apl.A01;
        List list2 = (List) c22685Apl.A03;
        if ((i & 8) != 0) {
            num4 = (Integer) c22685Apl.A00;
        }
        if ((i & 16) != 0) {
            num3 = (Integer) c22685Apl.A04;
        }
        boolean z = c22685Apl.A05;
        C24750yX.A0G(btp2, 0);
        AbstractC22363AkO.A1U(list, list2, num4, num3);
        return new C22685Apl(btp2, num4, num3, list, list2, z);
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f998$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22685Apl)) {
                    return false;
                }
                C22685Apl c22685Apl = (C22685Apl) obj;
                return c22685Apl.f998$t == 0 && C24750yX.areEqual(this.A02, c22685Apl.A02) && C24750yX.areEqual(this.A01, c22685Apl.A01) && C24750yX.areEqual(this.A03, c22685Apl.A03) && this.A00 == c22685Apl.A00 && this.A04 == c22685Apl.A04 && this.A05 == c22685Apl.A05;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22685Apl)) {
                    return false;
                }
                C22685Apl c22685Apl2 = (C22685Apl) obj;
                if (c22685Apl2.f998$t != 1 || this.A01 != c22685Apl2.A01 || !C24750yX.areEqual(this.A02, c22685Apl2.A02) || !C24750yX.areEqual(this.A04, c22685Apl2.A04) || !C24750yX.areEqual(this.A03, c22685Apl2.A03) || this.A05 != c22685Apl2.A05) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c22685Apl2.A00;
                break;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22685Apl)) {
                    return false;
                }
                C22685Apl c22685Apl3 = (C22685Apl) obj;
                if (c22685Apl3.f998$t != 2 || !C24750yX.areEqual(this.A01, c22685Apl3.A01) || this.A05 != c22685Apl3.A05 || !C24750yX.areEqual(this.A00, c22685Apl3.A00) || !C24750yX.areEqual(this.A02, c22685Apl3.A02) || !C24750yX.areEqual(this.A04, c22685Apl3.A04)) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = c22685Apl3.A03;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        switch (this.f998$t) {
            case 0:
                int iA032 = (AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A01, C18N.A06(this.A02))) + AbstractC26452Cdj.A00((Integer) this.A00)) * 31;
                int iA01 = AnonymousClass001.A01(this.A04);
                iA03 = AbstractC93754aD.A05(1 != iA01 ? "DONE" : "REVERT", iA01, iA032);
                iHashCode = AbstractC56782gY.A02(this.A05);
                break;
            case 1:
                iHashCode = AbstractC56782gY.A01(((((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A05);
                iA03 = AbstractC93734aB.A02(this.A00);
                break;
            case 2:
                iA03 = (AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(C18N.A06(this.A01), this.A05))) + AnonymousClass001.A00(this.A04)) * 31;
                iHashCode = this.A03.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iHashCode + iA03;
    }

    public String toString() {
        if (2 - this.f998$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallConfig(callIntent=");
        sbA0k.append(this.A01);
        sbA0k.append(", setupMode=");
        sbA0k.append(this.A05);
        sbA0k.append(", audioProxy=");
        sbA0k.append(this.A00);
        sbA0k.append(", cameraProxy=");
        sbA0k.append(this.A02);
        sbA0k.append(", groupExpansionProxy=");
        sbA0k.append(this.A04);
        sbA0k.append(", features=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22685Apl(BTP btp, Integer num, List list, List list2, boolean z) {
        this(btp, num, C0RG.A00, list, list2, z);
        this.f998$t = 0;
    }

    public C22685Apl(EnumC25966CLm enumC25966CLm, InterfaceC36401HRb interfaceC36401HRb, CharSequence charSequence) {
        this.f998$t = 1;
        this.A01 = enumC25966CLm;
        this.A02 = interfaceC36401HRb;
        this.A04 = charSequence;
        this.A03 = null;
        this.A05 = false;
        this.A00 = null;
    }

    public C22685Apl(C9U2 c9u2, CallIntent callIntent, C9U6 c9u6, GroupExpansionProxy groupExpansionProxy, List list, boolean z) {
        this.f998$t = 2;
        this.A01 = callIntent;
        this.A05 = z;
        this.A00 = c9u2;
        this.A02 = c9u6;
        this.A04 = groupExpansionProxy;
        this.A03 = list;
    }

    public C22685Apl(BTP btp, Integer num, Integer num2, List list, List list2, boolean z) {
        this.f998$t = 0;
        C24750yX.A0G(btp, 1);
        this.A02 = btp;
        this.A01 = list;
        this.A03 = list2;
        this.A00 = num;
        this.A04 = num2;
        this.A05 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22685Apl(EnumC25966CLm enumC25966CLm, InterfaceC36401HRb interfaceC36401HRb, CharSequence charSequence, int i) {
        this(enumC25966CLm, interfaceC36401HRb, (i & 4) != 0 ? null : charSequence);
        this.f998$t = 1;
    }
}
