package p000X;

/* loaded from: classes9.dex */
public final class MMJ extends Exception {
    public final int zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMJ(String str, Throwable th) {
        super(str, th);
        C1ZW.A06(str, "Provided message must not be empty.");
        this.zza = 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMJ(String str, int i) {
        super(str);
        C1ZW.A06(str, "Provided message must not be empty.");
        this.zza = i;
    }
}
