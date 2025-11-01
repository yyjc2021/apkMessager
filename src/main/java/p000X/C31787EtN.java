package p000X;

/* renamed from: X.EtN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31787EtN extends C0JW implements E92 {
    public final HO0 A00;
    public final String A01;

    public C31787EtN(HO0 ho0) {
        long id;
        C24750yX.A0G(ho0, 1);
        this.A00 = ho0;
        if (ho0 instanceof C35533Gtw) {
            id = ((C35533Gtw) ho0).A00;
        } else {
            if (!(ho0 instanceof C35532Gtv)) {
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(ho0, "Unknown type ", AnonymousClass001.A0k()));
            }
            id = ((C35532Gtv) ho0).A00.getId();
        }
        this.A01 = AbstractC10760Rg.A0W("LegacySetting_", id);
    }

    @Override // p000X.E92
    public String BF6() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31787EtN) && C24750yX.areEqual(this.A00, ((C31787EtN) obj).A00));
    }

    public int hashCode() {
        return C18N.A06(this.A00);
    }
}
