package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KKg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42759KKg implements InterfaceC44489KxW {
    public int A00;
    public int A01;
    public C29X A02;
    public EnumC40032Iyw A03;
    public Integer A04;
    public Integer A05;
    public String A06;
    public Function0 A07;
    public boolean A08;

    @Override // p000X.InterfaceC44489KxW
    public Integer BOH() {
        switch (this.A05.intValue()) {
            case 0:
                return C0RG.A00;
            case 1:
                return C0RG.A01;
            case 2:
                return C0RG.A0N;
            case 3:
                return C0RG.A0j;
            case 4:
                return C0RG.A0C;
            case 5:
                return C0RG.A0Y;
            case 6:
                return C0RG.A0u;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44489KxW
    public /* bridge */ /* synthetic */ Object BOf(InterfaceC44222Kt4 interfaceC44222Kt4, InterfaceC44488KxV interfaceC44488KxV) {
        C18P.A1I(interfaceC44222Kt4, interfaceC44488KxV);
        EnumC40032Iyw enumC40032Iyw = this.A03;
        String str = this.A06;
        int i = this.A01;
        Integer num = this.A04;
        int i2 = this.A00;
        return new IQN(this.A02, enumC40032Iyw, null, num, Integer.valueOf(i), str, this.A07, i2, this.A08);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42759KKg) {
                C42759KKg c42759KKg = (C42759KKg) obj;
                if (this.A03 != c42759KKg.A03 || this.A00 != c42759KKg.A00 || !C24750yX.areEqual(this.A07, c42759KKg.A07) || !C24750yX.areEqual(this.A06, c42759KKg.A06) || !C24750yX.areEqual(this.A04, c42759KKg.A04) || this.A01 != c42759KKg.A01 || this.A05 != c42759KKg.A05 || !C24750yX.areEqual(this.A02, c42759KKg.A02) || this.A08 != c42759KKg.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((AnonymousClass001.A04(this.A06, AnonymousClass002.A03(this.A07, (C18N.A06(this.A03) + this.A00) * 31)) + AnonymousClass001.A00(this.A04)) * 31) + this.A01) * 31;
        Integer num = this.A05;
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A02, AbstractC36440HSv.A0A(num, AbstractC40519JHm.A00(num), iA04)), this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiFilledIconButtonTextInputAddOn(iconName=");
        sbA0k.append(this.A03);
        sbA0k.append(", cornerRadiusDp=");
        sbA0k.append(this.A00);
        sbA0k.append(", onClick=");
        sbA0k.append(this.A07);
        sbA0k.append(", accessibilityLabel=");
        sbA0k.append(this.A06);
        sbA0k.append(", buttonBackgroundColor=");
        sbA0k.append(this.A04);
        sbA0k.append(", iconTintColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", visibilityRule=");
        Integer num = this.A05;
        sbA0k.append(num != null ? AbstractC40519JHm.A00(num) : StrictModeDI.empty);
        sbA0k.append(", style=");
        sbA0k.append(this.A02);
        sbA0k.append(", isEnabled=");
        return AbstractC36440HSv.A0i(sbA0k, this.A08);
    }
}
