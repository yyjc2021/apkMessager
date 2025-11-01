package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SY3 implements InterfaceC24470xs {
    public static final /* synthetic */ SY3[] A00;
    public static final SY3 A01;
    public final int value = 1;

    static {
        SY3 sy3 = new SY3();
        A01 = sy3;
        A00 = new SY3[]{sy3};
    }

    public static SY3 valueOf(String str) {
        return (SY3) Enum.valueOf(SY3.class, str);
    }

    public static SY3[] values() {
        return (SY3[]) A00.clone();
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
