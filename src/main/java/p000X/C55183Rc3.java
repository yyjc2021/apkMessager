package p000X;

/* renamed from: X.Rc3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55183Rc3 extends RuntimeException {
    public final EnumC52176Peg errorType;

    /* JADX WARN: Illegal instructions before constructor call */
    public C55183Rc3(EnumC52176Peg enumC52176Peg, String str, Throwable th) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(str == null ? "" : str);
        super(AnonymousClass001.A0Z(enumC52176Peg, "; errorType: ", sbA0k), th);
        this.errorType = enumC52176Peg;
    }
}
