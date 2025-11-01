package p000X;

/* loaded from: classes10.dex */
public final class PQ3 extends PPJ implements InterfaceC55582Rkp {
    public PQ3() {
        super(C51968PQd.DEFAULT_INSTANCE);
    }

    @Override // p000X.AbstractC54629REl
    public /* bridge */ /* synthetic */ InterfaceC56191Rxp A01() {
        return super.A03();
    }

    public void A07(PjK value) {
        C51968PQd c51968PQd = (C51968PQd) PPJ.A00(this);
        int i = C51968PQd.OUTPUT_PREFIX_TYPE_FIELD_NUMBER;
        c51968PQd.outputPrefixType_ = value.A01();
    }

    public void A08(RKR value) {
        C51968PQd c51968PQd = (C51968PQd) PPJ.A00(this);
        int i = C51968PQd.OUTPUT_PREFIX_TYPE_FIELD_NUMBER;
        value.getClass();
        c51968PQd.value_ = value;
    }

    public void A09(String value) {
        C51968PQd c51968PQd = (C51968PQd) PPJ.A00(this);
        int i = C51968PQd.OUTPUT_PREFIX_TYPE_FIELD_NUMBER;
        value.getClass();
        c51968PQd.typeUrl_ = value;
    }

    @Override // p000X.AbstractC54629REl
    public /* bridge */ /* synthetic */ Object clone() {
        return super.A02();
    }
}
