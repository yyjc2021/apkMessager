package p000X;

/* loaded from: classes9.dex */
public enum ML7 implements InterfaceC50449OTe {
    PRICE(8194),
    PRICE_NO_DECIMALS(2),
    TEXT(1),
    UNKNOWN(1);

    public int inputType;

    ML7(int i) {
        this.inputType = i;
    }

    public static ML7 A00(String str) {
        if ("string".equalsIgnoreCase(str)) {
            return TEXT;
        }
        if ("currency".equalsIgnoreCase(str)) {
            return PRICE;
        }
        InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(str, values());
        ML7 ml7 = UNKNOWN;
        if (interfaceC50449OTeA00 == null) {
            interfaceC50449OTeA00 = ml7;
        }
        return (ML7) interfaceC50449OTeA00;
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return AbstractC44814L6t.A0p(this);
    }
}
