package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKP implements InterfaceC44800L6e {
    public Integer A00 = C0RG.A01;
    public Function0 A02 = null;
    public String A01 = null;

    public KKP() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44489KxW
    public Integer BOH() {
        int iIntValue = this.A00.intValue();
        if (iIntValue == 0) {
            return C0RG.A00;
        }
        if (iIntValue == 1) {
            return C0RG.A01;
        }
        if (iIntValue == 2) {
            return C0RG.A0N;
        }
        throw C18N.A16();
    }

    @Override // p000X.InterfaceC44489KxW
    public /* bridge */ /* synthetic */ Object BOf(InterfaceC44222Kt4 interfaceC44222Kt4, InterfaceC44488KxV interfaceC44488KxV) {
        C24750yX.A0G(interfaceC44488KxV, 2);
        EnumC40077Izr enumC40077Izr = EnumC40077Izr.A0S;
        EnumC40080Izu enumC40080Izu = EnumC40080Izu.OUTLINE;
        EnumC40078Izs enumC40078Izs = EnumC40078Izs.SIZE_24;
        S2E s2e = S2E.A2n;
        String str = this.A01;
        C29X c29x = new C29X(null, null);
        C29X c29xA01 = C29X.A02;
        if (str != null) {
            c29xA01 = C61692qy.A01(null, C0RG.A0N, str, 0);
        }
        return new C38541IPi(enumC40077Izr, null, enumC40078Izs, enumC40080Izu, s2e, c29x.A00(c29xA01).A00(AbstractC22360AkL.A0W(null, C36646Hav.A00(this, interfaceC44488KxV, 12), 2)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKP) {
                KKP kkp = (KKP) obj;
                if (this.A00 != kkp.A00 || !C24750yX.areEqual(this.A02, kkp.A02) || !C24750yX.areEqual(this.A01, kkp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "FOCUSED_AND_FILLED";
                break;
            case 2:
                str = "FOCUSED_OR_FILLED";
                break;
            default:
                str = "VISIBLE";
                break;
        }
        return (((AbstractC22353AkE.A04(str, iIntValue) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsClearTextTextInputAddOn(visibilityRule=");
        switch (this.A00.intValue()) {
            case 1:
                str = "FOCUSED_AND_FILLED";
                break;
            case 2:
                str = "FOCUSED_OR_FILLED";
                break;
            default:
                str = "VISIBLE";
                break;
        }
        sbA0k.append(str);
        sbA0k.append(", onClick=");
        sbA0k.append(this.A02);
        sbA0k.append(", accessibilityLabel=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
