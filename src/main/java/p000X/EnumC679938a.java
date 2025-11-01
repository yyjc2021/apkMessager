package p000X;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.38a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC679938a {
    public static final EnumC679938a A01 = new EnumC679938a("TRUE", 0);
    public static final EnumC679938a A00 = new EnumC679938a("DEFAULT", 2);

    public EnumC679938a(String str, int i) {
    }

    public Boolean A00() {
        if (this == A00) {
            return null;
        }
        return this == A01 ? Boolean.TRUE : Boolean.FALSE;
    }
}
