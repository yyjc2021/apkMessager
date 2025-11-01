package p000X;

/* loaded from: classes7.dex */
public enum FNN implements AnonymousClass088 {
    /* JADX INFO: Fake field, exist only in values array */
    DISABLED("disabled"),
    /* JADX INFO: Fake field, exist only in values array */
    INBOX("inbox"),
    /* JADX INFO: Fake field, exist only in values array */
    PRIMARY("primary"),
    /* JADX INFO: Fake field, exist only in values array */
    GENERAL("general"),
    /* JADX INFO: Fake field, exist only in values array */
    REQUESTS("requests"),
    /* JADX INFO: Fake field, exist only in values array */
    UNREACHABLE("unreachable"),
    /* JADX INFO: Fake field, exist only in values array */
    PROTECTED_DEFAULT("protected_default"),
    /* JADX INFO: Fake field, exist only in values array */
    EMPTY_VALUE("");

    public final String mValue;

    FNN(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
