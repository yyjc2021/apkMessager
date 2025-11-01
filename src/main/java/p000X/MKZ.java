package p000X;

/* loaded from: classes9.dex */
public enum MKZ implements AnonymousClass088 {
    CONSUME("CONSUME"),
    GET_CATALOG("GET_CATALOG"),
    GET_PURCHASES("GET_PURCHASES"),
    PURCHASE("PURCHASE"),
    INITIALIZE("INITIALIZE");

    public final String mValue;

    MKZ(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
