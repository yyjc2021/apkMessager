package p000X;

/* renamed from: X.7V2, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7V2 {
    public static final String A00(EnumC147146tj enumC147146tj) {
        if (enumC147146tj == null) {
            return "MESSAGES";
        }
        int iOrdinal = enumC147146tj.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal == 7 ? "NEO" : "MESSAGES" : "SMS" : "POSTS" : "COMPOSER" : "COMMENTS";
    }
}
