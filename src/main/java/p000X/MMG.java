package p000X;

/* loaded from: classes9.dex */
public final class MMG extends Exception {
    public final boolean credentialNotFoundOrUVNotAllowed;
    public final String error;
    public final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMG(String str, String str2, boolean z) {
        super(str2 == null ? str : str2);
        C24750yX.A0G(str, 1);
        this.error = str;
        this.message = str2;
        this.credentialNotFoundOrUVNotAllowed = z;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
