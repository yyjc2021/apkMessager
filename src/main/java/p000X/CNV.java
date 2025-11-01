package p000X;

/* loaded from: classes6.dex */
public enum CNV implements AnonymousClass088 {
    INTERACTION("interaction"),
    IMPRESSION("impression"),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_MUTATION("data_mutation"),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR("error");

    public final String mValue;

    CNV(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
