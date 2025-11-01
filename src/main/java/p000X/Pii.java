package p000X;

/* loaded from: classes10.dex */
public enum Pii implements AnonymousClass088 {
    NONE("none"),
    DIRECT_PARTCIPATION("direct_participation"),
    INDIRECT_PARTICIPATION("indirect_participation");

    public final String mValue;

    Pii(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
