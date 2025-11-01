package p000X;

/* loaded from: classes10.dex */
public final class PQ2 extends PPJ implements InterfaceC55582Rkp {
    public PQ2() {
        super(C51967PQc.DEFAULT_INSTANCE);
    }

    @Override // p000X.AbstractC54629REl
    public /* bridge */ /* synthetic */ InterfaceC56191Rxp A01() {
        return super.A03();
    }

    public void A07(PjI value) {
        C51967PQc c51967PQc = (C51967PQc) PPJ.A00(this);
        int i = C51967PQc.KEY_MATERIAL_TYPE_FIELD_NUMBER;
        if (value == PjI.UNRECOGNIZED) {
            throw AbstractC50863Ofy.A0e();
        }
        c51967PQc.keyMaterialType_ = value.value;
    }

    public void A08(RKR value) {
        C51967PQc c51967PQc = (C51967PQc) PPJ.A00(this);
        int i = C51967PQc.KEY_MATERIAL_TYPE_FIELD_NUMBER;
        value.getClass();
        c51967PQc.value_ = value;
    }

    public void A09(String value) {
        C51967PQc c51967PQc = (C51967PQc) PPJ.A00(this);
        int i = C51967PQc.KEY_MATERIAL_TYPE_FIELD_NUMBER;
        value.getClass();
        c51967PQc.typeUrl_ = value;
    }

    @Override // p000X.AbstractC54629REl
    public /* bridge */ /* synthetic */ Object clone() {
        return super.A02();
    }
}
