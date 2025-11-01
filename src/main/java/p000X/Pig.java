package p000X;

/* loaded from: classes10.dex */
public enum Pig implements AnonymousClass088 {
    IMAGE("image"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE("message"),
    VIDEO("video");

    public final String mValue;

    Pig(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
