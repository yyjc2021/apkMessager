package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32539FOp implements InterfaceC24470xs {
    public static final /* synthetic */ EnumC32539FOp[] A00;
    public static final EnumC32539FOp A01;
    public final int value = 0;

    static {
        EnumC32539FOp enumC32539FOp = new EnumC32539FOp();
        A01 = enumC32539FOp;
        A00 = new EnumC32539FOp[]{enumC32539FOp};
    }

    public static EnumC32539FOp valueOf(String str) {
        return (EnumC32539FOp) Enum.valueOf(EnumC32539FOp.class, str);
    }

    public static EnumC32539FOp[] values() {
        return (EnumC32539FOp[]) A00.clone();
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
