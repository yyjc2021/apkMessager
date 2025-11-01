package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32540FOq implements InterfaceC24470xs {
    public static final /* synthetic */ EnumC32540FOq[] A00;
    public static final EnumC32540FOq A01;
    public final int value = 0;

    static {
        EnumC32540FOq enumC32540FOq = new EnumC32540FOq();
        A01 = enumC32540FOq;
        A00 = new EnumC32540FOq[]{enumC32540FOq};
    }

    public static EnumC32540FOq valueOf(String str) {
        return (EnumC32540FOq) Enum.valueOf(EnumC32540FOq.class, str);
    }

    public static EnumC32540FOq[] values() {
        return (EnumC32540FOq[]) A00.clone();
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
