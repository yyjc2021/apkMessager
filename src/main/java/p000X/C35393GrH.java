package p000X;

import com.google.common.base.Predicate;

/* renamed from: X.GrH */
/* loaded from: classes7.dex */
public final class C35393GrH implements InterfaceC36382HQh {

    /* renamed from: $t */
    public final int f1907$t;
    public final Object A00;

    public C35393GrH(Object obj, int i) {
        this.f1907$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKn(G3Q g3q) {
        switch (this.f1907$t) {
            case 1:
            case 5:
                return AnonymousClass001.A0K();
            case 2:
                InterfaceC36423HSd interfaceC36423HSd = g3q.A00;
                if (interfaceC36423HSd != null) {
                    return C35347GqU.A00(interfaceC36423HSd, g3q, (C35347GqU) this.A00);
                }
                return null;
            case 3:
            case 4:
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKt(C30246EEu c30246EEu) {
        HR5 hr5;
        Predicate predicate;
        switch (this.f1907$t) {
            case 0:
                C24750yX.A0G(c30246EEu, 0);
                hr5 = (C35401GrQ) this.A00;
                break;
            case 1:
                C24750yX.A0G(c30246EEu, 0);
                predicate = ((C35334GqG) this.A00).A03;
                return Boolean.valueOf(predicate.apply(c30246EEu));
            case 2:
                return null;
            case 3:
                return c30246EEu;
            case 4:
                hr5 = ((F3T) this.A00).A02;
                break;
            default:
                C24750yX.A0G(c30246EEu, 0);
                predicate = ((C35336GqI) this.A00).A03;
                return Boolean.valueOf(predicate.apply(c30246EEu));
        }
        return c30246EEu.A07(hr5, c30246EEu);
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL3(Integer num) {
        switch (this.f1907$t) {
            case 1:
            case 5:
                return AnonymousClass001.A0K();
            case 2:
            case 3:
            case 4:
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL5() {
        switch (this.f1907$t) {
            case 1:
            case 5:
                return AnonymousClass001.A0K();
            case 2:
            case 3:
            case 4:
            default:
                return null;
        }
    }
}
