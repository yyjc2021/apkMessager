package p000X;

import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Preconditions;

/* renamed from: X.GrM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35397GrM implements InterfaceC36382HQh {
    public final /* synthetic */ EEv A00;
    public final /* synthetic */ HR5 A01;
    public final /* synthetic */ C35347GqU A02;

    public C35397GrM(EEv eEv, HR5 hr5, C35347GqU c35347GqU) {
        this.A02 = c35347GqU;
        this.A01 = hr5;
        this.A00 = eEv;
    }

    public static C1083656w A00(C35347GqU c35347GqU, String str) {
        C30417EMf c30417EMf = c35347GqU.A0E;
        C1083656w c1083656w = new C1083656w();
        c1083656w.A05(c30417EMf.A05);
        c1083656w.A00 = str.hashCode();
        C1083956z c1083956zA00 = AbstractC1083856y.A00(str);
        Preconditions.checkNotNull(c1083956zA00);
        c1083656w.A03(c1083956zA00);
        return c1083656w;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKn(G3Q g3q) {
        return C35347GqU.A00(this.A00.A00, g3q, this.A02);
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKt(C30246EEu c30246EEu) {
        return c30246EEu.A07(this.A01, c30246EEu);
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL3(Integer num) throws Resources.NotFoundException {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            C35347GqU c35347GqU = this.A02;
            String string = ((Resources) c35347GqU.A05.get()).getString(2132032675);
            Gv5 gv5A03 = Gv5.A03(this, 95);
            MigColorScheme migColorSchemeA0V = ECH.A0V(c35347GqU.A02);
            C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
            C1083656w c1083656wA00 = A00(c35347GqU, string);
            c1083656wA00.A03 = AbstractC27714D0z.A01("", c45761zk.A04(EnumC34131dQ.A4s), 0, migColorSchemeA0V.B7P());
            c1083656wA00.A02(C57A.A09.A00(gv5A03, null));
            return ECI.A0K(c1083656wA00.A00(), gv5A03);
        }
        if (iIntValue == 1) {
            C35347GqU c35347GqU2 = this.A02;
            Gv5 gv5A032 = Gv5.A03(this, 96);
            MigColorScheme migColorSchemeA0V2 = ECH.A0V(c35347GqU2.A02);
            C45761zk c45761zk2 = (C45761zk) AbstractC22354AkF.A0u();
            C0M4 c0m4 = c35347GqU2.A05;
            C1083656w c1083656wA002 = A00(c35347GqU2, ((Resources) c0m4.get()).getString(2132023259));
            c1083656wA002.A07(AbstractC165617oR.A0t((Resources) c0m4.get(), ECG.A0w((Resources) c0m4.get()), ((Resources) c0m4.get()).getString(2132024214), 2132023258));
            c1083656wA002.A03 = AbstractC27714D0z.A01("", c45761zk2.A04(EnumC34131dQ.A4s), -7829368, migColorSchemeA0V2.BOc());
            c1083656wA002.A02(C57A.A09.A00(gv5A032, null));
            c1083656wA002.A05(migColorSchemeA0V2);
            return ECI.A0K(c1083656wA002.A00(), gv5A032);
        }
        if (iIntValue == 2) {
            C35347GqU c35347GqU3 = this.A02;
            C1083656w c1083656wA003 = A00(c35347GqU3, ((Resources) c35347GqU3.A05.get()).getString(2132026056));
            c1083656wA003.A03 = AbstractC27714D0z.A00(C01892.msgr_ic_search, -16743169);
            c1083656wA003.A04 = Gv5.A03(c35347GqU3, 94);
            return c1083656wA003.A00();
        }
        if (iIntValue == 5) {
            C35347GqU c35347GqU4 = this.A02;
            if (c35347GqU4.A09 != FN5.A0O) {
                return C35347GqU.A01(c35347GqU4, C0RG.A00);
            }
        } else if (iIntValue == 4) {
            C35347GqU c35347GqU5 = this.A02;
            if (c35347GqU5.A09 != FN5.A0O) {
                return C35347GqU.A01(c35347GqU5, C0RG.A01);
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL5() {
        return null;
    }
}
