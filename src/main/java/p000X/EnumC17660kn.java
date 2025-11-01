package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC17660kn {
    public static final /* synthetic */ EnumC17660kn[] A00;
    public static final EnumC17660kn A01;
    public static final EnumC17660kn A02;
    public static final EnumC17660kn A03;
    public static final EnumC17660kn A04;
    public final int importance;
    public final boolean isSet;

    static {
        EnumC17660kn enumC17660kn = new EnumC17660kn();
        A04 = enumC17660kn;
        EnumC17660kn enumC17660kn2 = new EnumC17660kn("LOW", 1, 1);
        A02 = enumC17660kn2;
        EnumC17660kn enumC17660kn3 = new EnumC17660kn("MEDIUM", 2, 2);
        A03 = enumC17660kn3;
        EnumC17660kn enumC17660kn4 = new EnumC17660kn("HIGH", 3, 3);
        A01 = enumC17660kn4;
        A00 = new EnumC17660kn[]{enumC17660kn, enumC17660kn2, enumC17660kn3, enumC17660kn4};
    }

    public static EnumC17660kn valueOf(String str) {
        return (EnumC17660kn) Enum.valueOf(EnumC17660kn.class, str);
    }

    public static EnumC17660kn[] values() {
        return (EnumC17660kn[]) A00.clone();
    }

    public EnumC17660kn(String str, int i, int i2) {
        this.importance = i2;
        this.isSet = true;
    }

    public EnumC17660kn() {
        this.importance = -1;
        this.isSet = false;
    }
}
